package com.example.pg111.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/performance")
public class PerformanceController {
	@GetMapping
	public String status() { return "performance module ready"; }
}
