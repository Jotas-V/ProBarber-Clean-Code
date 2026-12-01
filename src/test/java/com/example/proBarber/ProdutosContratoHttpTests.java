package com.example.proBarber;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/** Teste de caracterização do contrato HTTP de produtos (S03). */
@SpringBootTest
@AutoConfigureMockMvc
class ProdutosContratoHttpTests {

    @Autowired
    private MockMvc mvc;

    @Test
    void postProdRetornaEnvelopeEMantemChavesIdNomePreco() throws Exception {
        mvc.perform(post("/Prod").contentType(MediaType.APPLICATION_JSON)
                .content("{\"id\":7,\"nome\":\"Pomada\",\"preco\":19.9}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.Retorno").value("SUCESSO"))
                .andExpect(jsonPath("$.dados.id").value(7))
                .andExpect(jsonPath("$.dados.nome").value("Pomada"))
                .andExpect(jsonPath("$.dados.preco").value(19.9));

        mvc.perform(get("/Prod"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(7))
                .andExpect(jsonPath("$[0].nome").value("Pomada"))
                .andExpect(jsonPath("$[0].preco").value(19.9));
    }
}
