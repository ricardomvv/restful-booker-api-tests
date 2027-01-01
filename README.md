# RestfulBooker API Test Automation

Projeto de automação de testes funcionais de API REST desenvolvido em Java com Rest Assured, JUnit 5, Maven, Hamcrest e Allure Report.

O projeto utiliza a API pública Restful Booker para praticar a automação de operações de reservas de hotéis, incluindo autenticação, criação, consulta, atualização e exclusão.

## Visão geral

A automação valida os códigos de resposta HTTP, os dados retornados pela API e a estrutura JSON das reservas.

Os testes utilizam identificadores gerados durante a execução para permitir a criação de reservas próprias e reduzir a dependência de dados existentes no ambiente.

O projeto também integra o Allure Report para geração e visualização dos resultados dos testes.

## Tecnologias e ferramentas

| Tecnologia | Versão no projeto | Finalidade |
| --- | --- | --- |
| Java | 11 | Linguagem de programação utilizada na automação. |
| Maven | Não fixada | Gerenciamento de dependências e execução dos testes. |
| Rest Assured | 5.3.2 | Envio de requisições HTTP e validação de respostas. |
| JUnit Jupiter | 5.10.2 | Organização e execução dos testes automatizados. |
| Hamcrest | 2.2 | Validação dos valores retornados pela API. |
| TestNG | 7.10.2 | Utilizado atualmente para registro de logs com `Reporter`. |
| JSON Schema Validator | 5.5.2 | Validação da estrutura das respostas JSON. |
| Allure JUnit 5 | 2.23.0 | Integração dos testes JUnit 5 com o Allure. |
| Allure Maven Plugin | 2.15.2 | Geração e visualização dos relatórios pelo Maven. |
| Allure Report | 2.23.0 | Versão configurada para geração dos relatórios. |
| Maven Surefire Plugin | 3.2.5 | Execução dos testes durante o ciclo Maven. |
| JSON | Formato de dados | Representação dos payloads e das respostas da API. |

As dependências, os plugins e as configurações de compilação estão definidos no arquivo `pom.xml`.

O projeto utiliza Java 11, codificação UTF-8 e a versão `1.0-SNAPSHOT`.

## Estrutura do projeto

```text
RestfulBooker/
├── .gitignore
├── pom.xml
├── README.md
└── src/
    ├── main/
    │   └── java/
    │       └── org/
    │           └── example/
    │               └── Main.java
    └── test/
        ├── java/
        │   ├── BookingEndpoint.java
        │   └── BookingTest.java
        └── resources/
            ├── payloads/
            │   ├── reserva.json
            │   └── atualizacao_completa.json
            └── schemas/
                └── booking-schema.json
```

### Principais arquivos

- `BookingEndpoint.java` — concentra as requisições HTTP e as validações das respostas.
- `BookingTest.java` — contém os cenários de teste executados pelo JUnit 5.
- `reserva.json` — payload utilizado para criar reservas.
- `atualizacao_completa.json` — payload utilizado na atualização completa de uma reserva.
- `booking-schema.json` — contrato JSON utilizado na validação da resposta de criação de reservas.
- `pom.xml` — configuração das dependências, plugins e versões do projeto.
- `.gitignore` — define arquivos e diretórios locais que devem permanecer fora do controle de versão.

## Cobertura dos testes

| Método de teste | Operação | Validações |
| --- | --- | --- |
| `testCreateToken` | POST `/auth` | Status HTTP 200 e extração do token. |
| `testGetBooking` | GET `/booking/` | Status HTTP 200. |
| `testGetBookingId` | GET `/booking/{id}` | Status HTTP 200 e valores dos campos da reserva criada. |
| `testCreateBooking` | POST `/booking` | Status HTTP 200, JSON Schema e extração do ID. |
| `testUpdateBooking` | PUT `/booking/{id}` | Status HTTP 200 e dados da atualização completa. |
| `testPartialUpdateBooking` | PATCH `/booking/{id}` | Status HTTP 200, alteração de nome e sobrenome e preservação dos campos verificados. |
| `testDeleteBooking` | DELETE `/booking/{id}` | Status HTTP 201. |

## Endpoints da API

URL base utilizada pelo projeto

```text
https://restful-booker.herokuapp.com
```

| Método HTTP | Endpoint | Autenticação | Finalidade |
| --- | --- | --- | --- |
| POST | `/auth` | Não | Gerar um token de autenticação. |
| GET | `/booking` | Não | Listar identificadores de reservas. |
| GET | `/booking/{id}` | Não | Consultar uma reserva. |
| POST | `/booking` | Não | Criar uma reserva. |
| PUT | `/booking/{id}` | Sim | Atualizar uma reserva integralmente. |
| PATCH | `/booking/{id}` | Sim | Atualizar parcialmente uma reserva. |
| DELETE | `/booking/{id}` | Sim | Excluir uma reserva. |

## Autenticação

As operações de atualização e exclusão utilizam um token de autenticação.

O token é obtido por meio de uma requisição POST ao endpoint `/auth`.

### Fluxo de autenticação

1. Enviar as credenciais de teste ao endpoint `/auth`.
2. Validar o status HTTP 200.
3. Extrair o token retornado no JSON.
4. Enviar o token como cookie nas requisições protegidas.

Exemplo de utilização no Rest Assured

```java
String token = bookingEndpoint.getToken();
```

O cookie é enviado com o comando

```java
.cookie("token", token)
```

## Criação e reutilização do ID da reserva

Após criar uma reserva, a automação extrai o identificador retornado pela API.

```java
int bookingId = bookingEndpoint.createBookings();
```

O identificador é utilizado nas operações seguintes.

```java
bookingEndpoint.getBookingsId(bookingId);
```

```java
bookingEndpoint.updateBooking(bookingId, token);
```

Essa abordagem permite que os testes utilizem reservas criadas durante a própria execução.

## Atualização completa de reserva

O teste de atualização completa utiliza o método HTTP PUT.

O payload é carregado do arquivo

```text
src/test/resources/payloads/atualizacao_completa.json
```

Exemplo de payload

```json
{
  "firstname": "Ricardo",
  "lastname": "Atualizacao",
  "totalprice": 498,
  "depositpaid": true,
  "bookingdates": {
    "checkin": "2026-12-23",
    "checkout": "2026-12-26"
  },
  "additionalneeds": "Dinner"
}
```

O teste valida o status HTTP 200 e os valores dos campos retornados.

## Atualização parcial de reserva

O teste de atualização parcial utiliza o método HTTP PATCH.

O payload contém somente os campos que devem ser alterados.

```json
{
  "firstname": "Eduardo",
  "lastname": "Oliver"
}
```

O teste verifica se o nome e o sobrenome foram atualizados e se os valores de preço e depósito permanecem conforme os dados originais.

## Exclusão de reserva

O teste de exclusão utiliza o método HTTP DELETE.

O fluxo executado consiste em

1. Criar uma reserva.
2. Recuperar o identificador da reserva.
3. Gerar um token de autenticação.
4. Enviar a requisição DELETE.
5. Validar o status HTTP 201 retornado pela API.

## Validação de JSON Schema

O projeto utiliza JSON Schema para validar a estrutura da resposta de criação de reservas.

O arquivo utilizado está localizado em

```text
src/test/resources/schemas/booking-schema.json
```

O schema define os campos obrigatórios e seus tipos, incluindo

- `bookingid` como número inteiro.
- `booking` como objeto.
- `firstname` e `lastname` como strings.
- `totalprice` como número inteiro.
- `depositpaid` como booleano.
- `bookingdates` como objeto com datas.
- `additionalneeds` como string.

A validação é realizada com

```java
.body(matchesJsonSchemaInClasspath("schemas/booking-schema.json"))
```

Essa validação ajuda a identificar alterações na estrutura ou nos tipos dos dados retornados pela API.

## Pré-requisitos

Para executar o projeto, é necessário ter

- JDK 11 ou superior, com suporte à compilação para Java 11.
- Apache Maven instalado.
- Acesso à internet para baixar as dependências e acessar a API pública.

Confira as versões instaladas

```bash
java -version
mvn -version
```

## Como executar os testes

Abra o terminal na raiz do projeto, onde está localizado o arquivo `pom.xml`.

### Executar todos os testes

```bash
mvn test
```

### Executar a classe BookingTest

```bash
mvn -Dtest=BookingTest test
```

### Executar um teste específico

Exemplo de execução do teste de atualização parcial

```bash
mvn "-Dtest=BookingTest#testPartialUpdateBooking" test
```

### Limpar e executar os testes

```bash
mvn clean test
```

O comando `clean` remove os arquivos gerados anteriormente na pasta `target`.

## Allure Report

O projeto utiliza o Allure Report para visualizar os resultados dos testes em uma interface HTML.

### Gerar e abrir o relatório

Primeiro, execute os testes

```bash
mvn test
```

Depois, abra o relatório

```bash
mvn allure:serve
```

O Maven iniciará um servidor local e abrirá o relatório no navegador.

### Gerar o relatório HTML

Para gerar os arquivos do relatório

```bash
mvn allure:report
```

### Diretórios dos resultados

| Diretório | Finalidade |
| --- | --- |
| `target/allure-results/` | Resultados brutos coletados pelo Allure. |
| `target/site/allure-maven-plugin/` | Relatório HTML gerado pelo plugin Maven. |
| `target/surefire-reports/` | Relatórios de execução do Maven Surefire. |
| `.allure/` | Instalação local do Allure utilizada pelo plugin. |

As versões do plugin e do gerador de relatórios são configuradas no `pom.xml`.

## Organização do Git

O arquivo `.gitignore` evita que arquivos gerados e configurações locais sejam incluídos em novos commits.

Conteúdo do arquivo

```gitignore
target/
.allure/
.idea/
*.iml
```

| Arquivo ou diretório | Motivo |
| --- | --- |
| `target/` | Contém arquivos compilados e resultados gerados pelo Maven. |
| `.allure/` | Contém a instalação local do Allure. |
| `.idea/` | Contém configurações locais do IntelliJ IDEA. |
| `*.iml` | Arquivos de configuração de módulos do IntelliJ IDEA. |

Esses diretórios podem ser gerados localmente durante o desenvolvimento e a execução dos testes.

## Observações

- Os testes utilizam uma API pública destinada à prática de automação.
- A disponibilidade dos testes depende da conexão com o serviço externo.
- As reservas utilizadas pelos testes são criadas durante a execução dos respectivos cenários.
- Algumas reservas criadas pelos testes permanecem no ambiente após a execução.
- Os payloads de criação e atualização completa são armazenados em arquivos JSON.
- O payload da atualização parcial está definido diretamente no método Java.

## Próximas melhorias

- [ ] Validar a exclusão da reserva com uma consulta GET após o DELETE.
- [ ] Validar a persistência dos dados após PUT e PATCH.
- [ ] Implementar a limpeza automática das reservas criadas pelos testes.
- [ ] Adicionar cenários negativos de autenticação.
- [ ] Adicionar testes com payloads inválidos.
- [ ] Melhorar a organização dos logs de requisição e resposta.
- [ ] Padronizar a leitura dos arquivos de payload.
- [ ] Alinhar as versões das dependências do Rest Assured.
- [ ] Integrar a execução dos testes a uma pipeline de CI.

## Referências

- [Restful Booker](https://restful-booker.herokuapp.com/apidoc/index.html)
- [Rest Assured](https://rest-assured.io/)
- [JUnit 5](https://junit.org/junit5/)
- [Hamcrest](https://hamcrest.org/JavaHamcrest/)
- [Apache Maven](https://maven.apache.org/)
- [Allure Report](https://allurereport.org/)
- [Allure Maven Integration](https://allurereport.org/docs/integrations-maven/)