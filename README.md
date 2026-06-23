# 🎬 CineSync API

> API REST desenvolvida como desafio prático da **Santander Open Academy**, com foco na aplicação de **Design Patterns** em Java. A aplicação integra com a API do **TMDB (The Movie Database)** para importar filmes populares automaticamente e oferece endpoints para gerenciamento local via banco de dados em memória (H2).

---

## 📋 Sobre o Projeto

Este projeto foi criado durante o bootcamp da **Santander Open Academy** com o objetivo de colocar em prática os principais **Design Patterns** do GoF em um contexto real de desenvolvimento com Spring Boot.

A API consome dados da [TMDB API](https://www.themoviedb.org/documentation/api), armazena os filmes localmente e disponibiliza operações completas de CRUD.

---

## ✨ Funcionalidades

- 🔄 Importação automática de filmes populares via TMDB API
- 🎬 Listagem de todos os filmes armazenados
- 🔍 Busca de filme por ID
- ➕ Cadastro manual de filmes
- ✏️ Atualização de filmes existentes
- 🗑️ Remoção de filmes
- 📚 Gerenciamento de gêneros vinculados aos filmes
- 📖 Documentação interativa via Swagger UI

---

## 🏗️ Design Patterns Aplicados

| Pattern       | Onde foi aplicado                                                                 |
|---------------|-----------------------------------------------------------------------------------|
| **Singleton** | Beans gerenciados pelo Spring (`@Service`, `@Repository`) — uma única instância por contexto |
| **Strategy**  | Interface `FilmeService` com implementação `FilmeServiceImpl` — comportamento intercambiável |
| **Facade**    | `FilmeService` orquestra repositórios, `TMDBService` e regras de negócio em um ponto único |

---

## 🛠️ Tecnologias

- **Java 21**
- **Spring Boot 3.5**
- **Spring Data JPA**
- **Spring Cloud OpenFeign** — cliente HTTP declarativo para consumo da TMDB API
- **H2 Database** — banco em memória (sem necessidade de instalação)
- **SpringDoc OpenAPI 2.8** — documentação Swagger automática
- **Gradle** — build e gerenciamento de dependências
- **SLF4J + Logback** — logging estruturado

---

## 🔌 Endpoints da API

| Método   | Endpoint              | Descrição                              |
|----------|-----------------------|----------------------------------------|
| `GET`    | `/filmes`             | Lista todos os filmes                  |
| `GET`    | `/filmes/{id}`        | Busca filme por ID                     |
| `POST`   | `/filmes`             | Cadastra um novo filme                 |
| `PUT`    | `/filmes/{id}`        | Atualiza um filme existente            |
| `DELETE` | `/filmes/{id}`        | Remove um filme                        |
| `POST`   | `/filmes/carregar`    | Importa filmes populares do TMDB       |

---

## ⚙️ Como Executar

### Pré-requisitos

- Java 21+
- Chave de API do TMDB → [Obter aqui](https://www.themoviedb.org/settings/api)

### Passos

```bash
# Clone o repositório
git clone https://github.com/dhbart/desafio-design-patterns.git
cd desafio-design-patterns
```

Configure sua chave no `src/main/resources/application.properties`:

```properties
tmdb.api.key=SUA_CHAVE_AQUI
```

```bash
# Execute a aplicação
./gradlew bootRun
```

### Acessos

| Recurso        | URL                                     |
|----------------|-----------------------------------------|
| API            | http://localhost:8080                   |
| Swagger UI     | http://localhost:8080/swagger-ui.html   |
| Console H2     | http://localhost:8080/h2-console        |

---

## 📁 Estrutura do Projeto

```
src/main/java/com/estudojava/designpatterns/
├── controller/          # Endpoints REST
├── model/               # Entidades JPA (Filme, Genre) e Repositories
├── service/
│   ├── FilmeService.java        # Interface (Strategy)
│   ├── TMDBService.java         # Interface Feign para TMDB
│   ├── dto/                     # DTOs da resposta TMDB
│   └── impl/
│       └── FilmeServiceImpl.java  # Implementação (Singleton via Spring + Facade)
```

---

## 🤖 Ferramentas de IA utilizadas

Durante o desenvolvimento, ferramentas de IA foram utilizadas como apoio para tirar dúvidas, revisar código e acelerar o aprendizado:

- [Claude](https://claude.ai) (Anthropic)
- [ChatGPT](https://chatgpt.com) (OpenAI)
- [Codez](https://codez.ai)

O uso dessas ferramentas foi intencional e transparente — parte do processo de aprendizado no contexto do bootcamp.

---

## 📚 Aprendizados

- Aplicação prática de Design Patterns em cenário real
- Consumo de API externa com Spring Cloud OpenFeign
- Uso de `SLF4J` para logging estruturado e rastreável
- Modelagem de relacionamentos JPA (`Filme` ↔ `Genre`)
- Documentação automática de API com SpringDoc/OpenAPI

---

## 📄 Licença

Este projeto é de uso educacional, desenvolvido como parte do desafio da Santander Open Academy.

---

> Desenvolvido por [dhbart](https://github.com/dhbart) 🚀
