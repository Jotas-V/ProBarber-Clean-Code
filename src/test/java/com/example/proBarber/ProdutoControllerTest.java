package com.example.proBarber;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class ProdutoControllerTest {
    @Autowired
    private MockMvc mockMvc;
    
    @Test
    void deveRetornar200AoListarProdutos() throws Exception {

        mockMvc.perform(get("/Prod"))
                .andExpect(status().isOk());
    }

    @Test
    @SuppressWarnings("null")
    void deveSalvarProduto() throws Exception {

        String json = """
        {
            "nome":"Shampoo",
            "preco":15.0
        }
        """;

        mockMvc.perform(
                post("/Prod")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json)
        )
        .andExpect(status().isOk());

        mockMvc.perform(get("/Prod"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nome").value("Shampoo"))
                .andExpect(jsonPath("$[0].preco").value(15.0));
    }
}
