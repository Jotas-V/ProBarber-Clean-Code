package com.example.proBarber.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.proBarber.Servicos;
import com.example.proBarber.services.DadosService;

@RestController 
public class ServicoController {
    private final DadosService service;

    public ServicoController(DadosService service) {
        this.service = service;
    }

    @GetMapping("/Servicos")
    public List<Servicos> servicos(){
        return service.getServicos();
    }

    @PostMapping("/Servicos")
    public ResponseEntity<Object> insert(@RequestBody Servicos data){

        Servicos servico = new Servicos(
            data.getId(),
            data.getNomeServico(),
            data.getValorServico()
        );

        Map<String,Object> respostaServ = new HashMap<>();
        respostaServ.put("dados", servico);
        respostaServ.put("Retorno", "SUCESSO");

        service.salvarServico(servico);
        return ResponseEntity.status(200).body(respostaServ);
    }
}
