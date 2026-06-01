package com.iozsa.sistemaferias.controller;

import com.iozsa.sistemaferias.dto.DashboardResponse;
import com.iozsa.sistemaferias.service.DashboardService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {
    private final DashboardService service;

    public DashboardController(DashboardService service) {
        this.service = service;
    }

    @GetMapping
    public DashboardResponse resumo() {
        return service.resumo();
    }
}
