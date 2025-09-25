package com.example.pg111.controller;

import com.example.pg111.model.Kpi;
import com.example.pg111.service.KpiService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/kpis")
public class KpiController {
    private final KpiService kpiService;

    public KpiController(KpiService kpiService) {
        this.kpiService = kpiService;
    }

    @GetMapping
    public List<Kpi> getAllKpis() {
        return kpiService.getAllKpis();
    }

    @PostMapping
    public Kpi addKpi(@RequestBody Kpi kpi) {
        return kpiService.addKpi(kpi);
    }
}
