# AI Code Review Process

An AI-powered Spring Boot service that reviews source code with Google Gemini, stores each review in MySQL, and exposes a simple REST API for submitting code snippets and receiving feedback.

## Features

- Submit a code snippet and programming language for AI review
- Generate concise review feedback using Google Gemini
- Persist review history in MySQL
- Return review data through a REST endpoint

## Tech Stack

- **Java 21**
- **Spring Boot 4.0.6**
- **Spring Web MVC**
- **Spring AI** with Google GenAI (`gemini-2.5-flash`)
- **Spring Data JPA**
- **MySQL**
- **MapStruct**
- **Lombok**

## Project Structure

- `api/Controller` - REST endpoints
- `ai/Service` - AI review orchestration
- `domain/DTO` - request/response models
- `domain/ServiceContract` - service interface
- `infra/mapper` - entity/DTO mapping
- `persistence/Entity` - JPA entities
- `persistence/Repository` - database access

## Requirements

- Java 21
- Gradle wrapper included in the project
- MySQL running locally
- A Google Gemini API key

## Configuration

The application reads these properties from the environment or your run configuration:

- `api-key` - Google Gemini API key
- `DB_PASSWORD` - MySQL password for the `root` user

The default database settings are:

- **Database URL:** `jdbc:mysql://localhost:3306/ai_reviewer_db`
- **Username:** `root`
- **Password:** `${DB_PASSWORD}`

You can also adjust `src/main/resources/application.properties` if your local setup differs.

## Run the Application

1. Make sure MySQL is running and the `ai_reviewer_db` database exists.
2. Set the required configuration values.
3. Start the app with Gradle:

```powershell
./gradlew bootRun
```

On Windows PowerShell, if you prefer setting variables in the current session, do it before running the app:

```powershell
$env:DB_PASSWORD = "your-mysql-password"
# Provide api-key through your IDE run configuration or environment setup if needed
./gradlew bootRun
```

## API

### Process a Code Review

`POST /api/v1/reviews/process`

#### Request Body

```json
{
  "code": "public class Example { }",
  "language": "Java"
}
```

#### Response Body

```json
{
  "id": 1,
  "codeSnippet": "public class Example { }",
  "aiFeedback": "...",
  "language": "Java",
  "createdAt": "2026-05-08T12:34:56"
}
```

## Persistence

Each review is stored in the `code_reviews` table with:

- `id`
- `code_snippet`
- `ai_feedback`
- `language`
- `created_at`

JPA schema updates are enabled with `spring.jpa.hibernate.ddl-auto=update`.

## Notes

- The AI prompt currently asks Gemini to act as a senior Java architect and provide concise feedback on bugs, LLD issues, and best practices.
- The review endpoint is transactional: the AI response is saved before the DTO is returned.

## License

No license file is currently provided.

