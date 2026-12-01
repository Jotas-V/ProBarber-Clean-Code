# ProBarber Backend

O ProBarber é uma API REST para a operação de uma barbearia. A API reúne cadastros de produtos, serviços e itens de venda, controle de estoque e geladeira, relatórios de produtos e serviços e um dashboard de vendas.

O backend usa Java 17, Spring Boot 3.2.4 e Maven. A versão de trabalho em `main` roda sem PostgreSQL e guarda os cadastros em memória. Os dados são perdidos quando a aplicação reinicia.

## Como rodar

Instale o JDK 17 e confira a versão com `java -version`. O Maven Wrapper acompanha o repositório e baixa as dependências na primeira execução.

Abra um terminal na raiz do projeto. No PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

No Linux ou macOS:

```sh
sh ./mvnw spring-boot:run
```

A API fica disponível em `http://localhost:8080`. Para experimentar o fluxo de serviços, execute em outro terminal PowerShell:

```powershell
$servico = @{ id = 1; nomeServico = 'Corte'; valorServico = 35 } | ConvertTo-Json
Invoke-RestMethod -Method Post -Uri 'http://localhost:8080/Servicos' -ContentType 'application/json' -Body $servico
Invoke-RestMethod 'http://localhost:8080/Servicos'
(Invoke-RestMethod 'http://localhost:8080/relatorioServicos').relatorio
```

O relatório mostra o serviço cadastrado, a quantidade de serviços e o total dos valores. Para encerrar a aplicação, pressione Ctrl+C no terminal em que ela está rodando.

## Como rodar os testes

No PowerShell:

```powershell
.\mvnw.cmd test
```

No Linux ou macOS:

```sh
sh ./mvnw test
```

A suíte de `main` usa JUnit 5 e MockMvc para verificar cadastros em memória e o total de vendas no dashboard.

## Projeto de Clean Code

O [dossiê da primeira entrega](ENTREGA-01.md) reúne o diagnóstico, o catálogo de code smells, as medições iniciais e o plano de refatoração. A branch [`original`](https://github.com/Jotas-V/ProBarber-Clean-Code/tree/original) registra a versão legada. O ambiente e as limitações dessa versão estão descritos no dossiê.

Acompanhe as mudanças e as evidências nos [pull requests](https://github.com/Jotas-V/ProBarber-Clean-Code/pulls).

## Checks locais

A configuração de checks foi preparada e testada separadamente. Quando os arquivos de configuração e os hooks estiverem disponíveis na branch, use Node.js 22 e rode os comandos na raiz. No Windows, use Git Bash para executar os hooks.

```sh
npm ci
chmod +x .githooks/pre-commit .githooks/commit-msg
git config --local core.hooksPath .githooks
```

O hook `pre-commit` roda Checkstyle, e `commit-msg` valida Conventional Commits. Exemplo de mensagem válida: `docs: atualiza evidências da entrega`. O workflow de qualidade `.github/workflows/quality.yml` repete os checks em PRs para `main` quando publicado no GitHub.

## Entrega final

- [Índice dos seis blocos](docs/README.md)
- [Changelog](CHANGELOG.md)
- [Evidências e estado dos PRs](docs/05-repositorio.md)

No checkout de `original` em `2883299`, a configuração de persistência legada precisa ser restaurada em ambiente próprio. A reprodução com os arquivos públicos falhou na criação do datasource. Veja o [estado da demonstração](docs/06-documentacao.md#instalação-e-demonstração).
