# Desafio Técnico Itaú- API de Transações e Estatísticas

Este projeto foi desenvolvido como solução para o desafio técnico proposto no repositório [desafio-itau-vaga-99-junior](https://github.com/rafaellins-itau/desafio-itau-vaga-99-junior). 
Ele consiste em uma API RESTful para gerenciar transações financeiras e calcular estatísticas baseadas nas transações realizadas nos últimos 60 segundos (janela configurável). 
Todos os dados são armazenados **em memória**, sem banco de dados.

## Tecnologias Utilizadas

- **Java 21**
- **Spring Boot 4x**
- **Maven**
- **Jakarta Validation**
- **Spring Boot Actuator**
- **springdoc-openapi (Swagger UI)**
- **SLF4J**
- **Docker**

## Funcionalidades

A API implementa as seguintes funcionalidades:

### Transações (`/transacao`)
- **`POST /transacao`**: Registra uma nova transação. O corpo da requisição deve conter `valor` e `dataHora` no formato JSON.
- **`DELETE /transacao`**: Remove todas as transações registradas.

### Estatísticas (`/estatistica`)
- **`GET /estatistica`**: Retorna estatísticas das transações realizadas na janela configurada (padrão: últimos 60 segundos), incluindo:
  - Quantidade de transações (`count`)
  - Soma dos valores (`sum`)
  - Média dos valores (`avg`)
  - Valor mínimo (`min`)
  - Valor máximo (`max`)

### Monitoramento
- **`GET /actuator/health`**: Verificação de saúde da aplicação.

## Estrutura do Projeto

- **`controller`**: Controladores REST responsáveis por expor os endpoints da API.
- **`service`**: Regras de negócio, registro de transações e cálculo das estatísticas.
- **`repository`**: Armazenamento e consulta dos dados em memória.
- **`model`**: Modelo de domínio utilizado na aplicação (`Transaction`).
- **`dto`**: Formatos de entrada e saída da API.
- **`exception`**: Tratamento centralizado de exceções e erros de validação.

## Como Executar o Projeto

1. Certifique-se de ter o **Java 21** instalado em sua máquina (o Maven já vem no projeto pelo wrapper `mvnw`).
2. Clone este repositório (ou acesse diretamente [desafio-api-itau](https://github.com/erykamarcal/desafio-api-itau)):
   ```bash
   git clone https://github.com/erykamarcal/desafio-api-itau.git
3. Navegue até o diretório do projeto:
   ```bash
   cd desafio-api-itau
   ```
4. Compile e execute o projeto:
   ```bash
   ./mvnw spring-boot:run
   ```
5. A API estará disponível em `http://localhost:8080`.

### Como rodar os testes

```bash
./mvnw test
```

### Executando com Docker

```bash
docker build -t desafio-itau .
docker run -p 8080:8080 desafio-itau
```

### Configurando a janela de tempo

O padrão é **60 segundos**, mas pode ser alterado via `application.properties` (`estatistica.janela-segundos`), por argumento no Maven ou por variável de ambiente no Docker:

```bash
# Via Maven
./mvnw spring-boot:run -Dspring-boot.run.arguments=--estatistica.janela-segundos=120

# Via Docker
docker run -p 8080:8080 -e ESTATISTICA_JANELA_SEGUNDOS=120 desafio-itau
```

### Documentação e monitoramento

- **Swagger UI:** `http://localhost:8080/swagger-ui/index.html`
- **Contrato OpenAPI (JSON):** `http://localhost:8080/v3/api-docs`
- **Healthcheck:** `http://localhost:8080/actuator/health`

## Exemplos de Requisições

### Criar uma Transação
**`POST /transacao`**
```json
{
  "valor": 100.50,
  "dataHora": "2026-12-22T12:00:00.000-03:00"
}
```
Resposta: `201 Created`, sem corpo. A `dataHora` precisa estar dentro da janela configurada (padrão: 60 segundos) para entrar nas estatísticas.

### Consultar Estatísticas
**`GET /estatistica`**
```json
{
  "count": 2,
  "sum": 200.00,
  "avg": 100.00,
  "min": 50.00,
  "max": 150.00
}
```
Quando não há transações na janela de tempo, todos os campos retornam `0`.

## Tratamento de Erros

Conforme o enunciado, as respostas de erro do `POST /transacao` não possuem corpo. O motivo de cada rejeição é registrado no log (nível `WARN`).

- **400 Bad Request**: Quando o corpo da requisição está malformado (JSON inválido, data ou valor com formato incorreto).
- **422 Unprocessable Entity**: Quando os dados enviados não atendem às validações (campo ausente, valor negativo ou data no futuro).

## Decisões de Projeto

- **Uso de `double` nos valores monetários:** O enunciado exige o tipo `double` (decimal de ponto flutuante) no contrato da API.
- **Validação no DTO** (`@NotNull`, `@PositiveOrZero`, `@PastOrPresent`), convertida em `422` ou `400` pelo `GlobalExceptionHandler`.
- **`ConcurrentLinkedQueue`** como armazenamento, por ser segura para requisições concorrentes, isolada atrás de um repositório.
- **`DoubleSummaryStatistics`** para calcular as cinco estatísticas em uma única passada. A lista vazia é tratada à parte.
- **Janela de tempo configurável** via `estatistica.janela-segundos` no `application.properties` (padrão: `60`), podendo ser sobrescrita por variável de ambiente no Docker.
- **Logs** sem o valor das transações (dado sensível). O tempo de cálculo das estatísticas é medido com `System.nanoTime()` e registrado em `DEBUG` para evitar excesso de logs INFO.

## Melhorias Futuras
- Em sistemas financeiros, a melhor abordagem é utilizar `BigDecimal` para evitar erros de precisão de ponto flutuante.
- Descartar as transações que saíram da janela de tempo. Hoje a memória cresce com o uso e cada consulta percorre todas as transações.
- Retornar um JSON com o motivo de cada erro, caso o requisito de resposta sem corpo seja removido.
- Injetar um `Clock` para facilitar testes da borda exata da janela de tempo.

## Autor

Este projeto foi desenvolvido por **[Eryka Marçal](https://github.com/erykamarcal)** como parte do desafio técnico.
