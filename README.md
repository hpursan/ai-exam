# AI Exam Application

A Spring Boot application that provides AI-powered exam assistance through RESTful APIs.

## Features

- **Exam Paper Management**: Retrieve exam papers with questions
- **AI Answer Generation**: Generate answers for exam questions using AI service
- **API Key Authentication**: Secure endpoints with API key validation
- **JSON Data Persistence**: Store and retrieve exam data from JSON files
- **Docker Support**: Containerized deployment with Docker Compose

## Technology Stack

- **Java 17+**
- **Spring Boot 3.3.4**
- **Spring Security**
- **Spring Web**
- **Maven**
- **Docker**

## Quick Start

### Prerequisites

- Java 17 or higher
- Maven 3.6+
- Docker (optional, for containerized deployment)

### Running the Application

#### Option 1: Using Maven
```bash
mvn clean compile
mvn spring-boot:run
```

#### Option 2: Using JAR
```bash
mvn clean package
java -jar target/ai-exam-0.0.1-SNAPSHOT.jar
```

#### Option 3: Using Docker
```bash
docker compose up --build
```

The application will start on `http://localhost:9090`

## API Endpoints

### Get All Papers
```http
GET /api/papers
```

### Get Paper by ID
```http
GET /api/papers/{id}
```

### Generate Answers for a Paper
```http
POST /api/papers/{id}/answers
X-API-KEY: dev-secret-key
```

Example response:
```json
{
  "q1": "Stub answer for: Solve for x: 2x + 5 = 15",
  "q2": "Stub answer for: Find the derivative of sin(x) + x^2"
}
```

## Configuration

The application uses the following default configuration:

- **Server Port**: 9090
- **API Key**: `dev-secret-key` (for development only)
- **Data Source**: JSON files in `src/main/resources/data/`

You can modify these settings in `src/main/resources/application.properties`.

## Development

### Project Structure
```
src/
├── main/
│   ├── java/com/hp/ai_exam/
│   │   ├── controller/     # REST controllers
│   │   ├── model/          # Data models
│   │   ├── repository/     # Data access layer
│   │   ├── service/        # Business logic
│   │   └── config/         # Configuration classes
│   └── resources/
│       ├── data/           # JSON data files
│       └── application.properties
└── test/                   # Unit tests
```

### Running Tests
```bash
mvn test
```

### Building for Production
```bash
mvn clean package -DskipTests
```

## Security Note

⚠️ This application uses a hardcoded API key for development purposes. In production, ensure to:
- Use environment variables for sensitive configuration
- Implement proper authentication and authorization
- Use HTTPS for secure communication
- Update security configurations

## Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add some amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## License

This project is licensed under the MIT License - see the LICENSE file for details.