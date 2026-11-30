package com.example.proBarber.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.proBarber.dto.EstoqueDTO;
import com.example.proBarber.dto.EstoqueRequestDTO;
import com.example.proBarber.services.DadosService;

@RestController
public class EstoqueController {
    private final DadosService service;
    
    public EstoqueController(DadosService service) {
        this.service = service;
    }

    @GetMapping("/estoque")
    public List<EstoqueDTO> getAllEst() {
        return service.getEstoques();
    }

    @PostMapping("/estoque")
    public void saveEstoque(@RequestBody EstoqueRequestDTO data) {
        service.salvarEstoque(data);
    }
}
