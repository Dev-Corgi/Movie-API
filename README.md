# Movie Info API

A RESTful API service built with Java Spring Boot that provides comprehensive movie information management.

## 🔗 Repository
**GitHub**: https://github.com/Dev-Corgi/Movie-API

## Features

- **CRUD Operations**: Create, read, update, and delete movie records
- **Advanced Search**: Search movies by title, genre, director, year, and rating
- **Pagination**: Efficient handling of large datasets
- **Data Validation**: Comprehensive input validation and error handling
- **API Documentation**: Interactive Swagger/OpenAPI documentation
- **Sample Data**: Pre-loaded with popular movies for testing

## Technology Stack

- **Java 17**: Latest LTS version
- **Spring Boot 3.2.0**: Main application framework
- **Spring Data JPA**: Database abstraction and ORM
- **H2 Database**: In-memory database for development
- **Maven**: Dependency management and build tool
- **Swagger/OpenAPI 3**: API documentation
- **Lombok**: Reduce boilerplate code

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.8+

### Running the Application

1. Clone the repository
2. Navigate to the project directory
3. Run the application:

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### API Documentation

Once the application is running, you can access:

- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **API Docs**: http://localhost:8080/api-docs
- **H2 Console**: http://localhost:8080/h2-console (username: `sa`, password: `password`)

## API Endpoints

### Base URL: `/api/v1/movies`

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/` | Get all movies (paginated) |
| GET | `/{id}` | Get movie by ID |
| POST | `/` | Create new movie |
| PUT | `/{id}` | Update existing movie |
| DELETE | `/{id}` | Delete movie |
| GET | `/search` | Search movies with filters |
| GET | `/genre/{genre}` | Get movies by genre |
| GET | `/director/{director}` | Get movies by director |
| GET | `/year/{year}` | Get movies by release year |
| GET | `/rating/{minRating}` | Get movies by minimum rating |

### Sample Requests

#### Create a Movie
```bash
curl -X POST http://localhost:8080/api/v1/movies \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Interstellar",
    "genres": ["Sci-Fi", "Drama"],
    "releaseYear": 2014,
    "director": "Christopher Nolan",
    "cast": ["Matthew McConaughey", "Anne Hathaway"],
    "rating": 8.6,
    "duration": 169,
    "synopsis": "A team of explorers travel through a wormhole in space in an attempt to ensure humanity survival."
  }'
```

#### Search Movies
```bash
curl "http://localhost:8080/api/v1/movies/search?director=Christopher%20Nolan&minRating=8.0"
```

#### Get All Movies (Paginated)
```bash
curl "http://localhost:8080/api/v1/movies?page=0&size=5&sortBy=rating&sortDirection=desc"
```

## Response Format

All API responses follow a consistent format:

```json
{
  "status": "success",
  "data": { ... },
  "message": "Operation completed successfully",
  "metadata": { ... }
}
```

## Sample Data

The application comes pre-loaded with sample movies:
- The Matrix (1999)
- Inception (2010)
- The Godfather (1972)
- Pulp Fiction (1994)
- The Dark Knight (2008)

## Development

### Project Structure

```
src/main/java/com/movieapi/
├── MovieApiApplication.java
├── controller/
│   ├── MovieController.java
│   └── GlobalExceptionHandler.java
├── service/
│   ├── MovieService.java
│   └── impl/MovieServiceImpl.java
├── repository/
│   └── MovieRepository.java
├── entity/
│   └── Movie.java
├── dto/
│   ├── MovieRequestDto.java
│   ├── MovieResponseDto.java
│   ├── MovieSearchDto.java
│   └── ApiResponse.java
├── exception/
│   ├── MovieNotFoundException.java
│   └── MovieDuplicateException.java
├── config/
│   └── SwaggerConfig.java
└── util/
    └── MovieMapper.java
```

### Running Tests

```bash
mvn test
```

### Building for Production

```bash
mvn clean package
java -jar target/movie-info-api-0.0.1-SNAPSHOT.jar
```

## Configuration

### Database Configuration

The application uses H2 in-memory database by default. To use a different database, update `application.properties`:

```properties
# PostgreSQL example
spring.datasource.url=jdbc:postgresql://localhost:5432/moviedb
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
```

### Logging

Adjust logging levels in `application.properties`:

```properties
logging.level.com.movieapi=INFO
logging.level.org.springframework.web=WARN
```

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests for new functionality
5. Submit a pull request

## License

This project is licensed under the MIT License.
