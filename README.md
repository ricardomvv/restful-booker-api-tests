# RestfulBooker

Projeto de automação de testes funcionais da API REST Restful Booker, desenvolvido em Java com Maven, Rest Assured, JUnit 5 e Hamcrest.

## Visão geral

O projeto consulta reservas de hotel na API pública e valida o status HTTP e os campos da resposta JSON. Atualmente, os testes ativos cobrem a listagem de reservas e a consulta de uma reserva por identificador.

## Tecnologias e versões

| Tecnologia | Versão no projeto | Uso |
| --- | --- | --- |
| Java | 11 | Linguagem dos testes e nível de compilação configurado no Maven. |
| Apache Maven | Não fixada | Gerencia dependências, compilação e execução do ciclo de testes. |
| Rest Assured | 5.3.2 | Monta requisições HTTP e valida respostas da API. |
| JUnit Jupiter API | 5.10.3 | Fornece a anotação `@Test` para identificar os testes. |
| Hamcrest | 2.2 | Fornece os comparadores `equalTo` e `is` para validar os dados. |
| JSON | Formato de dados | Representa os dados de reserva no arquivo de exemplo e nas respostas. |

As versões e configurações de compilação são definidas em `pom.xml`. O projeto tem a versão `1.0-SNAPSHOT` e usa UTF-8 como codificação de origem.

## Estrutura

```text
RestfulBooker/
├── pom.xml
├── README.md
└── src/
    ├── main/java/org/example/
    │   └── Main.java
    └── test/
        ├── java/
        │   └── BookingTests.java
        └── resources/payload/
            └── reserva.json
```

- `Main.java` contém uma classe inicial com o método principal.
- `BookingTests.java` reúne os testes de consulta e suas validações.
- `reserva.json` contém um exemplo de dados de reserva. Os testes atuais não carregam esse arquivo.
- `pom.xml` declara as dependências e a versão de compilação do Java.

## Pré-requisitos

- JDK 11 ou superior, com a versão 11 disponível para compilar o projeto.
- Apache Maven instalado e disponível no terminal.
- Acesso à internet para baixar dependências e consultar a API pública.

Confira as versões instaladas.

```bash
java -version
mvn -version
```

## Como executar

Abra o terminal na pasta que contém `pom.xml` e execute o ciclo de testes.

```bash
mvn test
```

Para selecionar a classe de testes.

```bash
mvn -Dtest=BookingTests test
```

O POM declara a API do JUnit Jupiter, mas não fixa a versão do Maven Surefire nem declara explicitamente o mecanismo de execução do JUnit. Caso o Maven informe que nenhum teste foi executado, verifique a configuração do Surefire e do JUnit Jupiter antes de interpretar o resultado. Quando executados pelo Surefire, os relatórios normalmente ficam em `target/surefire-reports/`.

## Testes existentes

| Método | Operação | Validações |
| --- | --- | --- |
| `testGetBooking` | GET `/booking/` | Status HTTP 200. |
| `testGetBookingID` | GET `/booking/595` | Status 200, nome, sobrenome, preço, depósito, datas e solicitações adicionais. |

O método de criação de reserva está comentado e não é executado. O segundo teste usa um identificador e valores fixos. Como a API pública pode reiniciar seus dados, esse cenário pode falhar quando a reserva esperada não existir. Para tornar o teste independente dos dados compartilhados, considere criar uma reserva de teste e usar o identificador retornado.

## API de referência

A URL base configurada nos testes é `https://restful-booker.herokuapp.com`.

| Método HTTP | Rota | Finalidade |
| --- | --- | --- |
| GET | `/ping` | Consultar o estado do serviço. |
| GET | `/booking` | Listar identificadores de reservas. |
| GET | `/booking/{id}` | Consultar uma reserva. |
| POST | `/booking` | Criar uma reserva. |
| PUT | `/booking/{id}` | Atualizar uma reserva integralmente. |
| PATCH | `/booking/{id}` | Atualizar parte de uma reserva. |
| DELETE | `/booking/{id}` | Excluir uma reserva. |

A tabela descreve a API de referência. A cobertura automatizada atual se limita às consultas indicadas na seção anterior.

## Dados de exemplo

O arquivo `src/test/resources/payload/reserva.json` contém um exemplo de reserva com nome, sobrenome, preço, indicação de pagamento do depósito, datas e solicitações adicionais.

## Referências

- [Restful Booker — documentação da API](https://restful-booker.herokuapp.com/apidoc/index.html)
- [Rest Assured](https://rest-assured.io/)
- [JUnit 5](https://junit.org/junit5/)
- [Hamcrest](https://hamcrest.org/JavaHamcrest/)
- [Apache Maven](https://maven.apache.org/)

