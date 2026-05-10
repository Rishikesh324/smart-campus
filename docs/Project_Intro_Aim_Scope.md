# 1. Introduction
Educational institutions host a variety of events essential for student development. However, managing these events traditionally relies on fragmented channels like physical notice boards and disjointed emails, leading to communication gaps and logistical hurdles. The **Smart Campus Event Management System** addresses these inefficiencies by providing a centralized, automated digital platform. This full-stack web application serves as a single source of truth for campus activities, allowing students to easily discover and register for events while providing administrators with powerful management tools. Furthermore, the system incorporates an "Innovation Module"—featuring an interactive chatbot and custom JavaScript modals—to deliver a state-of-the-art, intuitive user experience.

---

# 2. Aim of the Project
The primary aim of the **Smart Campus Event Management System** is to develop a centralized web application that streamlines campus event administration. Specifically, it aims to:
- **Eradicate Communication Gaps** by providing a singular platform for event discovery.
- **Automate Registrations** through a seamless, one-click digital sign-up process.
- **Empower Administrators** with a secure dashboard for event creation and tracking.
- **Enhance User Engagement** via an Innovation Module featuring a rule-based Campus Assistant Chatbot and secure, custom interactive modal prompts.

---

# 3. Scope of the Project
The project focuses on developing a functional Minimum Viable Product (MVP) tailored for internal institutional use.

**In-Scope Features:**
- **Student Portal:** A responsive interface for students to browse events, view details, and manage personal registrations.
- **Administrator Dashboard:** A secure backend accessible only to authorized personnel to perform CRUD operations on events and monitor metrics.
- **Innovation Module:** A custom-built, rule-based JavaScript Chatbot for automated student assistance, alongside interactive JavaScript Modal Prompts that prevent accidental form submissions.

**Out-of-Scope Features:**
- **Payment Processing:** The system handles free campus activities and does not integrate real-money payment gateways.
- **External Notifications:** The system relies on on-screen UI notifications rather than paid third-party SMS or Email APIs.

---

# 4. Framework and Technology Stack
The project is built on a robust, industry-standard full-stack framework to ensure security, scalability, and performance.

- **Backend (Spring Boot):** The core application uses Java and Spring Boot. It utilizes **Spring MVC** for architectural routing, **Spring Data JPA** for Object-Relational Mapping (ORM), and **Spring Security** to protect the administrator portal.
- **Database (H2):** An in-memory relational database management system (RDBMS) is used for efficient, lightweight data storage during development and testing.
- **Frontend (Thymeleaf & Vanilla web tech):** The user interface is dynamically rendered using **Thymeleaf** templates. To fulfill the requirement of no paid external dependencies, the modern "glassmorphism" aesthetic and the advanced Innovation Module (Chatbot and Modals) are engineered entirely using pure **HTML5, CSS3, and JavaScript**.
