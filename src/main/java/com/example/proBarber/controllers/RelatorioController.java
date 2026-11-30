package com.example.proBarber.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.proBarber.Servicos;
import com.example.proBarber.services.DadosService;

@RestController
public class RelatorioController {
        private final DadosService service;

    public RelatorioController(DadosService service) {
        this.service = service;
    }

    @GetMapping("/relatorioServicos")
    public ResponseEntity<Object> gerarRelatorioServicos() {
        Map<String, Object> relatorioServicos = new HashMap<>();

        List<Servicos> servicos = service.getServicos();

        servicos.sort((s1, s2) -> s1.getNomeServico().compareToIgnoreCase(s2.getNomeServico()));

        StringBuilder relatorio = new StringBuilder();
        double valorTotalServicos = 0;

        relatorio.append("Relatório de Serviços\n");
        relatorio.append("----------------------\n");

        for (Servicos servico : servicos) {
            relatorio.append("ID: ").append(servico.getId()).append("\n");
            relatorio.append("Nome do Serviço: ").append(servico.getNomeServico()).append("\n");
            relatorio.append("Valor do Serviço: R$ ").append(servico.getValorServico()).append("\n");
            relatorio.append("----------------------\n");

            valorTotalServicos += servico.getValorServico();
        }

        relatorio.append("Total de Serviços: ").append(servicos.size()).append("\n");
        relatorio.append("Valor Total dos Serviços: R$ ").append(valorTotalServicos).append("\n");

        relatorioServicos.put("relatorio", relatorio.toString());
        return ResponseEntity.ok(relatorioServicos);
    }
}
