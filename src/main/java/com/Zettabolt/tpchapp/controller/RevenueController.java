package com.Zettabolt.tpchapp.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Zettabolt.tpchapp.DTO.NationRevenueDTO;
import com.Zettabolt.tpchapp.Repository.RevenueService;

@RestController
public class RevenueController {
    private final RevenueService revenueService;

    public RevenueController(RevenueService revenueService) {
        this.revenueService = revenueService;
    }

    @GetMapping("/api/revenue/single")
    public List<NationRevenueDTO> singleThreaded() {
        return revenueService.getRevenueSingleThreaded();
    }

    @GetMapping("/api/revenue/multi")
    public List<NationRevenueDTO> multiThreaded() {
        // In real use, derive the nation list dynamically; hardcoded example:
        List<String> nationNames = List.of("INDIA", "CHINA", "JAPAN"); // must exist in data
        return revenueService.getRevenueMultiThreaded(nationNames);
    }
}
