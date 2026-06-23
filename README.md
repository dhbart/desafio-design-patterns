> 🇧🇷 [Leia em Português](README_pt-BR.md)

# 🎬 CineSync API

> A REST API built as a practical challenge for the **Santander Open Academy**, focused on applying **Design Patterns** in Java. The application integrates with the **TMDB (The Movie Database) API** to automatically import popular movies and provides full CRUD management via an in-memory H2 database.

---

## 📋 About

This project was created during the **Santander Open Academy** bootcamp with the goal of applying classic **GoF Design Patterns** in a real-world Spring Boot application.

The API consumes data from the [TMDB API](https://www.themoviedb.org/documentation/api), stores movies locally, and exposes a full set of REST endpoints for management.

---

## ✨ Features

- 🔄 Automatic import of popular movies from TMDB API
- 🎬 List all stored movies
- 🔍 Find a movie by ID
- ➕ Manually register a new movie
- ✏️ Update an existing movie
- 🗑️ Delete a movie
- 📚 Genre management linked to movies
- 📖 Interactive API documentation via Swagger UI

---

## 🏗️ Design Patterns Applied

| Pattern       | How it was applied                                                                          |
|---------------|---------------------------------------------------------------------------------------------|
| **Singleton** | Spring-managed beans (`@Service`, `@Repository`) — single instance per application context |
| **Strategy**  | `FilmeService` interface with `FilmeServiceImpl` — interchangeable behavior                 |
| **Facade**    | `FilmeService` orchestrates repositories, `TMDBService`, and business rules in a single entry point |

---

## 🛠️ Tech Stack

- **Java 21**
- **Spring Boot 3.5**
- **Spring Data JPA**
- **Spring Cloud OpenFeign** — declarative HTTP client for TMDB API consumption
- **H2 Database** — in-memory database, no installation required
- **SpringDoc OpenAPI 2.8** — automatic Swagger documentation
- **Gradle** — build and dependency management
- **SLF4J + Logback** — structured logging

---

## 🔌 API Endpoints

| Method   | Endpoint           | Description                        |
|----------|--------------------|------------------------------------|
| `GET`    | `/filmes`          | List all movies                    |
| `GET`    | `/filmes/{id}`     | Find a movie by ID                 |
| `POST`   | `/filmes`          | Register a new movie               |
| `PUT`    | `/filmes/{id}`     | Update an existing movie           |
| `DELETE` | `/filmes/{id}`     | Delete a movie                     |
| `POST`   | `/filmes/carregar` | Import popular movies from TMDB    |

---

## ⚙️ Getting Started

### Prerequisites

- Java 21+
- TMDB API key → [Get one here](https://www.themoviedb.org/settings/api)

### Steps

```bash
# Clone the repository
git clone https://github.com/dhbart/desafio-design-patterns.git
cd desafio-design-patterns
```

Add your API key to `src/main/resources/application.properties`:

```properties
tmdb.api.key=YOUR_API_KEY_HERE
```

```bash
# Run the application
./gradlew bootRun
```

### Access

| Resource       | URL                                     |
|----------------|-----------------------------------------|
| API            | http://localhost:8080                   |
| Swagger UI     | http://localhost:8080/swagger-ui.html   |
| H2 Console     | http://localhost:8080/h2-console        |

---

## 📁 Project Structure

```
src/main/java/com/estudojava/designpatterns/
├── controller/          # REST endpoints
├── model/               # JPA entities (Filme, Genre) and Repositories
├── service/
│   ├── FilmeService.java         # Interface (Strategy)
│   ├── TMDBService.java          # Feign interface for TMDB
│   ├── dto/                      # TMDB response DTOs
│   └── impl/
│       └── FilmeServiceImpl.java # Implementation (Singleton via Spring + Facade)
```

---

## 🤖 AI Tools Used

AI tools were used as learning support throughout development — for clarifying doubts, reviewing code, and exploring concepts:

- [Claude](https://claude.ai) (Anthropic)
- [ChatGPT](https://chatgpt.com) (OpenAI)
- [Codez](https://codez.ai)

Their use was intentional and transparent — part of the learning process within the bootcamp context.

---

## 📚 Key Learnings

- Practical application of Design Patterns in a real scenario
- Consuming external APIs with Spring Cloud OpenFeign
- Structured and traceable logging with SLF4J
- JPA relationship modeling (`Filme` ↔ `Genre`)
- Automatic API documentation with SpringDoc/OpenAPI

---

## 📄 License

This project is for educational purposes, developed as part of the Santander Open Academy challenge.

---

> Developed by [dhbart](https://github.com/dhbart) 🚀
