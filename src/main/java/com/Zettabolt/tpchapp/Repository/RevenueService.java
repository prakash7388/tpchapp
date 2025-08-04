package com.Zettabolt.tpchapp.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.Zettabolt.tpchapp.DTO.NationRevenueDTO;

@Service
public class RevenueService {
    private final RevenueRepository revenueRepository;
    private final JdbcTemplate jdbcTemplate; // for per-nation async variant

    public RevenueService(RevenueRepository revenueRepository, JdbcTemplate jdbcTemplate) {
        this.revenueRepository = revenueRepository;
        this.jdbcTemplate = jdbcTemplate;
    }

    // Single-threaded full aggregation
    public List<NationRevenueDTO> getRevenueSingleThreaded() {
        List<Object[]> raw = revenueRepository.computeRevenueByNation(
            "ASIA",
            LocalDate.of(1994, 1, 1),
            LocalDate.of(1995, 1, 1)
        );
        return raw.stream()
                  .map(row -> new NationRevenueDTO(
                      (String) row[0],
                      Optional.ofNullable((Number) row[1])
                              .map(n -> BigDecimal.valueOf(n.doubleValue()))
                              .orElse(BigDecimal.ZERO)
                  ))
                  .toList();
    }

    // Async per-nation (multi-threaded)
    @Async("revenueExecutor")
    public CompletableFuture<NationRevenueDTO> computeRevenueForNation(String nationName) {
        String sql = """
            SELECT SUM(l.l_extendedprice * (1 - l.l_discount)) AS revenue
            FROM customer c
            JOIN orders o ON c.c_custkey = o.o_custkey
            JOIN lineitem l ON l.l_orderkey = o.o_orderkey
            JOIN supplier s ON l.l_suppkey = s.s_suppkey
            JOIN nation n ON s.s_nationkey = n.n_nationkey
            JOIN region r ON n.n_regionkey = r.r_regionkey
            WHERE r.r_name = ?
              AND n.n_name = ?
              AND o.o_orderdate >= ?
              AND o.o_orderdate < ?
        """;
        BigDecimal revenue = jdbcTemplate.queryForObject(
            sql,
            new Object[] { "ASIA", nationName, LocalDate.of(1994,1,1), LocalDate.of(1995,1,1) },
            BigDecimal.class
        );
        if (revenue == null) revenue = BigDecimal.ZERO;
        return CompletableFuture.completedFuture(new NationRevenueDTO(nationName, revenue));
    }

    public List<NationRevenueDTO> getRevenueMultiThreaded(List<String> nationNames) {
        List<CompletableFuture<NationRevenueDTO>> futures = nationNames.stream()
            .map(this::computeRevenueForNation)
            .toList();

        // wait all
        CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();

        List<NationRevenueDTO> results = futures.stream()
            .map(CompletableFuture::join)
            .sorted(Comparator.comparing(NationRevenueDTO::getRevenue).reversed())
            .toList();

        return results;
    }
}
