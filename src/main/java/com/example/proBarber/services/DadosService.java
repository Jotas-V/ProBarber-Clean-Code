package com.example.proBarber.services;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import com.example.proBarber.ItensDeVenda;
import com.example.proBarber.Produtos;
import com.example.proBarber.Servicos;
import com.example.proBarber.dto.CabecalhoDTO;
import com.example.proBarber.dto.CabecalhoRequestDTO;
import com.example.proBarber.dto.EstoqueDTO;
import com.example.proBarber.dto.EstoqueRequestDTO;
import com.example.proBarber.dto.GeladeiraDTO;
import com.example.proBarber.dto.GeladeiraRequestDTO;

@Service 
public class DadosService {

    private final List<Produtos> produtos = new ArrayList<>();
    private final List<Servicos> servicos = new ArrayList<>();
    private final List<ItensDeVenda> itens = new ArrayList<>();

    private final List<CabecalhoDTO> cabecalhos = new CopyOnWriteArrayList<>();
    private final List<GeladeiraDTO> alimentos = new CopyOnWriteArrayList<>();
    private final List<EstoqueDTO> estoques = new CopyOnWriteArrayList<>();

    private final AtomicLong cabecalhoIds = new AtomicLong();
    private final AtomicLong alimentoIds = new AtomicLong();
    private final AtomicLong estoqueIds = new AtomicLong();

    public List<Produtos> getProdutos() {
        return produtos;
    }

    public void salvarProduto(Produtos produto) {
        produtos.add(produto);
    }
    
    public List<Servicos> getServicos() {
        return servicos;
    }
    
    public void salvarServico(Servicos servico) {
        servicos.add(servico);
    }

    public List<ItensDeVenda> getItens() {
        return itens;
    }

    public void salvarItem(ItensDeVenda item) {
        itens.add(item);
    }

    public List<GeladeiraDTO> getAlimentos() {
        return alimentos;
    }

    public void salvarAlimento(GeladeiraRequestDTO data) {
        GeladeiraDTO alimento = new GeladeiraDTO(
            alimentoIds.incrementAndGet(),
            data.nomeAlimento(),
            data.valorAlimento()
        );
        alimentos.add(alimento);
    }

    public List<EstoqueDTO> getEstoques() {
        return estoques;
    }

    public void salvarEstoque(EstoqueRequestDTO data) {
        EstoqueDTO estoque = new EstoqueDTO(
            estoqueIds.incrementAndGet(), 
            data.produtosList(),
            data.geladeiraList()
        );
        estoques.add(estoque);
    }

    public List<CabecalhoDTO> getCabecalhos() {
        return cabecalhos;
    }

    public void salvarCabecalho(CabecalhoRequestDTO data) {
        CabecalhoDTO cabecalho = new CabecalhoDTO(
            cabecalhoIds.incrementAndGet(),
            data.pedidoNumero(),
            data.data(),
            data.usuario(),
            data.valorTotal()
        );

        cabecalhos.add(cabecalho);
    }
}
