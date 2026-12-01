# Repositório

[Repositório público](https://github.com/Jotas-V/ProBarber-Clean-Code). Em 1º de dezembro de 2026, `original` apontava para `2883299` e `main` para `583d982`. O dossiê e os PRs registram a divisão do trabalho. A consulta de issues públicas voltou sem registros fora dos PRs.

| PR | Autor | Revisor ou evidência | Smell ou finalidade | Criação | Merge | Status |
| --- | --- | --- | --- | --- | --- | --- |
| [#1](https://github.com/Jotas-V/ProBarber-Clean-Code/pull/1) | Jotas-V | — | S04 · Resposta de sucesso | 29/11 11:39 | — | Aberto |
| [#2](https://github.com/Jotas-V/ProBarber-Clean-Code/pull/2) | Jotas-V | — | S02 · Relatório | 29/11 11:39 | — | Aberto |
| [#3](https://github.com/Jotas-V/ProBarber-Clean-Code/pull/3) | AmonAmarth2003 | Jotas-V, comentário | S01 · Controllers | 30/11 20:13 | — | Aberto com conflito |
| [#4](https://github.com/Jotas-V/ProBarber-Clean-Code/pull/4) | AmonAmarth2003 | Jotas-V, comentário | S05 · Código morto | 01/12 13:05 | 01/12 18:06 | Integrado |
| [#5](https://github.com/Jotas-V/ProBarber-Clean-Code/pull/5) | davi-carlos | — | S03 · Acessores de produto | 01/12 16:09 | — | Aberto |
| [#6](https://github.com/Jotas-V/ProBarber-Clean-Code/pull/6) | AmonAmarth2003 | — | Testes de produto | 01/12 17:12 | — | Aberto |

Datas em horário de São Paulo, ano 2026. O travessão indica ausência de registro na consulta.

| PR | Comentário | Correção | Aprovação formal |
| --- | --- | --- | --- |
| #3 | [Conflito no controller](https://github.com/Jotas-V/ProBarber-Clean-Code/pull/3#issuecomment-7326257620). Pode bloquear o merge. | Pendente. A branch ainda conflita com S06 e S07. | Sem registro na consulta. |
| #4 | [Verificação de referências às classes removidas](https://github.com/Jotas-V/ProBarber-Clean-Code/pull/4#issuecomment-7325741583). Comentário de confirmação, sem classificação registrada. | O comentário não solicitou correção. | Sem registro na consulta. O [merge](https://github.com/Jotas-V/ProBarber-Clean-Code/commit/583d982) consta no histórico. |

S06 e S07 entraram no mesmo commit direto em `main`.

## Histórico entre original e main

`git log --oneline --graph origin/original..origin/main`

```text
*   583d982 Merge pull request #4 from Jotas-V/codex/S05-codigo-morto
|\
| * f55d76c refator: removido código morto
* | e9e4bf0 Refatorar S06 e S07
|/
* aad9e5c docs: revisa dossie da primeira entrega
* 0d863d4 docs: registra baseline publicado sem credenciais
* 3a58b7f fix: executa o backend sem PostgreSQL
* d1e85db docs: adiciona link do repositorio publico
* a3ae209 docs: registra diagnostico inicial de clean code
```

`git shortlog -sn origin/original..origin/main`

```text
5  JoaoRocha
1  JotasV
1  William Manoel B. Mesquita
1  unknown
```

Os nomes acima são os autores registrados no Git. A contagem de commits é distinta das autorias de PR.

## Requisitos em aberto

| Requisito | Estado observado |
| --- | --- |
| Pelo menos dois PRs autorados e dois revisados por integrante | Seis PRs no total, sendo cinco de refatoração e um de testes. Para quatro integrantes, a regra de autoria exige pelo menos oito PRs. |
| Aprovação por colega, comentário classificado e resolvido, checks verdes | Há comentários na conversa. A consulta não encontrou aprovações formais nesses PRs. |
| Proteção de `original` e `main` | GitHub retornou ambas sem proteção. O hash publicado de `original` coincide com o do dossiê. |
| Template de PR, CI e hooks | [Template](../.github/pull_request_template.md), workflow `.github/workflows/quality.yml` e hooks em `.githooks/` preparados localmente. Ativação no GitHub pendente. |
| Conventional Commits | A configuração passa a testar novas mensagens. O histórico inclui mensagens antigas fora do padrão. |

## Evidências

- [Comparação de branches](https://github.com/Jotas-V/ProBarber-Clean-Code/compare/2883299...583d982), [lista de PRs](https://github.com/Jotas-V/ProBarber-Clean-Code/pulls?q=is%3Apr) e [merge do #4](https://github.com/Jotas-V/ProBarber-Clean-Code/commit/583d982)
- [Enunciado](https://cleancode.venson.dev/projetos/projeto_refatoracao/) e [instruções de instalação dos checks](../README.md#checks-locais)

## Roteiro de 1 minuto

Abra a lista de PRs e mostre a remoção do código morto e o comentário de verificação. Aponte o conflito do #3 e o commit que o causou. Mostre o gráfico do histórico e diga quais evidências de review e checks ainda faltam.
