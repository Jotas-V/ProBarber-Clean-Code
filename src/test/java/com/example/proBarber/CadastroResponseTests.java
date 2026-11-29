package com.example.proBarber;

import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;

class CadastroResponseTests {

    private final MockMvc mvc = MockMvcBuilders.standaloneSetup(new Controller()).build();

    @Test
    void cadastroDeProdutoRetornaEnvelopeDeSucesso() throws Exception {
        verificaEnvelope("/Prod", """
                {"id":1,"nome":"Shampoo","preco":10}
                """);
    }

    @Test
    void cadastroDeServicoRetornaEnvelopeDeSucesso() throws Exception {
        verificaEnvelope("/Servicos", """
                {"id":2,"nomeServico":"Corte","valorServico":25.5}
                """);
    }

    @Test
    void cadastroDeItemRetornaEnvelopeDeSucesso() throws Exception {
        verificaEnvelope("/item", """
                {"id":3,"pedidoNumero":4,"valorRecebido":25.5,"servico":[],"produto":[],"alimento":[]}
                """);
    }

    private void verificaEnvelope(String rota, String dados) throws Exception {
        mvc.perform(post(rota).contentType(APPLICATION_JSON).content(dados))
                .andExpect(status().isOk())
                .andExpect(content().json("""
                        {"dados":%s,"Retorno":"SUCESSO"}
                        """.formatted(dados), true));
    }
}
