package com.api.api.controller;

import com.api.api.dto.EntregaResponse;
import com.api.api.dto.EntregasBatchRequest;
import com.api.api.dto.EntregasImportResponse;
import com.api.api.service.EntregaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
/**
 * Controlador REST para gestionar las entregas de residuos.
 * Proporciona endpoints para importar entregas en batch y consultar entregas por ID.
 */
@RestController
@RequestMapping("/api/v1")
public class EntregaController {
    //POST /api/v1/entregas/import (JSON batch) y GET /api/v1/entregas/{id}.

    private EntregaService entregaService;
    /**
     * Constructor para inyectar el servicio de entrega.
     * @param entregaService
     */
    public EntregaController(EntregaService entregaService){
        this.entregaService = entregaService;
    }

    /**
     * Endpoint para importar un batch de entregas.
     * Recibe un JSON con la información de las entregas, procesa cada una y devuelve un resumen del resultado.
     * @param entregasBatchRequest el request con el batch de entregas a importar
     * @return un ResponseEntity con el resumen del resultado de la importación
     */
    @PostMapping(path="/entregas/import")
    public ResponseEntity<EntregasImportResponse> importarEntrega(@Valid @RequestBody EntregasBatchRequest entregasBatchRequest){
        EntregasImportResponse entregasImportResponse = entregaService.procesarEntrega(entregasBatchRequest);
        return ResponseEntity.ok(entregasImportResponse);
    }

    /**
     * Endpoint para consultar una entrega por su ID.
     * @param id el ID de la entrega a consultar
     * @return un ResponseEntity con la información de la entrega consultada
     */
    @GetMapping("/entregas/{id}")
    public ResponseEntity<EntregaResponse> getEntrega(@PathVariable String id){
        EntregaResponse entregaResponse = entregaService.consultarEntrega(id);
        return ResponseEntity.ok(entregaResponse);
    }

}
