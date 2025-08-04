package com.Zettaboalt.App;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class TpchappApplication {

    public static void main(String[] args) {
        SpringApplication.run(TpchappApplication.class, args);
    }

    @GetMapping("/ping")
    public String ping() {
        return "pong";
    }

    @GetMapping("/api/revenue/single")
    public String revenueSingle() {
        return "single-threaded revenue endpoint alive";
    }
 // Simulate per-nation revenue calculation in parallel
    @GetMapping("/api/revenue/multi")
    public List<String> revenueMulti() throws InterruptedException, ExecutionException {
        // Example "nations" to parallelize over
        List<String> nations = List.of("INDIA", "CHINA", "JAPAN", "KOREA");

        ExecutorService executor = Executors.newFixedThreadPool(4);
        try {
            List<CompletableFuture<String>> futures = nations.stream()
                .map(nation -> CompletableFuture.supplyAsync(() -> simulateRevenueCalc(nation), executor))
                .collect(Collectors.toList());

            // wait all and collect
            List<String> results = futures.stream()
                .map(CompletableFuture::join)
                .sorted() // just example ordering
                .collect(Collectors.toList());

            return results;
        } finally {
            executor.shutdown();
        }
    }

    // Dummy work to represent per-nation revenue calculation
    private String simulateRevenueCalc(String nation) {
        try {
            // simulate variable latency
            Thread.sleep(500 + (long)(Math.random() * 500));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        // fake revenue number
        double revenue = Math.round((1000 + Math.random() * 5000) * 100.0) / 100.0;
        return nation + " => revenue: " + revenue;
    }
}
