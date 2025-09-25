package com.example.pg111.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/performance")
public class PerformanceController {
	// Placeholder: expand with KPIs aggregation or performance metrics if needed
	@GetMapping
	public String status() { return "performance module ready"; }
}
