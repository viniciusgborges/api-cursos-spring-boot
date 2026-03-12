# API Guide

Complete reference for all available endpoints in the Courses API.

**Base URL:** `http://localhost:8080`

---

## Swagger UI

The API provides an interactive documentation powered by Swagger UI, available at:

```
http://localhost:8080/swagger-ui.html
```

From there you can browse all endpoints, view request/response schemas, and test calls directly in the browser — no additional tooling required.

---

## Postman Collection

Import the collection into Postman to quickly test all endpoints.

1. Open Postman
2. Click **Import**
3. Select the file [Postman Collection](docs/courses_api_spring.postman_collection.json)
4. The `base_url` variable is already set to `localhost:8080`

---

## Data Model

| Field        | Type      | Description                                      |
|--------------|-----------|--------------------------------------------------|
| `id`         | UUID      | Unique identifier, auto-generated                |
| `name`       | String    | Course name                                      |
| `professor`  | String    | Professor name                                   |
| `category`   | String    | Course category                                  |
| `active`     | Boolean   | Whether the course is active (default: `false`)  |
| `created_at` | Timestamp | Automatically set on creation                    |
| `updated_at` | Timestamp | Automatically updated on every modification      |

---

## Endpoints

### POST /cursos/

Creates a new course.

**Body**

```json
{
    "name": "Spring Security",
    "professor": "Maria Souza",
    "category": "Backend"
}
```

> `name`, `professor` and `category` are required.

**Responses**

`200 OK`
```json
{
  "id": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",
  "name": "Spring Security",
  "professor": "Maria Souza",
  "category": "Backend",
  "active": false
}
```

`400 Bad Request` — required field missing
```json
[
  {
    "message": "must not be blank",
    "field": "name"
  }
]
```

---

### GET /cursos/

Lists all courses. Accepts optional filters via query params.

**Query params**

| Parameter  | Type   | Required | Description                                      |
|------------|--------|----------|--------------------------------------------------|
| `name`     | String | No       | Filter by name (partial match, case-insensitive) |
| `category` | String | No       | Filter by category (partial match, case-insensitive) |

**Examples**

```http
GET /cursos/
GET /cursos/?name=spring
GET /cursos/?category=backend
GET /cursos/?name=spring&category=backend
```

**Response** `200 OK`

```json
[
  {
    "id": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",
    "name": "Spring Boot in Practice",
    "professor": "John Smith",
    "category": "Backend",
    "active": true
  },
  {
    "id": "b2c3d4e5-f6a7-8901-bcde-f12345678901",
    "name": "Spring Security",
    "professor": "Maria Souza",
    "category": "Backend",
    "active": false
  }
]
```

---

### PUT /cursos/:id

Updates a course by `id`. Only the fields sent in the body will be updated — omitted fields remain unchanged. The `active` field is ignored on this route.

**Params**

| Parameter | Type | Description  |
|-----------|------|--------------|
| `id`      | UUID | Course ID    |

**Body** (all fields are optional)

```json
{
  "name": "Advanced Spring Boot",
  "professor": "Carlos Lima",
  "category": "Advanced Backend"
}
```

**Responses**

`200 OK`
```json
{
  "id": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",
  "name": "Advanced Spring Boot",
  "professor": "Carlos Lima",
  "category": "Advanced Backend",
  "active": true
}
```

`404 Not Found` — course not found

---

### DELETE /cursos/:id

Removes a course by `id`.

**Params**

| Parameter | Type | Description |
|-----------|------|-------------|
| `id`      | UUID | Course ID   |

**Responses**

`204 No Content` — successfully removed

`404 Not Found` — course not found

---

### PATCH /cursos/:id/active

Toggles the `active` field of a course between `true` and `false`.

**Params**

| Parameter | Type | Description |
|-----------|------|-------------|
| `id`      | UUID | Course ID   |

**Responses**

`204 No Content` — state successfully toggled

`404 Not Found` — course not found

---

## Summary

| Method   | Route                | Description                    | Success status |
|----------|----------------------|--------------------------------|----------------|
| `POST`   | `/cursos/`           | Create a course                | 200            |
| `GET`    | `/cursos/`           | List courses (with filters)    | 200            |
| `PUT`    | `/cursos/:id`        | Update course fields           | 200            |
| `DELETE` | `/cursos/:id`        | Remove a course                | 204            |
| `PATCH`  | `/cursos/:id/active` | Toggle course active state     | 204            |
