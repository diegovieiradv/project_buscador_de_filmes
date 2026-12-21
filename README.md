# Buscador de Filmes

Exercício de Java da trilha ONE/Alura. O programa recebe um título pelo terminal, consulta a API do OMDb e transforma a resposta em objetos Java. As buscas da sessão são salvas em `filmes.json` ao sair.

## O que este projeto pratica

- Requisições HTTP com `HttpClient` e leitura de JSON com Gson.
- Conversão dos dados da API para o modelo de domínio `Titulo`.
- Tratamento de erros de conversão do ano e de formato da requisição.
- Serialização da lista de resultados para um arquivo local.

O fluxo principal está em [PrincipalComBuscas.java](src/br/com/alura/screenmatch/principal/PrincipalComBuscas.java). É uma aplicação de terminal, sem interface web ou banco de dados.

## Execução e limites

O código usa Java 11 ou mais recente e precisa do Gson no classpath. O ponto de entrada é `br.com.alura.screenmatch.principal.PrincipalComBuscas`. Digite o título para pesquisar ou `sair` para gravar o JSON e encerrar.

As consultas dependem de internet e de uma chave válida do OMDb. Nesta versão didática, o endereço com a chave está no código e é exibido no terminal. Antes de testar com uma chave própria, separe a credencial do código e não registre a URL completa nos logs. Não reutilize credenciais encontradas no histórico do projeto.
