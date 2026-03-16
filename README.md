# Customer Desk API Documentation

## Overview

This API provides user management, authentication, OTP verification, and registration functionality for the Customer Desk system.

## Security

The API uses JWT (JSON Web Tokens) for authentication with the following configuration:
- **Token Expiration**: 30 days
- **Refresh Tokens**: Available for token renewal
- **Password Encryption**: BCrypt hashing

## API Endpoints

### 🔓 Public Endpoints (No JWT Required)

#### 1. Check Email Existence
**Endpoint**: `GET /api/email/check`

**Description**: Check if an email exists in the system

**Parameters**:
- `email` (query): Email address to check

**Example**:
```bash
curl -X GET "http://localhost:8080/api/email/check?email=test@example.com"
```

**Response**:
```json
{
  "message": "do not exist"
}
```
**If email exists**:
```json
{
  "email": "test@example.com",
  "registered": true
}
```

---

#### 2. Send OTP
**Endpoint**: `POST /api/otp/send`

**Description**: Send a one-time password to the specified email

**Request Body**:
```json
{
  "email": "test@example.com"
}
```

**Example**:
```bash
curl -X POST http://localhost:8080/api/otp/send \
  -H "Content-Type: application/json" \
  -d '{
    "email": "test@example.com"
  }'
```

**Response**:
```json
{
  "message": "OTP sent successfully to test@example.com",
  "success": true
}
```

---

#### 3. Verify OTP
**Endpoint**: `POST /api/otp/verify`

**Description**: Verify the OTP code received via email

**Request Body**:
```json
{
  "email": "test@example.com",
  "otpCode": "123456"
}
```

**Example**:
```bash
curl -X POST http://localhost:8080/api/otp/verify \
  -H "Content-Type: application/json" \
  -d '{
    "email": "test@example.com",
    "otpCode": "123456"
  }'
```

**Response**:
```json
{
  "message": "OTP verified successfully",
  "success": true
}
```

---

#### 4. Complete Registration
**Endpoint**: `POST /api/registration/complete`

**Description**: Complete user registration with personal details and password

**Request Body**:
```json
{
  "email": "test@example.com",
  "firstName": "John",
  "lastName": "Doe",
  "password": "password123"
}
```

**Example**:
```bash
curl -X POST http://localhost:8080/api/registration/complete \
  -H "Content-Type: application/json" \
  -d '{
    "email": "test@example.com",
    "firstName": "John",
    "lastName": "Doe",
    "password": "password123"
  }'
```

**Response**:
```json
{
  "message": "Registration completed successfully",
  "success": true
}
```

---

#### 5. Login
**Endpoint**: `POST /api/auth/login`

**Description**: Authenticate user and receive JWT tokens

**Request Body**:
```json
{
  "email": "test@example.com",
  "password": "password123"
}
```

**Example**:
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "test@example.com",
    "password": "password123"
  }'
```

**Response**:
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJ0ZXN0QGV4YW1wbGUuY29tIiwidHlwZSI6ImFjY2VzcyIsImxhc3RBY3Rpdml0eSI6MTY0NjY2NjY2NjY2Nn0.signature",
  "refreshToken": "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJ0ZXN0QGV4YW1wbGUuY29tIiwidHlwZSI6InJlZnJlc2gifQ.signature",
  "email": "test@example.com"
}
```

---

#### 6. Refresh Token
**Endpoint**: `POST /api/auth/refresh`

**Description**: Refresh access token using refresh token

**Request Body**:
```json
{
  "refreshToken": "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJ0ZXN0QGV4YW1wbGUuY29tIiwidHlwZSI6InJlZnJlc2gifQ.signature"
}
```

**Example**:
```bash
curl -X POST http://localhost:8080/api/auth/refresh \
  -H "Content-Type: application/json" \
  -d '{
    "refreshToken": "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJ0ZXN0QGV4YW1wbGUuY29tIiwidHlwZSI6InJlZnJlc2gifQ.signature"
  }'
```

**Response**:
```json
{
  "accessToken": "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJ0ZXN0QGV4YW1wbGUuY29tIiwidHlwZSI6ImFjY2VzcyIsImxhc3RBY3Rpdml0eSI6MTY0NjY2NjY2NjY2Nn0.newsignature",
  "refreshToken": "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJ0ZXN0QGV4YW1wbGUuY29tIiwidHlwZSI6InJlZnJlc2gifQ.newsignature",
  "message": "Token refreshed successfully",
  "success": true
}
```

---

### 🔒 Protected Endpoints (JWT Required)

#### 1. Add Dashboard User
**Endpoint**: `POST /api/userPrivelege/addDashboardUser`

**Description**: Create a new dashboard user

**Headers**: 
- `Authorization: Bearer YOUR_ACCESS_TOKEN`

**Request Body**:
```json
{
  "email": "newuser@example.com",
  "customerDashboardAccess": "Y",
  "accessType": "admin"
}
```

**Example**:
```bash
curl -X POST http://localhost:8080/api/userPrivelege/addDashboardUser \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJ0ZXN0QGV4YW1wbGUuY29tIiwidHlwZSI6ImFjY2VzcyIsImxhc3RBY3Rpdml0eSI6MTY0NjY2NjY2NjY2Nn0.signature" \
  -d '{
    "email": "newuser@example.com",
    "customerDashboardAccess": "Y",
    "accessType": "admin"
  }'
```

**Response**:
```json
{
  "userId": "01H8X9Y2Z3A4B5C6D7E8F9G0H",
  "email": "newuser@example.com",
  "customerDashboardAccess": "Y",
  "accessType": "admin",
  "firstName": "John",
  "lastName": "Doe",
  "registered": false
}
```

---

#### 2. Get All Dashboard Users
**Endpoint**: `GET /api/userPrivelege/users`

**Description**: Retrieve all dashboard users with pagination

**Headers**: 
- `Authorization: Bearer YOUR_ACCESS_TOKEN`

**Parameters**:
- `page` (query, optional): Page number (default: 0)
- `size` (query, optional): Page size (default: 5)

**Example**:
```bash
curl -X GET http://localhost:8080/api/userPrivelege/getAllUsers \
  -H "Authorization: Bearer eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJ0ZXN0QGV4YW1wbGUuY29tIiwidHlwZSI6ImFjY2VzcyIsImxhc3RBY3Rpdml0eSI6MTY0NjY2NjY2NjY2Nn0.signature"
```

**With Pagination**:
```bash
curl -X GET "http://localhost:8080/api/userPrivelege/getAllUsers?page=0&size=10" \
  -H "Authorization: Bearer eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJ0ZXN0QGV4YW1wbGUuY29tIiwidHlwZSI6ImFjY2VzcyIsImxhc3RBY3Rpdml0eSI6MTY0NjY2NjY2NjY2Nn0.signature"
```

**Response**:
```json
[
  {
    "userId": "01H8X9Y2Z3A4B5C6D7E8F9G0H",
    "email": "user1@example.com",
    "customerDashboardAccess": "Y",
    "accessType": "admin",
    "firstName": "John",
    "lastName": "Doe",
    "registered": true
  },
  {
    "userId": "01H8X9Y2Z3A4B5C6D7E8F9G1H",
    "email": "user2@example.com", 
    "customerDashboardAccess": "N",
    "accessType": "viewer",
    "firstName": "Jane",
    "lastName": "Smith",
    "registered": false
  }
]
```

---

#### 3. Get User by Email
**Endpoint**: `GET /api/userPrivelege/user/userid`

**Description**: Retrieve a specific user by email

**Headers**: 
- `Authorization: Bearer YOUR_ACCESS_TOKEN`

**Parameters**:
- `email` (query): Email address of the user

**Example**:
```bash
curl -X GET "http://localhost:8080/api/userPrivelege/user/userid?email=test%40example.com" \
  -H "Authorization: Bearer eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJ0ZXN0QGV4YW1wbGUuY29tIiwidHlwZSI6ImFjY2VzcyIsImxhc3RBY3Rpdml0eSI6MTY0NjY2NjY2NjY2Nn0.signature"
```

**Response**:
```json
{
  "userId": "01H8X9Y2Z3A4B5C6D7E8F9G0H",
  "email": "test@example.com",
  "customerDashboardAccess": "Y",
  "accessType": "admin",
  "firstName": "John",
  "lastName": "Doe",
  "registered": true
}
```

---

#### 4. Update User
**Endpoint**: `PUT /api/userPrivelege/user`

**Description**: Update an existing user's details

**Headers**: 
- `Authorization: Bearer YOUR_ACCESS_TOKEN`
- `Content-Type: application/json`

**Parameters**:
- `email` (query): Email address of the user to update

**Request Body**:
```json
{
  "email": "updated@example.com",
  "customerDashboardAccess": "Y",
  "accessType": "admin",
  "firstName": "John",
  "lastName": "Doe",
  "password": "newPassword123"
}
```

**Note**: All fields are optional. Only provided fields will be updated. Password will be encrypted if provided.

**Example**:
```bash
curl -X PUT "http://localhost:8080/api/userPrivelege/user?email=test@example.com" \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJ0ZXN0QGV4YW1wbGUuY29tIiwidHlwZSI6ImFjY2VzcyIsImxhc3RBY3Rpdml0eSI6MTY0NjY2NjY2NjY2Nn0.signature" \
  -d '{
    "email": "updated@example.com",
    "customerDashboardAccess": "Y",
    "accessType": "admin",
    "firstName": "John",
    "lastName": "Doe",
    "password": "newPassword123"
  }'
```

**Response**:
```json
{
  "userId": "01H8X9Y2Z3A4B5C6D7E8F9G0H",
  "email": "updated@example.com",
  "customerDashboardAccess": "Y",
  "accessType": "admin",
  "firstName": "John",
  "lastName": "Doe",
  "registered": true
}
```

---

#### 5. Delete User
**Endpoint**: `DELETE /api/userPrivelege/user`

**Description**: Delete a user from the system

**Headers**: 
- `Authorization: Bearer YOUR_ACCESS_TOKEN`

**Parameters**:
- `email` (query): Email address of the user to delete

**Example**:
```bash
curl -X DELETE "http://localhost:8080/api/userPrivelege/user?email=test@example.com" \
  -H "Authorization: Bearer eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJ0ZXN0QGV4YW1wbGUuY29tIiwidHlwZSI6ImFjY2VzcyIsImxhc3RBY3Rpdml0eSI6MTY0NjY2NjY2NjY2Nn0.signature"
```

**Response**:
```json
{
  "message": "User deleted successfully"
}
```

---

## Authentication Flow

### 1. User Registration Flow
1. **Check Email**: `GET /api/email/check?email=user@example.com`
2. **Send OTP**: `POST /api/otp/send`
3. **Verify OTP**: `POST /api/otp/verify`
4. **Complete Registration**: `POST /api/registration/complete`

### 2. User Login Flow
1. **Login**: `POST /api/auth/login` → Receive access & refresh tokens
2. **Use Access Token**: Include `Authorization: Bearer ACCESS_TOKEN` in protected API calls
3. **Refresh Token**: `POST /api/auth/refresh` when access token expires
4. **Logout**: `POST /api/auth/logout` → Invalidate current token

---

### 🔒 Authentication Endpoints

#### 1. Login
**Endpoint**: `POST /api/auth/login`

**Description**: Authenticate user and receive JWT tokens

**Request Body**:
```json
{
  "email": "user@example.com",
  "password": "password123"
}
```

**Example**:
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email": "user@example.com", "password": "password123"}'
```

**Response**:
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJ1c2VyQGV4YW1wbGUuY29tIiwidHlwZSI6ImFjY2VzcyJ9.signature",
  "refreshToken": "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJ1c2VyQGV4YW1wbGUuY29tIiwidHlwZSI6InJlZnJlc2gifQ.signature",
  "email": "user@example.com"
}
```

#### 2. Refresh Token
**Endpoint**: `POST /api/auth/refresh`

**Description**: Generate new access token using refresh token

**Request Body**:
```json
{
  "refreshToken": "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJ1c2VyQGV4YW1wbGUuY29tIiwidHlwZSI6InJlZnJlc2gifQ.signature"
}
```

**Example**:
```bash
curl -X POST http://localhost:8080/api/auth/refresh \
  -H "Content-Type: application/json" \
  -d '{"refreshToken": "your_refresh_token_here"}'
```

**Response**:
```json
{
  "accessToken": "new_access_token_here",
  "refreshToken": "new_refresh_token_here",
  "message": "Token refreshed successfully",
  "success": true
}
```

#### 3. Logout
**Endpoint**: `POST /api/auth/logout`

**Description**: Logout user and invalidate current token

**Request Body**:
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJ1c2VyQGV4YW1wbGUuY29tIiwidHlwZSI6ImFjY2VzcyJ9.signature"
}
```

**Example**:
```bash
curl -X POST http://localhost:8080/api/auth/logout \
  -H "Content-Type: application/json" \
  -d '{"token": "your_access_token_here"}'
```

**Response**:
```json
{
  "message": "Logged out successfully",
  "success": true
}
```

**Note**: After logout, the client should discard the token. The token will be considered invalid for future API calls.

## Error Responses

### Common Error Format
```json
{
  "message": "Error description",
  "success": false
}
```

### Common HTTP Status Codes
- `200 OK`: Request successful
- `400 Bad Request`: Invalid request data
- `401 Unauthorized`: Invalid or missing JWT token
- `403 Forbidden`: Insufficient permissions
- `404 Not Found`: Resource not found
- `500 Internal Server Error`: Server error

## Testing Guide

### 1. Setup
- Start the application: `mvn spring-boot:run`
- Application runs on `http://localhost:8080`

### 2. Test Complete Flow
```bash
# Step 1: Check if email exists
curl -X GET "http://localhost:8080/api/email/check?email=newuser@example.com"

# Step 2: Send OTP
curl -X POST http://localhost:8080/api/otp/send \
  -H "Content-Type: application/json" \
  -d '{"email": "newuser@example.com"}'

# Step 3: Verify OTP (check email for OTP code)
curl -X POST http://localhost:8080/api/otp/verify \
  -H "Content-Type: application/json" \
  -d '{"email": "newuser@example.com", "otpCode": "123456"}'

# Step 4: Complete registration
curl -X POST http://localhost:8080/api/registration/complete \
  -H "Content-Type: application/json" \
  -d '{"email": "newuser@example.com", "firstName": "John", "lastName": "Doe", "password": "password123"}'

# Step 5: Login
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email": "newuser@example.com", "password": "password123"}'

# Step 6: Use access token for protected API
TOKEN="your_access_token_from_step_5"
curl -X GET http://localhost:8080/api/userPrivelege/users \
  -H "Authorization: Bearer $TOKEN"

# Step 7: Logout (invalidate token)
curl -X POST http://localhost:8080/api/auth/logout \
  -H "Content-Type: application/json" \
  -d '{"token": "'$TOKEN'"}'
```

## Configuration

### Application Properties
```properties
# Database
spring.datasource.url=jdbc:postgresql://localhost:5432/dz_school
spring.datasource.username=postgres
spring.datasource.password=root

# JWT
jwt.secret=mySecretKey123456789012345678901234567890
jwt.expiration=2592000000  # 30 days in milliseconds

# Email
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=your-email@gmail.com
spring.mail.password=your-app-password
```

## Notes

- **JWT Tokens**: Valid for 30 days from issuance
- **Refresh Tokens**: Can be used to generate new access tokens
- **Password Security**: All passwords are hashed using BCrypt
- **OTP**: Valid for 5 minutes after generation
- **Email Service**: Configured for Gmail SMTP (requires app password)

## Development

### Build and Run
```bash
# Clean and build
mvn clean install

# Run application
mvn spring-boot:run

# Run tests
mvn test
```

### Database
- **Development**: H2 in-memory database
- **Production**: PostgreSQL
- **Schema**: Auto-generated with Hibernate DDL updates
