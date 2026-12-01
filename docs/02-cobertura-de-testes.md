# Cobertura de testes

A suíte usa JUnit Jupiter, Spring Boot Test e MockMvc. Execute com Java 17 a partir da raiz.

```powershell
.\mvnw.cmd -B -ntp test
.\mvnw.cmd -B -ntp org.jacoco:jacoco-maven-plugin:0.8.13:prepare-agent test org.jacoco:jacoco-maven-plugin:0.8.13:report
```

O relatório HTML fica em `target/site/jacoco/index.html` e o XML em `target/site/jacoco/jacoco.xml`. Use um checkout limpo ou execute `clean` antes dos objetivos para medir uma versão isolada.

## Medição em main

Em 1º de dezembro de 2026, no commit [`583d982`](https://github.com/Jotas-V/ProBarber-Clean-Code/commit/583d982), os **3 testes passaram**. O JaCoCo mediu **51/314 linhas (16,2%)** e **0/44 branches (0%)**. A meta do enunciado é cerca de 50%.

| Pacote do relatório | Linhas | Branches |
| --- | ---: | ---: |
| `com.example.proBarber` | 44/219 (20,1%) | 0/44 |
| `com.example.proBarber.dto` | 7/13 (53,8%) | — |
| `com.example.proBarber.model` | 0/16 | — |
| `com.example.proBarber.repository` | — | — |
| `proBarber.proBarber.model` | 0/66 | — |
| Total | **51/314 (16,2%)** | **0/44** |

O travessão indica que o JaCoCo não listou elementos daquele tipo no pacote. O relatório conta o pacote conforme declarado no código.

| Teste ou classe | Evidência e escopo |
| --- | --- |
| `registraVendasEmMemoriaESomaOsValoresNoDashboard` | Cabeçalhos em memória e soma das vendas em `/dashboard`. |
| `registraAlimentosEmMemoria` | Cadastro e consulta de itens de geladeira. |
| `registraEstoqueEmMemoria` | Cadastro e consulta de estoque, também relevante para S05. |
| `CadastroResponseTests` · PR #1 | Três testes novos dos envelopes HTTP de produto, serviço e item para S04. Seis testes passaram na branch. |
| `RelatorioServicosTests` · PR #2 | Dois testes novos do texto, totais e ordem para S02. Cinco testes passaram na branch. |
| `ProdutosContratoHttpTests` · PR #5 | Contrato de `POST /Prod` e `GET /Prod` para S03. Quatro testes passaram na branch. |
| `ProdutoControllerTest` · PR #6 | Testes de listagem e cadastro de produtos em branch separada. |

Faltam em `main` testes de regressão do texto do relatório, das três respostas de sucesso, dos seis campos de itens e dos caminhos condicionais. Parte dessa cobertura está proposta em PRs abertos. Em uma execução local combinando os PRs #5 e #6, ambos compartilharam os dados em memória e a asserção `$[0].id` esperava 7, mas recebeu 0. A integração das duas suítes precisa de isolamento de dados.

O baseline histórico de `original` registrou 0% por falha de inicialização, conforme o [dossiê](../ENTREGA-01.md#baseline-medido). A repetição no checkout público também falhou no contexto, com erro de datasource. Após S05, as linhas cobertas continuaram em 51 e as linhas medidas passaram de 369 para 314.

## Evidências

- [Três testes de main](https://github.com/Jotas-V/ProBarber-Clean-Code/blob/583d982/src/test/java/com/example/proBarber/ProBarberApplicationTests.java)
- [PR #1](https://github.com/Jotas-V/ProBarber-Clean-Code/pull/1), [PR #2](https://github.com/Jotas-V/ProBarber-Clean-Code/pull/2), [PR #5](https://github.com/Jotas-V/ProBarber-Clean-Code/pull/5) e [PR #6](https://github.com/Jotas-V/ProBarber-Clean-Code/pull/6)
- Execute os comandos da seção inicial em `583d982` para gerar o XML em `target/site/jacoco/jacoco.xml`. No relatório, os contadores globais são `LINE: covered=51, missed=263` e `BRANCH: covered=0, missed=44`.

## Roteiro de 1 minuto

Mostre o teste que calcula o total de vendas e abra o relatório JaCoCo. Cite a diferença entre cobertura de linhas e de branches. Explique por que o percentual subiu após remover código morto mesmo com 51 linhas cobertas.
