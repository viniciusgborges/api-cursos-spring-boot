# Courses API

API for managing courses, allowing you to create, list, update and remove courses simply and quickly.

---

## Requirements

Before getting started, make sure you have installed:

- [Java 21+](https://www.oracle.com/java/technologies/downloads/)
- [Maven](https://maven.apache.org/)
- [Docker](https://www.docker.com/)

---

## How to run

### 1. Clone the repository

```bash
git clone https://github.com/your-username/api-cursos.git
cd api-cursos
```

### 2. Configure the application

Copy the example properties file and fill in your database credentials:

```bash
cp src/main/resources/application.properties.example src/main/resources/application.properties
```

> **Note:** `application.properties` is not versioned. Never commit this file as it contains sensitive credentials.

### 3. Start the database

```bash
docker compose up -d
```

### 4. Start the application

```bash
./mvnw spring-boot:run
```

The API will be available at `http://localhost:8080`.

---

## Interactive Documentation (Swagger UI)

Once the application is running, access the interactive API documentation at:

```
http://localhost:8080/swagger-ui.html
```

The Swagger UI allows you to explore and test all endpoints directly from the browser.

---

## What you can do

- **Create** courses by providing name, category and professor
- **List** all courses, with the ability to filter by name and category
- **Update** course information
- **Remove** a course
- **Activate or deactivate** a course

For details on how to use each feature, see the [API Guide](./API_GUIDE.md).
