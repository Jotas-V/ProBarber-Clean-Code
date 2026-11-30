package com.example.proBarber.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.proBarber.ItensDeVenda;
import com.example.proBarber.services.DadosService;

@RestController 
public class ItemController {
    private final DadosService service;

    public ItemController(DadosService service) {
        this.service = service;
    }

    @GetMapping("/item")
    public List<ItensDeVenda> item(){
        return service.getItens();
    }

    @PostMapping("/item")
    public ResponseEntity<Object> insert(@RequestBody ItensDeVenda data){
        ItensDeVenda item = new ItensDeVenda(
            data.getId(),
            data.getPedidoNumero(),
            data.getValorRecebido(),
            data.getServico(),
            data.getProduto(),
            data.getAlimento()
        );
        
        Map<String,Object> respostaItem =new HashMap<>();
        respostaItem.put("dados",item);
        respostaItem.put("Retorno", "SUCESSO");

        service.salvarItem(item);
        return ResponseEntity.status(200).body(respostaItem);
    }
}
