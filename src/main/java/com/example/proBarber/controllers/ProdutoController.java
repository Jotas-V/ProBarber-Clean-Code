package com.example.proBarber.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.proBarber.Produtos;
import com.example.proBarber.services.DadosService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class ProdutoController {
    private final DadosService service;

    public ProdutoController(DadosService service) {
        this.service = service;
    }
 
    @GetMapping("/Prod")
    public List<Produtos> produtos(){
        return service.getProdutos();
    }

    @PostMapping("/Prod")
    public ResponseEntity<Object> insert(@RequestBody Produtos data){

        Produtos produto = new Produtos(
            data.getId(),
            data.getNome(),
            data.getPreco()
        );

        Map<String,Object> respostaProd = new HashMap<>();
        respostaProd.put("dados", produto);
        respostaProd.put("Retorno", "SUCESSO");

        service.salvarProduto(produto);
        return ResponseEntity.status(200).body(respostaProd);
    }

    @GetMapping("/produtosRelatorio")
    public  ResponseEntity<Object>getProdutoRelatorio(){
        Map<String,Object> produtoRelatorio = new HashMap<>();

        double valorTotal = service.getProdutos().stream().mapToDouble(Produtos::getPreco).sum();


        produtoRelatorio.put("totalProdutos", service.getProdutos().size());
        produtoRelatorio.put("Valor total de produtos",valorTotal);


        return ResponseEntity.ok(produtoRelatorio);

    }

}