# API Documentation

This document describes the REST API endpoints for the mobile backend.

## Base URL

- Development: `http://localhost:8080/api`
- Production: `[Your production URL]/api`

## Authentication

Most endpoints require authentication using JWT tokens. Include the token in the Authorization header:

```
Authorization: Bearer <your-jwt-token>
```

## Endpoints

### Health Check

#### GET /health

Check if the backend service is running.

**Request:**
```http
GET /api/health
```

**Response:**
```json
{
  "status": "UP",
  "message": "Backend service is running"
}
```

**Status Codes:**
- `200 OK` - Service is running

---

## Error Responses

All error responses follow this format:

```json
{
  "timestamp": "2024-01-01T12:00:00.000+00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Error message here",
  "path": "/api/endpoint"
}
```

### Common Status Codes

- `200 OK` - Request successful
- `201 Created` - Resource created successfully
- `400 Bad Request` - Invalid request data
- `401 Unauthorized` - Authentication required
- `403 Forbidden` - Insufficient permissions
- `404 Not Found` - Resource not found
- `500 Internal Server Error` - Server error

---

## Example Usage

### cURL

```bash
# Health check
curl -X GET http://localhost:8080/api/health
```

### Android (Kotlin)

```kotlin
interface ApiService {
    @GET("health")
    suspend fun getHealth(): Response<HealthResponse>
}
```

### iOS (Swift)

```swift
func getHealth() async throws -> HealthResponse {
    let url = URL(string: "\(baseURL)/health")!
    let (data, _) = try await URLSession.shared.data(from: url)
    return try JSONDecoder().decode(HealthResponse.self, from: data)
}
```

---

## Future Endpoints

The following endpoints will be implemented as the project develops:

- `POST /auth/login` - User login
- `POST /auth/register` - User registration
- `GET /users/me` - Get current user profile
- `PUT /users/me` - Update user profile
- `GET /items` - List items
- `POST /items` - Create item
- `GET /items/{id}` - Get item by ID
- `PUT /items/{id}` - Update item
- `DELETE /items/{id}` - Delete item

---

## Rate Limiting

[To be implemented]

## Versioning

[To be implemented]
