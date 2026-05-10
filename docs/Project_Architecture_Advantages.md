# 4.1 Project Architecture
The system uses a Spring Boot Model-View-Controller (MVC) pattern.
- **View:** Thymeleaf templates handle the UI.
- **Controller:** Processes incoming HTTP requests.
- **Service & Repository:** Manages business logic and interacts with the H2 Database via Spring Data JPA.

# 4.2 DataFlow Diagram
The data flow within the system follows a clear, unidirectional path depending on the user's role:
- **Student Flow:** The student (Client) accesses the web interface and requests the event directory. The Controller fetches event data from the Database and returns the View. When a student registers, their details flow through the Registration Controller, are validated, and then saved as a new record in the Database linked to the specific Event ID.
- **Admin Flow:** The administrator inputs credentials. Upon successful authentication by Spring Security, the admin gains access to the secure dashboard. Data flows from admin input forms (e.g., creating a new event) through the Admin Controller, where it is persisted into the Event table of the Database.
- **Chatbot Flow:** User input in the chat window is processed locally via JavaScript on the client side. The script pattern-matches the input against predefined rules and returns the appropriate text response directly to the DOM without requiring a server round-trip.

# 4.3 Module 1: Student Portal
This is the primary, public-facing module designed for the student body. It acts as a comprehensive event directory where users can browse both upcoming and completed workshops, seminars, and activities. The module handles the core functionality of event discovery and provides the registration interface, allowing students to seamlessly enroll in activities by inputting their credentials (Name, Email, Student ID) while viewing their personalized registration history.

# 4.4 Module 2: Administrator Dashboard
This secure, authenticated module is reserved for campus organizers and faculty. Protected by Spring Security, it serves as the command center for the application. Administrators utilize this module to perform complete CRUD (Create, Read, Update, Delete) operations on the event catalog. It replaces manual spreadsheet tracking by providing a digital interface to publish new events, correct details on existing ones, and remove canceled activities from the public portal.

# 4.5 Module 3: Innovation Module (Interactive AI & UX)
This module encompasses the advanced, pure-code frontend enhancements designed to elevate the user experience without relying on paid external APIs. It consists of two main features:
1. **The Campus Assistant Chatbot:** A persistent, rule-based interactive widget that automatically resolves frequently asked student queries regarding navigation and registration.
2. **Custom JavaScript Modals:** A system that intercepts critical user actions (like form submissions) to display branded, glassmorphism-styled confirmation prompts, effectively replacing disruptive and unprofessional native browser alerts.

---

# Advantages of this Project

### a) Centralized Information Hub
The system completely eliminates the reliance on fragmented communication channels such as physical notice boards, WhatsApp groups, and scattered email threads. By providing a single, authoritative digital source of truth, it ensures that all students have equal and immediate access to campus opportunities.

### b) Automated Administrative Workflows
The application significantly reduces the logistical burden placed on event organizers. By digitizing the registration process, it automatically tracks attendee lists and ties them to specific events, minimizing human error, preventing double-bookings, and eliminating the need for manual paper tracking or manual spreadsheet data entry.

### c) Enhanced UX without External Licensing Costs
The project delivers a state-of-the-art user interface—complete with glassmorphism aesthetics, micro-animations, and an interactive chatbot—built entirely using native web technologies. This provides a highly engaging student experience while completely avoiding the exorbitant licensing fees and API costs associated with commercial enterprise software like Cvent or Eventbrite.

---

# Disadvantages

The current iteration of the system has a few inherent limitations:
- **In-Memory Storage Limitations:** The application utilizes an H2 in-memory database for lightweight execution. Consequently, all event and registration data is wiped when the server restarts. Deploying this to production would require migrating to a persistent database like MySQL or PostgreSQL.
- **Lack of Payment Integration:** The system is exclusively designed for free campus activities. Hosting premium workshops that require ticketing fees is currently not supported, as it would require complex integrations with third-party payment gateways (e.g., Stripe).
- **Rule-Based Chatbot Constraints:** The Innovation Module's chatbot operates on predefined keywords and logic rules. Unlike advanced Large Language Models (LLMs), it cannot understand nuanced natural language or answer complex queries outside of its programmed scope.
