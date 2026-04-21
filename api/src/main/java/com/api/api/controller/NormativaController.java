package com.api.api.controller;

import com.api.api.dto.NormativaImportResponse;
import com.api.api.service.EntregaService;
import com.api.api.service.NormativaService;
import com.api.api.xml.NormativaXml;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
/**
 * Controlador para gestionar la normativa de reciclaje.
 * Proporciona un endpoint para importar normativa desde un XML, delegando la validación y procesamiento a NormativaService.
 */
@RestController
@RequestMapping("/api/v1/normativa")
public class NormativaController {
    // # POST /api/v1/normativa/import (consume XML); delega en NormativaService.
    private NormativaService normativaService;

    /**
     * Constructor para NormativaController, inyectando el servicio de normativa.
     *
     * @param normativaService el servicio de normativa a utilizar
     */
    public NormativaController(NormativaService normativaService){
        this.normativaService = normativaService;
    }

    /**
     * Endpoint para importar normativa desde un XML. Valida el XML y devuelve una respuesta con el resultado de la importación.
     *
     * @param normativa el objeto NormativaXml que representa la normativa a importar
     * @return ResponseEntity con el resultado de la importación
     */
    @PostMapping(path = "/import", consumes = "application/xml")
    public ResponseEntity<NormativaImportResponse> importar(@RequestBody NormativaXml normativa){
        NormativaImportResponse normativaImportResponse = normativaService.validarNormativa(normativa);
        return ResponseEntity.ok(normativaImportResponse);
    }
}
