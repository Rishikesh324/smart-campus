# 🏛️ Smart Campus Event Management System

[![Java 17](https://img.shields.io/badge/Java-17-E61F24?style=flat-square&logo=java&logoColor=white)](https://www.oracle.com/java/)
[![Spring Boot 3.2.4](https://img.shields.io/badge/Spring%20Boot-3.2.4-6DB33F?style=flat-square&logo=spring-boot&logoColor=white)](https://spring.io/projects/spring-boot)
[![Thymeleaf](https://img.shields.io/badge/Frontend-Thymeleaf-005F0F?style=flat-square&logo=thymeleaf&logoColor=white)](https://www.thymeleaf.org/)
[![H2 Database](https://img.shields.io/badge/Database-H2-006DAB?style=flat-square)](https://www.h2database.com/)

A comprehensive, centralized full-stack web application designed to streamline the lifecycle of campus event administration. Built using **Spring Boot** and **Thymeleaf**, featuring a contemporary glassmorphic UI and an integrated **Innovation Module** (Rule-based Assistant & Custom Interactive Modals).

![Application Banner](assets/screenshots/Home_page.png)

---

## 🌟 Key Highlights

- 🔐 **Dual Access Levels**: Distinct role-based authentication for Student Portal and Admin Dashboard.
- 📊 **Event Orchestration**: Comprehensive CRUD capability for administrators and real-time registration metrics monitoring.
- 🤖 **Smart Assistant**: Built-in Rule-based Campus Assistant Chatbot providing instant support without external APIs.
- 💎 **Premium UX**: Intuitive "glassmorphic" design system ensuring seamless cross-device compatibility.

---

## 📸 Visual Showcase

### User Interfaces
| User Login | Registration Portal | Admin Module |
| :---: | :---: | :---: |
| ![User Login](assets/screenshots/User_login.png) | ![Registration](assets/screenshots/Reg_Event_Page.png) | ![Admin View](assets/screenshots/Admin_Login.png) |

### System Architecture & Workflow
The application follows a strict Model-View-Controller (MVC) paradigm ensuring scalability and clear Separation of Concerns.

| Architecture Diagram | Operational Workflow |
| :---: | :---: |
| ![Architecture](assets/screenshots/ProposedSystemArchitecture.png) | ![Workflow](assets/screenshots/Workflow.png) |

---

## 🛠️ Technology Stack

### Backend
- **Language**: Java 17
- **Framework**: Spring Boot 3.2.4 (Web, JPA, Security, DevTools)
- **Build Tool**: Apache Maven

### Persistence Layer
- **Database**: H2 Database (In-memory / File-based storage)
- **ORM**: Hibernate via Spring Data JPA

### Frontend
- **Templating Engine**: Thymeleaf
- **Styling**: Modern CSS3 (Glassmorphism techniques)
- **Interactivity**: Vanilla JavaScript (ES6+)

---

## 🚀 Installation & Setup

### Prerequisites
- **Java Development Kit (JDK) 17** or higher
- **Maven 3.6+** (optional, if not using Maven Wrapper)

### Step-by-Step Deployment

1. **Clone the repository**
   ```bash
   git clone https://github.com/YOUR_USERNAME/smart-campus-event-management.git
   cd smart-campus-event-management
   ```

2. **Build the artifact**
   If Maven is installed globally:
   ```bash
   mvn clean install
   ```

3. **Run the Application**
   ```bash
   mvn spring-boot:run
   ```

The application bootstraps on port `8080` by default.

### Accessing Services
- 🌐 **Frontend**: `http://localhost:8080/`
- 🛠️ **H2 Console**: `http://localhost:8080/h2-console`
  - *JDBC URL*: `jdbc:h2:file:./data/smartcampus`
  - *Username*: `sa`
  - *Password*: `password`

---

## 📂 Repository Structure

```text
├── 📁 .vscode/             # Editor configuration
├── 📁 assets/
│   └── 📁 screenshots/     # Visual assets & application captures
├── 📁 data/                # Local runtime persistence
├── 📁 docs/                # Project Reports, TeX outputs & Presentations
├── 📁 src/                 # Spring Boot Source Roots (Java/Resources)
├── 📄 .gitignore           # Standard ignoring schemas for Build & IDE bloat
├── 📄 pom.xml              # Apache Maven configuration
└── 📄 README.md            # Project documentation
```

---

## ✨ The Innovation Module

Going beyond foundational requirements, the platform implements advanced script-driven logic to maximize UX without recurring backend API costs:

1. **Interactive Dialog Modals**: Intercepting mission-critical operations to deliver high-context confirmation workflows instead of destructive standard alerts.
2. **Rule-based Chatbot Engine**: Provides real-time navigation logic to users inquiring regarding schedules and credentialing.

![Innovation Module Showcase](assets/screenshots/Inno_Module.png)

---
*Developed as an FSAD Project. Developed by Rishi.*
