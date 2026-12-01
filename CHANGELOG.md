# Changelog

Registro das mudanças relevantes da API. A organização segue o [Keep a Changelog](https://keepachangelog.com/pt-BR/1.1.0/).

## [Não publicado]

### Adicionado

- Testes HTTP para cabeçalhos de venda, geladeira e estoque. [Commit 3a58b7f](https://github.com/Jotas-V/ProBarber-Clean-Code/commit/3a58b7f)

### Alterado

- Cabeçalhos, geladeira e estoque passaram a usar armazenamento em memória e a aproveitar os dados enviados nos POSTs. Os registros são descartados quando a aplicação reinicia. [Commit 3a58b7f](https://github.com/Jotas-V/ProBarber-Clean-Code/commit/3a58b7f)
- A montagem da linha de cada serviço passou para `Servicos`, e o cadastro de item passou a usar um construtor de cópia. [Commit e9e4bf0](https://github.com/Jotas-V/ProBarber-Clean-Code/commit/e9e4bf0)

### Removido

- O driver PostgreSQL deixou de ser necessário para iniciar a versão em `main`. [Commit 3a58b7f](https://github.com/Jotas-V/ProBarber-Clean-Code/commit/3a58b7f)
- O commit de S06 e S07 também retirou `GET /item`. O cadastro segue em `POST /item`. [Commit e9e4bf0](https://github.com/Jotas-V/ProBarber-Clean-Code/commit/e9e4bf0)
- As classes sem consumidores `ProdutosCRUD` e `EstoqueCRUD` foram removidas. [PR #4](https://github.com/Jotas-V/ProBarber-Clean-Code/pull/4)

[Não publicado]: https://github.com/Jotas-V/ProBarber-Clean-Code/compare/2883299...583d982
