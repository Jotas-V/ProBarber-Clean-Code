package com.example.proBarber;

import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

class RelatorioServicosTests {

    private final MockMvc mvc = MockMvcBuilders.standaloneSetup(new Controller()).build();

    @Test
    void relatorioVazioMostraContagemEValorZerados() throws Exception {
        mvc.perform(get("/relatorioServicos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.relatorio").value("""
                        Relatório de Serviços
                        ----------------------
                        Total de Serviços: 0
                        Valor Total dos Serviços: R$ 0.0
                        """));
    }

    @Test
    void relatorioSomaServicosEOrdenaAListaSemDistinguirMaiusculas() throws Exception {
        cadastraServico(1, "Zeladoria", 10.25);
        cadastraServico(2, "aparar", 5.5);
        cadastraServico(3, "APARAR", 2.0);

        mvc.perform(get("/relatorioServicos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.relatorio").value("""
                        Relatório de Serviços
                        ----------------------
                        ID: 2
                        Nome do Serviço: aparar
                        Valor do Serviço: R$ 5.5
                        ----------------------
                        ID: 3
                        Nome do Serviço: APARAR
                        Valor do Serviço: R$ 2.0
                        ----------------------
                        ID: 1
                        Nome do Serviço: Zeladoria
                        Valor do Serviço: R$ 10.25
                        ----------------------
                        Total de Serviços: 3
                        Valor Total dos Serviços: R$ 17.75
                        """));

        mvc.perform(get("/Servicos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(2))
                .andExpect(jsonPath("$[1].id").value(3))
                .andExpect(jsonPath("$[2].id").value(1));
    }

    private void cadastraServico(int id, String nome, double valor) throws Exception {
        mvc.perform(post("/Servicos").contentType(APPLICATION_JSON).content("""
                {"id":%d,"nomeServico":"%s","valorServico":%s}
                """.formatted(id, nome, valor)))
                .andExpect(status().isOk());
    }
}
