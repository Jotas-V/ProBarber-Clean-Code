package com.example.proBarber.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.proBarber.dto.CabecalhoDTO;
import com.example.proBarber.services.DadosService;

@RestController
public class DashboardController {
    private final DadosService service;
    
    public DashboardController(DadosService service) {
        this.service = service;
    }

    @GetMapping("/dashboard")
    public ResponseEntity<Object> getDashboardData() {
        Map<String, Object> dashboardData = new HashMap<>();
        List<CabecalhoDTO> cabList = List.copyOf(service.getCabecalhos());

        dashboardData.put("totalProdutos", service.getProdutos().size());
        dashboardData.put("totalServicos", service.getServicos().size());
        dashboardData.put("totalItensDeVenda", service.getItens().size());
        dashboardData.put("totalCabecalhos", cabList.size());


        double valorTotalVendas = cabList.stream().mapToDouble(CabecalhoDTO::getValorTotal).sum();
        dashboardData.put("valorTotalVendas", valorTotalVendas);

        return ResponseEntity.ok(dashboardData);
    }
}
