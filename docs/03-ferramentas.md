# Ferramentas

As medições em `main` foram feitas no commit `583d982`. O template e a automação abaixo acompanham esta entrega local e ainda precisam entrar no GitHub.

| Ferramenta e versão | Finalidade | Configuração ou comando | Evidência |
| --- | --- | --- | --- |
| Java 17, Maven Wrapper 3.9.5, Spring Boot 3.2.4 | Compilar e rodar a API | [POM publicado](https://github.com/Jotas-V/ProBarber-Clean-Code/blob/583d982/pom.xml), [Maven Wrapper publicado](https://github.com/Jotas-V/ProBarber-Clean-Code/blob/583d982/.mvn/wrapper/maven-wrapper.properties) | [Instruções e demonstração](../README.md) |
| JUnit 5 e MockMvc, via Spring Boot Test 3.2.4 | Testar os contratos HTTP | [POM publicado](https://github.com/Jotas-V/ProBarber-Clean-Code/blob/583d982/pom.xml) e `mvnw.cmd test` | 3 testes em `main`. [Cobertura](02-cobertura-de-testes.md) |
| JaCoCo 0.8.13 | Medir linhas e branches | `prepare-agent`, `test` e `report` no workflow `.github/workflows/quality.yml` | 51/314 linhas e 0/44 branches em `main` |
| Checkstyle 9.3 via plugin Maven 3.4.0 | Diagnóstico e lint Java | Perfil `sun_checks.xml` no diagnóstico. Perfil de CI e hook em `config/checkstyle/checkstyle.xml` com quatro regras. | 605 violações no diagnóstico padrão de `main`. O perfil de verificação tem escopo menor e passou localmente com 0 violações no commit medido. |
| Spotless e google-java-format | Formatação prevista | Versões e integração ainda pendentes. [Plano inicial](../ENTREGA-01.md#ferramentas-previstas) | Sem execução registrada |
| GitHub Actions | Executar testes, lint, cobertura e validação dos commits | `.github/workflows/quality.yml` | Configuração preparada localmente. Primeira execução hospedada pendente. |
| Hooks Git | Validar antes do commit | `.githooks/pre-commit` para Java e `.githooks/commit-msg` para a mensagem | O pre-commit passou localmente. O commit-msg aceitou uma mensagem convencional e rejeitou outra fora do padrão. Instalação via `core.hooksPath`. [Comandos](../README.md#checks-locais) |
| commitlint 19.8.1 | Validar Conventional Commits | `commitlint.config.cjs` e `package-lock.json` | O hook valida a mensagem local. O CI verifica o intervalo de commits do PR. |
| Codex, agente baseado em GPT-6 | Apoio no diagnóstico, medições, PRs #1 e #2, slides e redação | Declarações no [dossiê](../ENTREGA-01.md) e nos PRs | A revisão humana dos PRs #1 e #2 segue pendente. A versão exata do modelo da primeira sessão não foi registrada. |

O perfil de CI verifica instruções vazias, a correspondência entre `equals` e `hashCode`, passagem involuntária em `switch` e sufixo maiúsculo em literais `long`. Para manter comparabilidade com o diagnóstico da primeira entrega, rode o relatório completo à parte:

```powershell
.\mvnw.cmd -B -ntp org.apache.maven.plugins:maven-checkstyle-plugin:3.4.0:checkstyle
```

## Evidências

- `.github/workflows/quality.yml`, [template do PR](../.github/pull_request_template.md) e `config/checkstyle/checkstyle.xml`
- [PR #1](https://github.com/Jotas-V/ProBarber-Clean-Code/pull/1) e [PR #2](https://github.com/Jotas-V/ProBarber-Clean-Code/pull/2) com declarações de IA

## Roteiro de 1 minuto

Mostre o Maven Wrapper e o relatório de cobertura. Explique quais regras rodam no perfil de verificação e por que os 605 apontamentos vêm de outro perfil. Abra o workflow e os hooks. Cite a contribuição do Codex e o estado da revisão humana.
