# Screenshot Library API Specification

## Base URL
```
http://localhost:8080
```

## Authentication
Currently, no authentication is required. In production, implement OAuth2 or JWT-based authentication.

## Common Headers
```
Content-Type: application/json
Accept: application/json
```

## Error Responses

All endpoints may return the following error responses:

### 400 Bad Request
```json
{
  "success": false,
  "message": "Invalid request parameters",
  "timestamp": "2025-12-07T10:30:00"
}
```

### 404 Not Found
```json
{
  "success": false,
  "message": "Resource not found",
  "timestamp": "2025-12-07T10:30:00"
}
```

### 500 Internal Server Error
```json
{
  "success": false,
  "message": "Internal server error",
  "timestamp": "2025-12-07T10:30:00"
}
```

---

## Endpoints

### 1. Upload Screenshot

Upload a screenshot file from a mobile device.

**Endpoint:** `POST /api/screenshots/upload`

**Content-Type:** `multipart/form-data`

**Request Parameters:**

| Parameter | Type | Required | Description |
|-----------|------|----------|-------------|
| file | File | Yes | Screenshot image file (PNG, JPG, JPEG) |
| deviceType | String | Yes | Device type: "ANDROID" or "IOS" |
| deviceModel | String | Yes | Device model (e.g., "Pixel 7", "iPhone 14") |
| description | String | No | Optional description of the screenshot |

**Example Request (cURL):**
```bash
curl -X POST http://localhost:8080/api/screenshots/upload \
  -F "file=@screenshot.png" \
  -F "deviceType=ANDROID" \
  -F "deviceModel=Pixel 7" \
  -F "description=Home screen"
```

**Success Response (200 OK):**
```json
{
  "success": true,
  "message": "Screenshot uploaded successfully",
  "screenshotId": "123e4567-e89b-12d3-a456-426614174000",
  "filename": "a1b2c3d4-e5f6-7890-abcd-ef1234567890.png"
}
```

---

### 2. Get All Screenshots

Retrieve all screenshots from the database.

**Endpoint:** `GET /api/screenshots`

**Example Request:**
```bash
curl -X GET http://localhost:8080/api/screenshots
```

**Success Response (200 OK):**
```json
[
  {
    "id": "123e4567-e89b-12d3-a456-426614174000",
    "filename": "a1b2c3d4-e5f6-7890-abcd-ef1234567890.png",
    "filePath": "./screenshots/a1b2c3d4-e5f6-7890-abcd-ef1234567890.png",
    "fileSize": 245678,
    "deviceType": "ANDROID",
    "deviceModel": "Pixel 7",
    "timestamp": "2025-12-07T10:30:00",
    "description": "Home screen",
    "createdAt": "2025-12-07T10:30:00"
  },
  {
    "id": "987f6543-e21c-12d3-a456-426614174001",
    "filename": "b2c3d4e5-f6g7-8901-bcde-ef2345678901.png",
    "filePath": "./screenshots/b2c3d4e5-f6g7-8901-bcde-ef2345678901.png",
    "fileSize": 189456,
    "deviceType": "IOS",
    "deviceModel": "iPhone 14",
    "timestamp": "2025-12-07T11:15:00",
    "description": "Settings page",
    "createdAt": "2025-12-07T11:15:00"
  }
]
```

---

### 3. Get Screenshot by ID

Retrieve a specific screenshot's metadata by its ID.

**Endpoint:** `GET /api/screenshots/{id}`

**Path Parameters:**
- `id` (String): Screenshot UUID

**Example Request:**
```bash
curl -X GET http://localhost:8080/api/screenshots/123e4567-e89b-12d3-a456-426614174000
```

**Success Response (200 OK):**
```json
{
  "id": "123e4567-e89b-12d3-a456-426614174000",
  "filename": "a1b2c3d4-e5f6-7890-abcd-ef1234567890.png",
  "filePath": "./screenshots/a1b2c3d4-e5f6-7890-abcd-ef1234567890.png",
  "fileSize": 245678,
  "deviceType": "ANDROID",
  "deviceModel": "Pixel 7",
  "timestamp": "2025-12-07T10:30:00",
  "description": "Home screen",
  "createdAt": "2025-12-07T10:30:00"
}
```

---

### 4. Download Screenshot File

Download the actual screenshot image file.

**Endpoint:** `GET /api/screenshots/{id}/file`

**Path Parameters:**
- `id` (String): Screenshot UUID

**Example Request:**
```bash
curl -X GET http://localhost:8080/api/screenshots/123e4567-e89b-12d3-a456-426614174000/file \
  --output screenshot.png
```

**Success Response (200 OK):**
- Content-Type: `image/png`
- Content-Disposition: `attachment; filename="screenshot.png"`
- Body: Binary image data

---

### 5. Get Screenshots by Device Type

Filter screenshots by device type (ANDROID or IOS).

**Endpoint:** `GET /api/screenshots/device/{deviceType}`

**Path Parameters:**
- `deviceType` (String): "ANDROID" or "IOS"

**Example Request:**
```bash
curl -X GET http://localhost:8080/api/screenshots/device/ANDROID
```

**Success Response (200 OK):**
```json
[
  {
    "id": "123e4567-e89b-12d3-a456-426614174000",
    "filename": "a1b2c3d4-e5f6-7890-abcd-ef1234567890.png",
    "filePath": "./screenshots/a1b2c3d4-e5f6-7890-abcd-ef1234567890.png",
    "fileSize": 245678,
    "deviceType": "ANDROID",
    "deviceModel": "Pixel 7",
    "timestamp": "2025-12-07T10:30:00",
    "description": "Home screen",
    "createdAt": "2025-12-07T10:30:00"
  }
]
```

---

### 6. Get Recent Screenshots

Retrieve the 10 most recent screenshots.

**Endpoint:** `GET /api/screenshots/recent`

**Example Request:**
```bash
curl -X GET http://localhost:8080/api/screenshots/recent
```

**Success Response (200 OK):**
```json
[
  {
    "id": "987f6543-e21c-12d3-a456-426614174001",
    "filename": "b2c3d4e5-f6g7-8901-bcde-ef2345678901.png",
    "filePath": "./screenshots/b2c3d4e5-f6g7-8901-bcde-ef2345678901.png",
    "fileSize": 189456,
    "deviceType": "IOS",
    "deviceModel": "iPhone 14",
    "timestamp": "2025-12-07T11:15:00",
    "description": "Settings page",
    "createdAt": "2025-12-07T11:15:00"
  }
]
```

---

### 7. Delete Screenshot

Delete a screenshot and its associated file.

**Endpoint:** `DELETE /api/screenshots/{id}`

**Path Parameters:**
- `id` (String): Screenshot UUID

**Example Request:**
```bash
curl -X DELETE http://localhost:8080/api/screenshots/123e4567-e89b-12d3-a456-426614174000
```

**Success Response (200 OK):**
```json
{
  "success": true,
  "message": "Screenshot deleted successfully"
}
```

---

## Data Models

### Screenshot Entity

```json
{
  "id": "string (UUID)",
  "filename": "string",
  "filePath": "string",
  "fileSize": "number (bytes)",
  "deviceType": "string (ANDROID|IOS)",
  "deviceModel": "string",
  "timestamp": "string (ISO 8601 datetime)",
  "description": "string (nullable)",
  "createdAt": "string (ISO 8601 datetime)"
}
```

---

## Rate Limiting

Currently not implemented. Consider adding rate limiting in production:
- 100 requests per minute per IP
- 1000 requests per hour per IP

## File Upload Limits

- Maximum file size: 10MB
- Allowed file types: PNG, JPG, JPEG
- Maximum request size: 10MB

## CORS Policy

All origins are currently allowed. In production, restrict to specific domains:
```
Access-Control-Allow-Origin: https://yourdomain.com
Access-Control-Allow-Methods: GET, POST, PUT, DELETE, OPTIONS
Access-Control-Allow-Headers: Content-Type, Authorization
```
