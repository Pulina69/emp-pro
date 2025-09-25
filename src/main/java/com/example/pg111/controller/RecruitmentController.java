package com.example.pg111.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/recruitment")
public class RecruitmentController {
	// Placeholder endpoint for module health
	@GetMapping
	public String status() { return "recruitment module ready"; }
}
