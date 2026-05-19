# Team Scoring Table

A Spring Boot web application for managing football/sports teams and calculating their scoring table. The system allows users to add, edit, delete, search, and display teams, while automatically calculating the number of matches played and total points based on wins, draws, and losses.

---

## Project Overview

**Team Scoring Table** is a simple team management and standings application. It stores team information, including team name, continent, wins, draws, and losses. The application then calculates:

- **Played matches** = wins + draws + losses
- **Points** = wins × 3 + draws

The project demonstrates a basic web application architecture using Spring Boot MVC, Thymeleaf templates, JDBC database access, and a small REST API endpoint for score calculation.

---

## Main Features

- Add a new team with its continent and match results.
- Edit existing team details.
- Delete teams from the table.
- Search teams by team name or continent.
- Display all teams in a scoring/standings table.
- Sort teams by name, continent, or points.
- Automatically calculate played matches and points.
- Use a REST endpoint to calculate team points dynamically.
- Render pages using Thymeleaf templates.
- Store team data using an H2 database.

---

## Technology Stack

| Layer | Technology |
|---|---|
| Backend | Java, Spring Boot |
| Web Framework | Spring MVC |
| Template Engine | Thymeleaf |
| Database | H2 Database |
| Database Access | Spring JDBC / NamedParameterJdbcTemplate |
| Build Tool | Maven |
| Frontend | HTML, CSS, JavaScript |
| Testing | JUnit / Spring Boot Test |

---

## Project Structure

```text
TeamScoringTable/
│
├── pom.xml
├── mvnw
├── mvnw.cmd
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── squ/com/teamscoringtable/
│   │   │       ├── TeamScoringTableApplication.java
│   │   │       │
│   │   │       ├── controller/
│   │   │       │   ├── HomeController.java
│   │   │       │   ├── RestPointsController.java
│   │   │       │   └── teamController.java
│   │   │       │
│   │   │       └── model/
│   │   │           ├── DataBaseAccess.java
│   │   │           └── team.java
│   │   │
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── Teams.mv.db
│   │       ├── Teams.trace.db
│   │       │
│   │       └── templates/
│   │           ├── index.html
│   │           ├── addTeam.html
│   │           ├── editTeam.html
│   │           ├── editTeamForm.html
│   │           ├── deleteTeam.html
│   │           ├── deleteResult.html
│   │           ├── teamDisplay.html
│   │           ├── teamResult.html
│   │           ├── Teams.sql
│   │           └── fragments/
│   │               ├── header.html
│   │               └── footer.html
│   │
│   └── test/
│       └── java/squ/com/teamscoringtable/
│           └── TeamScoringTableApplicationTests.java
```

---

## How the System Works

### 1. Home Page

The home page provides navigation links to the main features of the application:

- Add Team
- Edit Team
- Delete Team
- Display Results

### 2. Add Team

The user enters:

- Team name
- Continent
- Number of wins
- Number of draws
- Number of losses

After submitting the form, the data is saved into the `Teams` table.

### 3. Edit Team

The edit page displays existing teams. The user can select a team, update its details, and save the changes.

### 4. Delete Team

The delete page allows users to search for a team and remove it from the database after confirmation.

### 5. Display Results

The display page shows all teams in a table. It includes:

- Team name
- Continent
- Wins
- Draws
- Losses
- Played matches
- Points

The application calculates played matches and points using the following formulas:

```text
Played = Won + Drawn + Lost
Points = (Won × 3) + Drawn
```

---

## Backend Components

### `TeamScoringTableApplication.java`

The main Spring Boot entry point. It starts the application.

### `teamController.java`

Handles the main web routes and connects the Thymeleaf pages with the database logic.

Main responsibilities:

- Show the home page.
- Display the add team form.
- Save a new team.
- Display teams for editing.
- Update team information.
- Display teams for deletion.
- Delete a selected team.
- Display and sort the scoring table.

### `RestPointsController.java`

Provides a REST API endpoint for calculating played matches and points.

Endpoint:

```text
POST /api/calculate
```

Example request body:

```json
{
  "won": 3,
  "drawn": 1,
  "lost": 1
}
```

Example response:

```json
{
  "played": 5,
  "points": 10
}
```

### `DataBaseAccess.java`

Responsible for database operations using `NamedParameterJdbcTemplate`.

It includes methods to:

- Get all teams.
- Get team by ID.
- Search teams.
- Save a new team.
- Update team details.
- Delete a team.

### `team.java`

Represents the team model with the following fields:

- `teamId`
- `teamName`
- `continent`
- `won`
- `drawn`
- `lost`

---

## Application Routes

| Method | Route | Description |
|---|---|---|
| `GET` | `/` | Open the home page |
| `GET` | `/addTeam` | Display the add team form |
| `POST` | `/addTeam` | Save a new team |
| `GET` | `/editTeam` | Display teams for editing/searching |
| `GET` | `/editTeam/{id}` | Display the edit form for one team |
| `POST` | `/editTeam/{id}` | Update selected team |
| `GET` | `/deleteTeam` | Display teams for deletion/searching |
| `POST` | `/deleteTeam/{id}` | Delete selected team |
| `GET` | `/displayResults` | Display the team scoring table |
| `POST` | `/api/calculate` | Calculate played matches and points |

---

## Database

The project uses an H2 database. The team table structure is defined in `Teams.sql`.

```sql
CREATE TABLE IF NOT EXISTS Teams (
    TeamID BIGINT AUTO_INCREMENT PRIMARY KEY,
    TeamName NVARCHAR(100) NOT NULL,
    Continent NVARCHAR(50) NOT NULL,
    Won INT NOT NULL,
    Drawn INT NOT NULL,
    Lost INT NOT NULL
);
```

The database connection is configured in:

```text
src/main/resources/application.properties
```

Current configuration:

```properties
spring.application.name=Team Scoring Table
spring.h2.console.enabled=true
spring.datasource.url=jdbc:h2:mem:WorldCup2022DB
```

The H2 console can be accessed after running the project at:

```text
http://localhost:8080/h2-console
```

Use this JDBC URL:

```text
jdbc:h2:mem:WorldCup2022DB
```

---

## Getting Started

### Prerequisites

Make sure you have the following installed:

- Java 21 or later
- Maven, or use the included Maven Wrapper
- IntelliJ IDEA, Eclipse, VS Code, or another Java IDE

---

## Running the Project

### Option 1: Run with Maven Wrapper on Windows

```bash
mvnw.cmd spring-boot:run
```

### Option 2: Run with Maven Wrapper on macOS/Linux

```bash
chmod +x mvnw
./mvnw spring-boot:run
```

### Option 3: Run from IntelliJ IDEA

1. Open the project folder.
2. Wait for Maven dependencies to load.
3. Open `TeamScoringTableApplication.java`.
4. Click **Run**.

After running the application, open:

```text
http://localhost:8080
```

---

## Useful Commands

### Build the project

```bash
mvnw.cmd clean package
```

or on macOS/Linux:

```bash
./mvnw clean package
```

### Run tests

```bash
mvnw.cmd test
```

or on macOS/Linux:

```bash
./mvnw test
```

---

## Example Scoring Calculation

| Team | Won | Drawn | Lost | Played | Points |
|---|---:|---:|---:|---:|---:|
| Oman | 3 | 1 | 1 | 5 | 10 |
| Brazil | 2 | 2 | 1 | 5 | 8 |
| Japan | 1 | 3 | 1 | 5 | 6 |

Calculation example:

```text
Oman points = (3 wins × 3 points) + 1 draw = 10 points
Oman played matches = 3 + 1 + 1 = 5 matches
```

---

## Current Implementation Notes

- The project uses a simple MVC structure.
- Team data is accessed using Spring JDBC instead of JPA entities.
- The standings page calculates played matches and points dynamically through `/api/calculate`.
- The project uses Thymeleaf pages rather than a separate frontend framework.
- The class name and application metadata were updated from the original homework-style name to **Team Scoring Table**.

---


## Author

Developed by **Bashar Ahmed Al-Muqaimi**.
