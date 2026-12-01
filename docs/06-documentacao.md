# Documentação

| Documento | O que cobre |
| --- | --- |
| [README](../README.md) | Contexto, instalação, execução, testes, checks locais e demonstração |
| [Changelog](../CHANGELOG.md) | Alterações integradas, organizadas por tipo conforme Keep a Changelog |
| [Dossiê inicial](../ENTREGA-01.md) | Escopo, baseline, catálogo e plano |
| [Índice da apresentação](README.md) | Os seis blocos e os respectivos roteiros |

## Instalação e demonstração

1. Instale o JDK 17.
2. Na raiz da versão `main`, execute `.\mvnw.cmd spring-boot:run` no PowerShell ou `sh ./mvnw spring-boot:run` no Linux/macOS.
3. Cadastre um serviço, consulte `GET /Servicos` e abra `GET /relatorioServicos`. O [README](../README.md#como-rodar) traz os comandos completos.
4. Na demonstração do legado, use o hash `2883299`. A execução pública repetida falhou na inicialização porque faltam URL e driver do datasource. O baseline histórico com configuração de banco registrou também um erro de mapeamento JPA de `Geladeira`. Se o legado continuar indisponível, apresente o código e o erro observado e registre que o requisito de rodar as duas versões segue pendente.

## Licença

A proposta é **MIT**, por permitir estudar, modificar e redistribuir o projeto mantendo o aviso de autoria. O repositório público ainda não tem arquivo de licença. A equipe precisa confirmar os titulares e aprovar a adoção antes de publicar o arquivo `LICENSE`.

O dossiê mediu 885 linhas Java de produção em `original`. O enunciado prevê 400 a 800. A aceitação da exceção segue pendente no registro do dossiê.

## Evidências

- [README](../README.md), [changelog](../CHANGELOG.md), [Keep a Changelog](https://keepachangelog.com/pt-BR/1.1.0/) e [texto da licença MIT](https://opensource.org/license/mit)
- [Versão original](https://github.com/Jotas-V/ProBarber-Clean-Code/tree/2883299), [versão medida de main](https://github.com/Jotas-V/ProBarber-Clean-Code/tree/583d982) e [limitações do legado](../ENTREGA-01.md#riscos-limitações-e-exclusões)

## Roteiro de 1 minuto

Abra o README e mostre o comando de execução. No changelog, destaque o armazenamento em memória e a remoção das classes sem uso. Explique o estado da licença e da demonstração do legado.
