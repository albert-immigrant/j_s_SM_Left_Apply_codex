# Authentication Setup

This document describes the authentication system implemented for the Leave Request Management application.

## Backend Authentication

### Dependencies Added
- **Spring Security**: For authentication and authorization
- **JWT (JSON Web Tokens)**: For stateless token-based authentication
  - `jjwt-api`, `jjwt-impl`, `jjwt-jackson` (version 0.12.3)

### Security Configuration

All API endpoints (except `/api/auth/**` and `/actuator/**`) now require authentication via JWT token.

**Security Features:**
- JWT-based stateless authentication
- Password encryption using BCrypt
- CORS configuration integrated with Spring Security
- Session management set to STATELESS

### User Model

The `User` entity includes:
- `id`: Primary key
- `username`: Unique username for login
- `password`: Encrypted password (BCrypt)
- `name`: Display name
- `role`: User role (EMPLOYEE, L1_MANAGER, L2_MANAGER, ADMIN)
- `createdAt`, `updatedAt`: Timestamps

### Default Users

On application startup, the following default users are created (if no users exist):

1. **Employee**
   - Username: `employee`
   - Password: `password`
   - Role: `EMPLOYEE`

2. **L1 Manager**
   - Username: `l1manager`
   - Password: `password`
   - Role: `L1_MANAGER`

3. **L2 Manager**
   - Username: `l2manager`
   - Password: `password`
   - Role: `L2_MANAGER`

### API Endpoints

#### Public Endpoints (No Authentication Required)
- `POST /api/auth/login` - Login endpoint

#### Protected Endpoints (Authentication Required)
- All `/api/leaves/**` endpoints require a valid JWT token

### JWT Configuration

JWT settings in `application.yml`:
```yaml
jwt:
  secret: mySecretKeyForJWTTokenGenerationThatShouldBeAtLeast256BitsLongForSecurity
  expiration: 86400000  # 24 hours in milliseconds
```

**Important**: In production, change the JWT secret to a secure random string.

### Authentication Flow

1. User sends login request with username and password
2. Backend validates credentials
3. If valid, backend generates JWT token containing username and role
4. Frontend stores token in localStorage
5. Frontend includes token in `Authorization: Bearer <token>` header for all subsequent requests
6. Backend validates token on each request

## Frontend Authentication

### Components

1. **LoginComponent** (`/login`)
   - Login form with username and password
   - Displays default user credentials for testing
   - Redirects to home page on successful login

### Services

1. **AuthService**
   - Handles login/logout
   - Manages JWT token storage (localStorage)
   - Provides current user information
   - Observable for user state changes

### Interceptors

1. **AuthInterceptor**
   - Automatically adds `Authorization: Bearer <token>` header to all HTTP requests
   - Handles 401 errors by logging out user and redirecting to login

### Guards

1. **AuthGuard**
   - Protects routes requiring authentication
   - Redirects to login if user is not authenticated

### Protected Routes

All routes except `/login` are protected:
- `/` - Leave list (requires auth)
- `/apply` - Apply for leave (requires auth)
- `/audit/:id/:level` - Audit leave request (requires auth)

### User Interface

- Navigation bar shows current user name and role
- Logout button in navigation
- Navigation bar only visible when authenticated
- Automatic redirect to login on token expiration

## Testing Authentication

1. Start the backend application
2. Start the frontend application (`npm start` in frontend directory)
3. Navigate to `http://localhost:4200`
4. You will be redirected to `/login`
5. Use one of the default credentials to login
6. After login, you can access all protected routes

## Security Best Practices

1. **Change Default Passwords**: In production, change all default user passwords
2. **Secure JWT Secret**: Use a strong, randomly generated secret key for JWT signing
3. **HTTPS**: Always use HTTPS in production
4. **Token Expiration**: Consider shorter token expiration times for sensitive applications
5. **Password Policy**: Implement password strength requirements
6. **Rate Limiting**: Consider adding rate limiting to login endpoint
7. **Account Lockout**: Implement account lockout after failed login attempts
