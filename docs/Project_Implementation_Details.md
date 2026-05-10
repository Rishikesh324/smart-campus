# 1 Frontend Implementation

### 1.1 Environment Setup
The frontend of the Smart Campus Event Management System utilizes server-side rendering, eliminating the need for a separate Node.js or Webpack build environment. The required environment solely consists of a modern web browser (e.g., Google Chrome, Mozilla Firefox) with JavaScript enabled. Development requires a text editor or an IDE with HTML/CSS support. The integration of Thymeleaf depends on the Spring Boot backend server running concurrently.

### 1.2 Structure of the Project
The frontend architecture follows standard Spring Boot directory conventions:
- **`src/main/resources/templates/`**: Houses all Thymeleaf HTML templates. Key files include `layout.html` (the master layout containing global navigation, the Chatbot Innovation Module, and Custom Modals), `events.html` (displays the event directory), and `register.html` (the event registration form).
- **`src/main/resources/static/css/`**: Contains `style.css`, which defines the entire visual language of the application, including the modern "glassmorphism" aesthetic and CSS micro-animations. 

### 1.3 Execution Procedure
Because the frontend is tightly coupled with the backend via Thymeleaf, there is no separate startup command for the UI. Upon launching the Spring Boot application, the embedded Tomcat server compiles the templates. The user simply opens a web browser and navigates to `http://localhost:8080/`. The server dynamically injects Java data (e.g., event lists) into the HTML before serving it to the browser.

---

# 2 Backend Implementation

### 2.1 Environment Setup
The backend environment is built on the Java ecosystem. The required tools include:
- **Java Development Kit (JDK):** Version 17 or higher to support modern language features.
- **Build Tool:** Apache Maven (v3.6+) for dependency management and project building.
- **IDE:** Eclipse IDE for Enterprise Java and Web Developers (or IntelliJ IDEA) configured with Spring Tools.

### 2.2 Structure of the Project
The backend strictly adheres to the Model-View-Controller (MVC) architectural pattern, organized into specific Java packages within `src/main/java/com/smartcampus/eventmanagement/`:
- **`config/`**: Contains security and application configurations (e.g., `SecurityConfig.java` for Admin authentication).
- **`model/`**: Contains Plain Old Java Objects (POJOs) annotated with `@Entity` that map to database tables.
- **`repository/`**: Interfaces extending `JpaRepository` for data access.
- **`service/`**: Contains the core business logic.
- **`controller/`**: Handles incoming HTTP requests, invokes services, and returns Thymeleaf view names.

### 2.3 Execution Procedure Content
To execute the backend, the developer must:
1. Import the project folder into Eclipse as an "Existing Maven Project."
2. Right-click the project, navigate to **Maven > Update Project** to download dependencies listed in `pom.xml`.
3. Locate `EventManagementApplication.java` containing the `@SpringBootApplication` annotation and the `main` method.
4. Right-click the file and select **Run As > Java Application**.
5. The embedded Apache Tomcat server will initialize and bind to port `8080`.

---

# 3 Database Implementation

### 3.1 Database Configuration
To ensure a lightweight and highly portable application suitable for academic demonstration, an **H2 In-Memory Database** is utilized. Configuration is centralized in `src/main/resources/application.properties`. 
Key configurations include:
- `spring.datasource.url=jdbc:h2:mem:smartcampus` (Defines the in-memory instance).
- `spring.datasource.username=sa` and `password=password` (Authentication credentials).
- `spring.jpa.hibernate.ddl-auto=update` (Instructs Hibernate to automatically create or update tables based on Java models).
- The web-based H2 console is enabled and accessible via `/h2-console`.

### 3.2 Schema Structure
The database schema utilizes a standard Relational Database Management System (RDBMS) structure. Because of the use of Spring Data JPA and the Hibernate Object-Relational Mapping (ORM) framework, developers do not need to write raw SQL scripts to define the schema. Instead, the schema is dynamically generated at runtime based on the `@Entity` classes defined in the `model/` package. The schema features primary keys for uniquely identifying records and establishes a clear one-to-many relationship (one Event can have multiple Registrations).

### 3.3 Tables Created
Based on the application's models, the ORM generates two primary tables:

1. **`EVENT` Table:**
   - Stores the master data for all campus events.
   - **Columns:** `id` (Primary Key, Auto-Incrementing), `title` (String), `description` (Text), `event_date` (Timestamp), `location` (String), `department` (String), `type` (String).

2. **`REGISTRATION` Table:**
   - Stores records of students signing up for specific events.
   - **Columns:** `id` (Primary Key, Auto-Incrementing), `event_id` (Foreign Key linked to the EVENT table), `student_name` (String), `student_email` (String), `student_id` (String).
