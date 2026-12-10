# Campus Car

Aplicação web para conectar estudantes que oferecem caronas a pessoas que precisam se deslocar entre o campus e outras regiões.

## Funcionalidades

- Cadastro e listagem de usuários, com identificação de motoristas.
- Cadastro, edição e listagem de caronas, com origem, destino, disponibilidade e vagas.
- Criação, edição e listagem de solicitações de carona.
- Validação dos dados e das regras de integridade no serviço e no banco de dados.

## Tecnologias

- Java 21
- Spring Boot
- Spring MVC e Thymeleaf
- Spring JDBC com `JdbcTemplate`
- H2 em memória
- Maven

## Estrutura do projeto

```text
campus-car/
|-- .mvn/
|   `-- wrapper/
|-- mvnw
|-- mvnw.cmd
|-- pom.xml
|-- src/
|   |-- main/
|   |   |-- java/com/mvp/campuscar/
|   |   |   |-- CampuscarApplication.java
|   |   |   |-- controller/
|   |   |   |   |-- CaronaController.java
|   |   |   |   |-- HomeController.java
|   |   |   |   |-- SolicitacaoController.java
|   |   |   |   `-- UsuarioController.java
|   |   |   |-- model/
|   |   |   |   |-- Carona.java
|   |   |   |   |-- Solicitacao.java
|   |   |   |   `-- Usuario.java
|   |   |   |-- repository/
|   |   |   |   |-- CaronaRepository.java
|   |   |   |   |-- SolicitacaoRepository.java
|   |   |   |   `-- UsuarioRepository.java
|   |   |   `-- service/
|   |   |       |-- CaronaService.java
|   |   |       `-- SolicitacaoService.java
|   |   `-- resources/
|   |       |-- application.properties
|   |       |-- data.sql
|   |       |-- schema.sql
|   |       |-- static/
|   |       |   |-- css/
|   |       |   |   `-- style.css
|   |       |   `-- js/
|   |       |       `-- main.js
|   |       `-- templates/
|   |           |-- error/
|   |           |   `-- 404.html
|   |           |-- base.html
|   |           |-- carona-form.html
|   |           |-- caronas.html
|   |           |-- solicitacao-form.html
|   |           |-- solicitacoes.html
|   |           |-- usuario-form.html
|   |           `-- usuarios.html
|   `-- test/
|       `-- java/com/mvp/campuscar/
|           `-- CampuscarApplicationTests.java
```

### Responsabilidades dos diretórios

- `controller/`: recebe as requisições web e prepara os dados para as páginas.
- `model/`: representa usuários, caronas e solicitações, incluindo validações dos campos.
- `repository/`: realiza operações de persistência com JDBC.
- `service/`: aplica regras de negócio e validações.
- `resources/templates/`: contém as páginas renderizadas pelo Thymeleaf.
- `resources/static/`: contém arquivos estáticos, como CSS e JavaScript.
- `resources/schema.sql` e `resources/data.sql`: criam e populam o banco H2.
- `src/test/`: contém os testes automatizados da aplicação.

## Como executar

É necessário ter o JDK 21 instalado. Os scripts do Maven Wrapper estão incluídos no repositório.

No Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

No Linux ou macOS:

```bash
./mvnw spring-boot:run
```

Após iniciar, acesse [http://localhost:8080](http://localhost:8080).

## Como executar os testes

No Windows:

```powershell
.\mvnw.cmd test
```

No Linux ou macOS:

```bash
./mvnw test
```

## Banco de dados

A aplicação usa um banco H2 em memória. O schema e os dados iniciais são carregados pelos arquivos `schema.sql` e `data.sql`. O console H2 está disponível em [http://localhost:8080/h2-console](http://localhost:8080/h2-console), usando a URL JDBC `jdbc:h2:mem:campuscar`.

## Participantes

- [Aquila Fernando](https://github.com/aquila-silva)
- [Ygor Teodoro](https://github.com/ygorodrigs)
- [Andre Luiz](https://github.com/andreluizdevolper)
- [Oliver Oliveira](https://github.com/oliverbarlund)
- [Iara Dias](https://github.com/IaraDias89)
