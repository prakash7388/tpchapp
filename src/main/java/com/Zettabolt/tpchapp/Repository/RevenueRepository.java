package com.Zettabolt.tpchapp.Repository;

import java.time.LocalDate;
import java.util.List;

import org.hibernate.cache.spi.Region;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface RevenueRepository extends JpaRepository<Region, Integer> {

    @Query(value = """
        SELECT n.n_name AS nationName,
               SUM(l.l_extendedprice * (1 - l.l_discount)) AS revenue
        FROM customer c
        JOIN orders o ON c.c_custkey = o.o_custkey
        JOIN lineitem l ON l.l_orderkey = o.o_orderkey
        JOIN supplier s ON l.l_suppkey = s.s_suppkey
        JOIN nation n ON s.s_nationkey = n.n_nationkey
        JOIN region r ON n.n_regionkey = r.r_regionkey
        WHERE r.r_name = :regionName
          AND o.o_orderdate >= :startDate
          AND o.o_orderdate < :endDate
        GROUP BY n.n_name
        ORDER BY revenue DESC
        """, nativeQuery = true)
    List<Object[]> computeRevenueByNation(String regionName, LocalDate startDate, LocalDate endDate);
}
