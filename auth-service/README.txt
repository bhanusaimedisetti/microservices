PRIMEHAVEN AUTH SERVICE (Java 21)

Requirements:
- JDK 21
- Maven 3.6+ (or use your IDE's Maven support)
- Eureka Server running at http://localhost:8761

Run in VS Code:
1. Extract this ZIP.
2. Open the extracted 'auth-service' folder in VS Code.
3. Make sure VS Code uses JDK 21:
   java -version
   javac -version
4. Open a terminal in this folder and run:
   mvn clean spring-boot:run

Service:
- Port: 8083
- Eureka application name: AUTH-SERVICE
- H2 console: http://localhost:8083/h2-console
  JDBC URL: jdbc:h2:mem:authdb
  User: sa
  Password: (blank)

Register:
POST http://localhost:8083/auth/register
Content-Type: application/json
{
  "username": "ravi",
  "password": "Password@123",
  "role": "USER"
}

Login:
POST http://localhost:8083/auth/login
Content-Type: application/json
{
  "username": "ravi",
  "password": "Password@123"
}

The login response contains a JWT token.

Notes:
- This is a development starter service. The JWT secret in application.properties is for local development only.
- Public registration intentionally allows USER only. Assign ADMIN through a secure administrative process.
- This sample issues JWTs but does not yet include a JWT authentication filter for protecting other services.
