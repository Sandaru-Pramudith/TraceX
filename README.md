<div align="center">

# 📦 TraceX
### Parcel & Post Office Management System

![Java](https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=java)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.0-brightgreen?style=for-the-badge&logo=springboot)
![H2](https://img.shields.io/badge/Database-H2-blue?style=for-the-badge)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-Frontend-green?style=for-the-badge)
![Maven](https://img.shields.io/badge/Maven-Build-red?style=for-the-badge&logo=apachemaven)

A full-stack web application to digitize and streamline parcel tracking and post office management.

</div>

---

## 📌 Overview

**TraceX** is a Spring Boot MVC web application that allows post offices to manage parcels, track delivery status in real time, maintain parcel history, and manage post office records — all through a clean, intuitive web interface.

---

## ✨ Features

| Feature | Description |
|---|---|
| 📦 Parcel Management | Create, view, edit, and delete parcels |
| 🔄 Status Tracking | Update parcel status (Registered → Dispatched → In Transit → Delivered) |
| 📜 Parcel History | Full timeline of every status change with location and notes |
| 🏢 Post Office Management | Add and manage post office records |
| 🔎 Search | Search parcels by sender or receiver name |
| 📊 Dashboard | Live stats — total parcels, delivered, in transit, offices |

---

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| Backend | Java 21, Spring Boot 3.2.0 |
| Web Layer | Spring MVC |
| Database Access | Spring Data JPA / Hibernate |
| Database | H2 (in-memory) |
| Frontend | Thymeleaf, HTML5, CSS3 |
| Build Tool | Maven |

---

## 🏗️ Project Structure

```
tracex/
├── src/main/java/com/tracex/
│   ├── TraceXApplication.java
│   ├── DataInitializer.java
│   ├── controllers/
│   │   ├── TraceXController.java
│   │   ├── ParcelsController.java
│   │   ├── ParcelHistoryController.java
│   │   └── PostOfficeController.java
│   ├── services/
│   │   ├── ParcelsServices.java
│   │   ├── ParcelHistoryServices.java
│   │   └── PostOfficeServices.java
│   ├── repositories/
│   │   ├── ParcelsRepo.java
│   │   ├── ParcelHistoryRepo.java
│   │   └── PostOfficeRepo.java
│   └── models/
│       ├── Parcel.java
│       ├── ParcelHistory.java
│       ├── PostOffice.java
│       └── ParcelStatusForm.java
└── src/main/resources/
    ├── application.properties
    ├── templates/
    │   ├── dashboard.html
    │   ├── parcels/
    │   ├── offices/
    │   └── history/
    └── static/css/
        └── style.css
```

---

## 🗄️ Database Entities

### 📦 Parcel
- `id`, `sender`, `receiver`, `senderAddress`, `receiverAddress`, `weight`, `status`, `createdAt`, `postOffice`

### 📜 ParcelHistory
- `id`, `parcel`, `status`, `location`, `notes`, `timestamp`

### 🏢 PostOffice
- `id`, `name`, `address`, `contactDetails`

---

## ⚙️ Getting Started

### Prerequisites
- Java 21+
- Maven 3.8+

### Run the Application

```bash
# Clone the repository
git clone https://github.com/Sandaru-Pramudith/TraceX.git
cd TraceX

# Run with Maven
mvn spring-boot:run
```

Then open your browser at:
```
http://localhost:8080
```

> 💡 Sample data (3 post offices + 4 parcels) is automatically loaded on startup.

### H2 Database Console
```
http://localhost:8080/h2-console
JDBC URL: jdbc:h2:mem:tracexdb
Username: sa
Password: (leave blank)
```

---

## 🔄 Parcel Status Flow

```
REGISTERED → DISPATCHED → IN_TRANSIT → OUT_FOR_DELIVERY → DELIVERED
                                                         ↘ RETURNED
```

---

## 🧩 Architecture

```
Browser → Controller → Service → Repository → H2 Database
              ↕
          Thymeleaf Templates
```

The project follows a clean **MVC layered architecture** with full separation of concerns.

---

## 🚀 Future Improvements

- [ ] Spring Security (Authentication & Login)
- [ ] Role-Based Access Control (Admin / Staff)
- [ ] REST API with Swagger documentation
- [ ] Bootstrap UI upgrade
- [ ] MySQL production database support
- [ ] Docker support
- [ ] Cloud deployment (AWS / Azure)

---

## 👨‍💻 Author

**Sandaru Pramudith**  
Java Developer | Spring Boot Enthusiast | Full Stack Learner

[![GitHub](https://img.shields.io/badge/GitHub-Sandaru--Pramudith-black?style=flat&logo=github)](https://github.com/Sandaru-Pramudith)

---

## 📄 License

This project is developed for educational purposes.
