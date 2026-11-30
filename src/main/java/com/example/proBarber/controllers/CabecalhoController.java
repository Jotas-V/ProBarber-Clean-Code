package com.example.proBarber.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.proBarber.dto.CabecalhoDTO;
import com.example.proBarber.dto.CabecalhoRequestDTO;
import com.example.proBarber.services.DadosService;

@RestController
public class CabecalhoController {
    private final DadosService service;
    
    public CabecalhoController(DadosService service) {
        this.service = service;
    }

    @GetMapping("/cabecalho")
    public List<CabecalhoDTO> getAllCab() {
        return service.getCabecalhos();
    }

    @PostMapping("/cabecalho")
    public void saveCabecalho(@RequestBody CabecalhoRequestDTO data) {
        service.salvarCabecalho(data);
    }
}
