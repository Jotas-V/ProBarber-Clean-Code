# Arquitetura e dependências

## Antes · original

```mermaid
flowchart LR
  Cliente["Cliente HTTP"] --> Antigo["Controller único"]
  Antigo --> Listas["Listas de produtos, serviços e itens"]
  Antigo --> Repo["3 repositórios Spring Data JPA"]
  Repo --> Banco["PostgreSQL no ambiente legado"]
```

## Depois · main em 583d982

```mermaid
flowchart LR
  Cliente["Cliente HTTP"] --> Atual["Controller"]
  Atual --> Memoria["Listas em memória e IDs locais"]
  Atual --> DTO["DTOs de cabeçalho, geladeira e estoque"]
  Atual --> Servico["Servicos gera a linha do relatório"]
  Atual --> Item["ItensDeVenda copia o objeto"]
```

A preparação de `main` desabilitou a criação automática do datasource e permitiu exercitar os endpoints em memória. Os tipos JPA e os repositórios ainda existem em `main`. O PR #3 propõe separar os controllers por domínio e receber `DadosService` por construtor. A estrutura proposta segue em revisão por causa do conflito no arquivo removido.

| Aspecto | original | main | Proposta no PR #3 |
| --- | --- | --- | --- |
| Entrada HTTP | Um controller | Um controller | Oito controllers para os domínios e relatórios |
| Dados | Listas e repositórios JPA injetados por campo | Listas e DTOs dentro do controller | Controllers dependem de `DadosService` por construtor |
| Dependências diretas do controller em tipos de repositório | 3 | 0 | 0 nos novos controllers |
| Testabilidade | O teste de contexto depende da configuração de persistência | MockMvc pode subir o contexto e testar os cadastros em memória | Pode instanciar cada controller com uma dependência explícita |

A contagem é um recorte do fan-out para tipos de repositório, obtido pelos campos e imports do controller. No fluxo HTTP, as dependências seguem da entrada para os dados e o domínio. No nível de pacotes compilados de `main`, o `jdeps` encontrou o ciclo `com.example.proBarber ↔ com.example.proBarber.dto`. O controller usa os DTOs, e os DTOs ainda referenciam tipos como `Produtos` e `Geladeira` do pacote raiz. O resultado mede dependências estáticas entre pacotes. Os dados em memória deixam de existir ao reiniciar. A separação do PR #3 deve preservar o tratamento de S06 e S07 já em `main` e revisar o contrato de `GET /` e `GET /item`.

### Verificação das dependências

```text
jdeps -verbose:package -filter:none --ignore-missing-deps target/classes
com.example.proBarber     -> com.example.proBarber.dto
com.example.proBarber.dto -> com.example.proBarber
```

Execute após `mvnw.cmd -B -ntp compile` no commit `583d982`. As duas linhas acima são as arestas internas relevantes da saída.

## Evidências

- [Controller em original](https://github.com/Jotas-V/ProBarber-Clean-Code/blob/2883299/src/main/java/com/example/proBarber/Controller.java) e [Controller em main](https://github.com/Jotas-V/ProBarber-Clean-Code/blob/583d982/src/main/java/com/example/proBarber/Controller.java)
- [Preparação para memória](https://github.com/Jotas-V/ProBarber-Clean-Code/commit/3a58b7f), [S06 e S07](https://github.com/Jotas-V/ProBarber-Clean-Code/commit/e9e4bf0) e [proposta de divisão](https://github.com/Jotas-V/ProBarber-Clean-Code/pull/3/files)

## Roteiro de 1 minuto

Compare os dois diagramas e explique o efeito da retirada do datasource na execução dos testes. No PR #3, mostre um controller pequeno e a dependência de `DadosService`. Informe o estado do conflito e o que deve ser preservado.
