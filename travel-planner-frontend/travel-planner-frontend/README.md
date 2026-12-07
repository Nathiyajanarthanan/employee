# Wanderly — Travel Planner Frontend

React + TypeScript + Vite frontend for the Spring Boot Travel Planner API.

## Requirements
- Node.js 20.19+ or 22.12+
- npm

## Run locally
```bash
npm install
cp .env.example .env
npm run dev
```

Set `VITE_API_BASE_URL` in `.env` to your Spring Boot API URL.

## Build
```bash
npm run build
```
The production files are generated in `dist/`.

## API expectations
This starter frontend expects:
- `GET /travel` returning an array of trip objects
- `POST /travel` accepting JSON with `destination`, `startDate`, `endDate`, `budget`, and `description`
- Optional `DELETE /travel/{id}`

**Important:** These field names are starter assumptions. Check your Java `Travel` entity and `TravelController` and adjust the TypeScript fields and request body to match your actual backend before relying on create/delete operations.

## CORS
Your Spring Boot controller must allow requests from the frontend origin. For a simple test, configure `@CrossOrigin` on the controller or a global CORS policy. Do not use wildcard origins with credentials in production.
