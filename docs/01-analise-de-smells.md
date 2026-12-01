# Análise de code smells

As referências de arquivo e linha apontam para a versão `original`. A [primeira entrega](../ENTREGA-01.md#catálogo-inicial-de-code-smells) documenta como o grupo fez o diagnóstico.

| ID | Smell | Categoria | Arquivo e linha | Impacto | Estado em 1º/12/2026 |
| --- | --- | --- | --- | --- | --- |
| S01 | Classe grande | Inchaços | `Controller.java:18` | Um controller concentra rotas, estado e relatórios de vários domínios. | PR [#3](https://github.com/Jotas-V/ProBarber-Clean-Code/pull/3) aberto com conflito |
| S02 | Método longo | Inchaços | `Controller.java:88` | O relatório mistura ordenação, formatação, soma e resposta HTTP. | PR [#2](https://github.com/Jotas-V/ProBarber-Clean-Code/pull/2) aberto |
| S03 | Classes alternativas com interfaces diferentes | Abusos de orientação a objetos | `Produtos.java:11`, `model/Produto.java:12` | As duas representações usam acessores diferentes para conceitos semelhantes. | PR [#5](https://github.com/Jotas-V/ProBarber-Clean-Code/pull/5) aberto |
| S04 | Mudança em espingarda | Impedidores de mudança | `Controller.java:55,80,132` | Mudar o envelope de sucesso exige editar três endpoints. | PR [#1](https://github.com/Jotas-V/ProBarber-Clean-Code/pull/1) aberto |
| S05 | Código morto | Dispensáveis | `ProdutosCRUD.java:6`, `EstoqueCRUD.java:6` | Duas classes sem consumidores duplicavam operações. | PR [#4](https://github.com/Jotas-V/ProBarber-Clean-Code/pull/4) integrado |
| S06 | Inveja de função | Acopladores | `Controller.java:99–103`, `Servicos.java:3` | O controller usa os campos de serviço para decidir como representar cada linha. | Commit [`e9e4bf0`](https://github.com/Jotas-V/ProBarber-Clean-Code/commit/e9e4bf0) em `main` |
| S07 | Lista longa de parâmetros | Inchaços | `ItensDeVenda.java:12`, `Controller.java:124` | A cópia do item exige seis argumentos em ordem. | Commit [`e9e4bf0`](https://github.com/Jotas-V/ProBarber-Clean-Code/commit/e9e4bf0) reduz a lista no ponto de chamada |

## Antes e depois dos cinco casos principais

Os trechos provêm da base e do diff de cada PR. O status indica quais mudanças já estão em `main`.

### S01 · Classe grande · Inchaços

**Técnica:** Extrair classe, do grupo Movimentação de recursos. [PR #3](https://github.com/Jotas-V/ProBarber-Clean-Code/pull/3/files), aberto com conflito.

Antes, em `Controller.java`:

```java
public void saveEstoque(@RequestBody EstoqueRequestDTO data) {
    estoques.add(new EstoqueDTO(estoqueIds.incrementAndGet(), data.produtosList(),
            data.geladeiraList()));
}
```

Depois, no `EstoqueController.java` do PR:

```java
public void saveEstoque(@RequestBody EstoqueRequestDTO data) {
    service.salvarEstoque(data);
}
```

**Teste:** [`registraEstoqueEmMemoria`](https://github.com/Jotas-V/ProBarber-Clean-Code/blob/99ab206/src/test/java/com/example/proBarber/ProBarberApplicationTests.java) protege as rotas de cadastro e consulta. Os três testes existentes passaram na branch. Ainda é preciso revalidar após resolver o conflito e conferir `GET /` e `GET /item`.

### S02 · Método longo · Inchaços

**Técnica:** Extrair método, do grupo Composição de métodos. [PR #2](https://github.com/Jotas-V/ProBarber-Clean-Code/pull/2/files), aberto.

Antes, no corpo de `gerarRelatorioServicos`:

```java
relatorio.append("ID: ").append(servico.getId()).append("\n");
relatorio.append("Nome do Serviço: ").append(servico.getNomeServico()).append("\n");
relatorio.append("Valor do Serviço: R$ ").append(servico.getValorServico()).append("\n");
relatorio.append("----------------------\n");
```

Depois, o endpoint delega a montagem do relatório, e o método extraído chama `acrescentarServico` para escrever cada entrada:

```java
relatorioServicos.put("relatorio", montarRelatorioServicos(servList));
return ResponseEntity.ok(relatorioServicos);
```

**Teste:** [`RelatorioServicosTests`](https://github.com/Jotas-V/ProBarber-Clean-Code/blob/797074f/src/test/java/com/example/proBarber/RelatorioServicosTests.java) compara o texto, o relatório vazio, a soma e a ordem de `GET /Servicos`.

### S03 · Classes alternativas com interfaces diferentes · Abusos de orientação a objetos

**Técnica:** Renomear método, do grupo Simplificação de chamadas. [PR #5](https://github.com/Jotas-V/ProBarber-Clean-Code/pull/5/files), aberto.

Antes, no modelo `Produto`:

```java
public String getNomeProduto() {
    return nomeProduto;
}
```

Depois, o acesso usa o mesmo nome de `Produtos`. O mapeamento da coluna continua em `@Column(name = "nomeProduto", length = 50)`.

```java
public String getNome() {
    return nome;
}
```

**Teste:** [`ProdutosContratoHttpTests`](https://github.com/Jotas-V/ProBarber-Clean-Code/blob/ed2ccea/src/test/java/com/example/proBarber/ProdutosContratoHttpTests.java) protege as chaves `id`, `nome` e `preco` dos endpoints públicos. A preservação do nome da coluna é verificável no diff da anotação JPA.

### S04 · Mudança em espingarda · Impedidores de mudança

**Técnica:** Extrair método, do grupo Composição de métodos. [PR #1](https://github.com/Jotas-V/ProBarber-Clean-Code/pull/1/files), aberto.

Antes, cada POST montava a resposta. Trecho do cadastro de produtos:

```java
Map<String,Object> respostaProd = new HashMap<>();
respostaProd.put("dados",prod);
respostaProd.put("Retorno",PostMensagem);
```

Depois, os três pontos de chamada usam o mesmo método. Trecho do cadastro de produtos:

```java
prodList.add(prod);
return respostaDeSucesso(prod);
```

**Teste:** [`CadastroResponseTests`](https://github.com/Jotas-V/ProBarber-Clean-Code/blob/3f7eee4/src/test/java/com/example/proBarber/CadastroResponseTests.java) verifica o JSON completo e HTTP 200 nos POSTs de produto, serviço e item.

### S05 · Código morto · Dispensáveis

**Técnica:** Remover código morto, limpeza complementar. [PR #4](https://github.com/Jotas-V/ProBarber-Clean-Code/pull/4/files), integrado em `583d982`.

Antes, duas classes implementavam operações auxiliares sem consumidores nas rotas. Trecho das declarações removidas no diff:

```diff
-public class EstoqueCRUD {
-public class ProdutosCRUD {
```

Depois, os arquivos foram excluídos. O cadastro de estoque continua sob a rota existente em `Controller.java`:

```java
@PostMapping("/estoque")
public void saveEstoque(@RequestBody EstoqueRequestDTO data) {
    estoques.add(new EstoqueDTO(estoqueIds.incrementAndGet(), data.produtosList(),
            data.geladeiraList()));
}
```

**Teste:** [`registraEstoqueEmMemoria`](https://github.com/Jotas-V/ProBarber-Clean-Code/blob/583d982/src/test/java/com/example/proBarber/ProBarberApplicationTests.java) verifica o fluxo de estoque. Os três testes da branch passaram. A ausência de consumidores de ambas as classes foi conferida por busca no código.

### Métrica em main

| Estado dos sete smells | Quantidade | IDs |
| --- | ---: | --- |
| Tratados integralmente no escopo diagnosticado | 2 | S05 e S06 |
| Parcialmente tratado no ponto de chamada | 1 | S07 |
| PR ainda sem merge | 4 | S01, S02, S03 e S04 |

S06 moveu a representação de cada entrada para `Servicos.gerarTextoRelatorio()`. S07 passou a copiar com `new ItensDeVenda(item)`, e o construtor de seis parâmetros continua disponível. Ambos entraram juntos no [commit e9e4bf0](https://github.com/Jotas-V/ProBarber-Clean-Code/commit/e9e4bf0), direto em `main`. O mesmo commit retirou `GET /item`, uma mudança de comportamento a revisar.

Entre as mudanças integradas há dois grupos do catálogo, Movimentação de recursos e Simplificação de chamadas. Os PRs #1 e #2 acrescentariam Composição de métodos. Organização de dados segue prevista no [plano](../ENTREGA-01.md#plano-de-refatoração).

## Evidências

- [Código da versão original](https://github.com/Jotas-V/ProBarber-Clean-Code/tree/28832993c4e11dcad5375b15ca75450998a68042/src/main/java/com/example/proBarber)
- [Remoção do código morto](https://github.com/Jotas-V/ProBarber-Clean-Code/pull/4/files), [acessores de Produto](https://github.com/Jotas-V/ProBarber-Clean-Code/pull/5/files) e [relações entre testes e refatorações](02-cobertura-de-testes.md)
- [Tópico 10](https://cleancode.venson.dev/slides/topico10-code_smells.html) e [Tópico 11](https://cleancode.venson.dev/slides/topico11-refatoracao.html)

## Roteiro de 1 minuto

Mostre o catálogo e abra o método inteiro no diff do PR #2. Explique como o endpoint acumulava várias tarefas. Em seguida, compare a extração proposta com a movimentação da formatação em S06 e mostre a remoção das duas classes de S05 em `main`.
