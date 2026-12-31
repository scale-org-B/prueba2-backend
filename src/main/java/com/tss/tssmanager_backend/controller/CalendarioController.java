package com.tss.tssmanager_backend.controller;

import com.tss.tssmanager_backend.dto.EventoCalendarioDTO;
import com.tss.tssmanager_backend.enums.ModuloEnum;
import com.tss.tssmanager_backend.security.ModuloRequerido;
import com.tss.tssmanager_backend.service.CalendarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.List;

@RestController
@ModuloRequerido(ModuloEnum.CALENDARIO)
@RequestMapping("/api/calendario")
public class CalendarioController {

    @Autowired
    private CalendarioService calendarioService;

    @GetMapping("/eventos")
    public ResponseEntity<List<EventoCalendarioDTO>> obtenerEventos(
            @RequestParam(required = false) Instant startDate,
            @RequestParam(required = false) Instant endDate,
            @RequestParam(required = false) String usuario) {
        return ResponseEntity.ok(calendarioService.obtenerEventos(startDate, endDate, usuario));
    }
}