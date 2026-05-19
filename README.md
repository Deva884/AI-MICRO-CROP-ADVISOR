# AI Micro Climate Crop Advisor

A Full-Stack web application designed as a final year project to recommend crops to farmers based on micro-climate parameters using AI/ML simulated logic. 

## Tech Stack
- **Backend**: Java, Spring Boot, Spring Data JPA
- **Database**: MySQL
- **Frontend**: HTML5, CSS3 (Glassmorphism Dark Theme), JavaScript (Vanilla), Bootstrap 5, Chart.js

## Features
- User Authentication (Login/Register)
- AI Crop Recommendation Engine (Rule-based mockup)
- Micro-climate data input (Temp, Humidity, Rainfall, Soil)
- Yield prediction, Fertilizer & Irrigation suggestions
- Risk alerts (Drought, Flood, Pest)
- History dashboard with Chart.js visualization
- Responsive, Premium Glassmorphism UI

## Project Structure
- `backend/`: Spring Boot Java application
- `frontend/`: Static HTML/CSS/JS files
- `database/`: SQL reference schema

## Setup Instructions

### 1. Database Setup
1. Install MySQL Server.
2. Create a database named `crop_advisor_db`.
   ```sql
   CREATE DATABASE crop_advisor_db;
   ```
3. Update `backend/src/main/resources/application.properties` with your MySQL `username` and `password` if they differ from the defaults (root / empty).

### 2. Run the Backend
1. Ensure you have Java 17+ and Maven installed.
2. Navigate to the `backend/` folder.
3. Run the Spring Boot app:
   ```bash
   mvn spring-boot:run
   ```
   Or open the project in an IDE (IntelliJ/Eclipse) and run `CropAdvisorApplication.java`.
4. The server will start on `http://localhost:8080`.

### 3. Run the Frontend
1. The frontend consists of static files.
2. You can use any static file server (e.g., VS Code Live Server, Python `http.server`, or Node `serve`).
3. Alternatively, just open `frontend/index.html` directly in your browser.
4. Note: API calls will hit `http://localhost:8080/api/...`.

## Demo Usage
1. Go to `index.html`.
2. Click "Join Now" to register a new account.
3. Login with your credentials.
4. Click "New Prediction" and enter realistic climate data (e.g., Temp: 25, Humidity: 65, Rainfall: 100, Soil Type: Loamy).
5. View the AI generated recommendations and charts on the Results page.
