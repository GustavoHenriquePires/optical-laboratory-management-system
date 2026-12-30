package br.com.sistemaoptica.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
class ClienteControllerIntegrationTest {
    @Autowired private MockMvc mockMvc;

    @Test void deveCadastrarEmpresaPelaApi() throws Exception {
        String body = """
                {
                  "razaoSocial": "Empresa Exemplo Ltda.",
                  "nomeFantasia": "Exemplo",
                  "cnpj": "11.222.333/0001-81",
                  "inscricaoEstadual": "281234566",
                  "uf": "MS",
                  "telefone": "(67) 99999-9999",
                  "email": "FINANCEIRO@EXEMPLO.COM",
                  "condicaoFechamento": "QUINZENAL"
                }
                """;
        mockMvc.perform(post("/clientes").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", org.hamcrest.Matchers.matchesPattern("/clientes/\\d+")))
                .andExpect(jsonPath("$.razaoSocial").value("Empresa Exemplo Ltda."))
                .andExpect(jsonPath("$.cnpj").value("11222333000181"))
                .andExpect(jsonPath("$.condicaoFechamento").value("QUINZENAL"));
    }

    @Test void deveRetornarErrosDeValidacaoPorCampo() throws Exception {
        String body = """
                {"razaoSocial":"A","cnpj":"123","uf":"XX","telefone":"999","email":"email-invalido","condicaoFechamento":"MENSAL"}
                """;
        mockMvc.perform(post("/clientes").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Existem campos inválidos na requisição"))
                .andExpect(jsonPath("$.fieldErrors.razaoSocial").exists())
                .andExpect(jsonPath("$.fieldErrors.cnpj").exists())
                .andExpect(jsonPath("$.fieldErrors.uf").exists())
                .andExpect(jsonPath("$.fieldErrors.telefone").exists())
                .andExpect(jsonPath("$.fieldErrors.email").exists());
    }

    @Test void deveDisponibilizarDocumentacaoOpenApi() throws Exception {
        mockMvc.perform(get("/v3/api-docs")).andExpect(status().isOk())
                .andExpect(jsonPath("$.info.title").value("Sistema Óptica API"))
                .andExpect(jsonPath("$.paths['/clientes']").exists())
                .andExpect(jsonPath("$.paths['/produtos']").exists())
                .andExpect(jsonPath("$.paths['/pedidos']").exists())
                .andExpect(jsonPath("$.paths['/dashboard']").exists());
    }
}
