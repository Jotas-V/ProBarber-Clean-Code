package com.example.proBarber.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.proBarber.dto.GeladeiraDTO;
import com.example.proBarber.dto.GeladeiraRequestDTO;
import com.example.proBarber.services.DadosService;

@RestController
public class GeladeiraController {
    private final DadosService service;
    
    public GeladeiraController(DadosService service) {
        this.service = service;
    }

    @GetMapping("/geladeira")
    public List<GeladeiraDTO> getAlimentos() {
        return service.getAlimentos();
    }

    @PostMapping("/geladeira")
    public void saveGeladeira(@RequestBody GeladeiraRequestDTO data) {
        service.salvarAlimento(data);
    }
}
