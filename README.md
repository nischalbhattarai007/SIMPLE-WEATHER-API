# Weather API — Micronaut + Gradle

A simple REST API that fetches live weather data using **Weatherstack API**.

---

## Project Structure

```
src/main/java/org/example/
├── Application.java              ← Entry point
├── controller/
│   └── WeatherController.java    ← REST endpoint (front door)
├── service/
│   └── WeatherService.java       ← Business logic (kitchen)
├── client/
│   └── WeatherClient.java        ← Calls Weatherstack API
└── model/
    └── WeatherDto.java           ← Shape of the response
```

---

## Prerequisites

- Java 21
- Gradle
- Free API key from [weatherstack.com](https://weatherstack.com)

---

## Setup

### 1. Get a FREE API Key
- Sign up at https://weatherstack.com
- Copy your API key from the dashboard

### 2. Create a `.env` file in the root of the project
```
WEATHER_API_KEY=your_actual_api_key_here
```

### 3. Load the `.env` and run

**Mac/Linux:**
```bash
export $(cat .env | xargs) && ./gradlew run
```

**Windows (Command Prompt):**
```cmd
set WEATHER_API_KEY=your_actual_api_key_here
gradlew run
```

Server starts at: `http://localhost:8080`

---

## Endpoint

### Get weather by city name

```
GET /api/weather?city={cityName}
```

**Example:**
```
GET http://localhost:8080/api/weather?city=Kathmandu
```

---

## Sample Response

```json
{
  "city": "Kathmandu",
  "temperature": 22.0,
  "humidity": 60.0,
  "windSpeed": 10.0,
  "description": "Partly cloudy"
}
```

---

## How it works

```
Postman
   ↓
WeatherController     ← receives GET request with city name
   ↓
WeatherService        ← extracts fields from raw API response
   ↓
WeatherClient         ← calls Weatherstack API over HTTP
   ↓
Weatherstack API      ← returns live weather data
```

---


