# Xakaton Student Portal

Web application prototype from the Xakaton hackathon. The project contains:

- `xakaton-project/` - React frontend.
- `starter/` - Spring Boot backend with an H2 database.

## Requirements

- Node.js 18+
- Java 17+

## Backend

```bash
cd starter
mvn spring-boot:run
```

The backend starts on `http://localhost:8080`.

## Frontend

```bash
cd xakaton-project
npm install
npm start
```

The frontend starts on `http://localhost:3000` and expects the backend at `http://localhost:8080` by default.

To use another backend URL, create `xakaton-project/.env.local`:

```env
VITE_API_BASE_URL=http://localhost:8080
```

## Build

```bash
cd xakaton-project
npm run build
```
