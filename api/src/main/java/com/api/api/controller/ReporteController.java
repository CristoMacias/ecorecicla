package com.api.api.controller;

import com.api.api.dto.ReporteMensualResponse;
import com.api.api.service.ReporteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/reportes")
public class ReporteController {
    // GET /api/v1/reportes/mensual?centro=C01&mes=YYYY-MM (JSON).

    private ReporteService reporteService;

    public ReporteController(ReporteService reporteService) {
        this.reporteService = reporteService;
    }

    @GetMapping("/mensual")
    public ResponseEntity<ReporteMensualResponse> reporteMensual(@RequestParam String centro, @RequestParam String mes) {
        ReporteMensualResponse response = reporteService.procesarReporteMensual(centro, mes);;
        return ResponseEntity.ok(response);
    }
}
