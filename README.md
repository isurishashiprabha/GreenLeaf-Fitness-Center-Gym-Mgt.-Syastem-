# 🏋️ GreenLeaf Fitness Center – Gym Management System

A Java-based Gym Management System developed to simplify and manage the daily operations of a fitness center. This application provides an efficient way to manage gym members, trainers, equipment, training sessions, and payments through a user-friendly desktop interface.

---

## 📌 Project Overview

The **GreenLeaf Fitness Center – Gym Management System** is a desktop application developed using Java to support the administrative activities of a fitness center.

The system helps administrators maintain gym-related information, manage member records, organize trainer details, monitor equipment, handle training sessions, and manage payment records.

It is designed with a user-friendly graphical interface to make gym management tasks easier, faster, and more organized.

## ✨ Key Features

- **Admin Login** – Secure login functionality for system administration.
- **Member Management** – Add, view, update, and manage gym member information.
- **Trainer Management** – Maintain trainer details and specializations.
- **Equipment Management** – Manage gym equipment information and maintenance costs.
- **Training Session Management** – Organize and manage member training sessions.
- **Payment Management** – Maintain payment details, session costs, equipment costs, and payment status.
- **Admin Profile Management** – Manage administrator profile information and account details.
- **Database Integration** – Store and manage application data using a relational database.
- **User-Friendly Interface** – Simple and organized graphical user interface.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core application development |
| Java Swing | Graphical User Interface (GUI) |
| NetBeans IDE | Development environment |
| JDBC | Database connectivity |
| MariaDB / MySQL | Database management |

## 🗄️ Database Details

The system uses a relational database named `greenleaf_db`.

The database includes the following main tables:

- `members` – Stores gym member information.
- `trainers` – Stores trainer details.
- `equipment` – Stores gym equipment records.
- `sessions` – Stores training session information.
- `payments` – Stores payment records.
- `receptionists` – Stores administrator login and profile information.

## 📂 Project Structure

```text
GreenLeaf-Fitness-Center/
│
├── src/
│   ├── config/
│   │   └── DBConnection.java
│   │
│   ├── dao/
│   │   ├── MemberDAO.java
│   │   ├── TrainerDAO.java
│   │   ├── EquipmentDAO.java
│   │   ├── SessionDAO.java
│   │   └── ReceptionistDAO.java
│   │
│   ├── service/
│   │   └── AuthenticationService.java
│   │
│   └── (Other Java source files)
│
├── database/
│   └── greenleaf_db.sql
│
├── nbproject/
├── build/
└── README.md
```

*Note: The structure above provides an overview of the main project components.*

## 🚀 Getting Started

Follow these steps to run the project on your local computer.

### Prerequisites

Make sure you have installed:

- Java Development Kit (JDK)
- NetBeans IDE
- MariaDB or MySQL Server
- JDBC database driver

### 1. Clone the Repository

```bash
git clone https://github.com/isurishashiprabha/GreenLeaf-Fitness-Center-Gym-Mgt.-Syastem-.git
```

### 2. Open the Project

1. Open NetBeans IDE.
2. Select **File → Open Project**.
3. Locate the cloned project folder.
4. Open the GreenLeaf Fitness Center project.

### 3. Set Up the Database

1. Start your MariaDB or MySQL server.
2. Open phpMyAdmin or your preferred database management tool.
3. Import the provided SQL database file.
4. Make sure the database name is `greenleaf_db`.

### 4. Configure Database Connection

Open the `DBConnection.java` file and check the database connection settings.

Update the database URL, username, and password according to your local database configuration.

### 5. Run the Application

1. Open the project in NetBeans IDE.
2. Build the project.
3. Run the main application file.
4. Log in using the locally configured administrator credentials.

## 🎯 Project Objectives

The main objectives of this project are:

- To simplify gym administration and daily management activities.
- To maintain accurate member and trainer records.
- To organize training sessions efficiently.
- To manage gym equipment and maintenance information.
- To maintain payment records systematically.
- To reduce manual work and improve operational efficiency.

## 🔮 Future Enhancements

The following features can be considered for future development:

- Online membership registration.
- Automated membership renewal notifications.
- Attendance tracking system.
- Monthly income and payment reports.
- Advanced dashboard with statistics and charts.
- Online payment integration.
- Web-based version of the application.

## 👩‍💻 Author

**Isuri Shashiprabha**

---

⭐ If you find this project interesting, feel free to explore the source code and learn more about the system.

**Thank you for visiting the GreenLeaf Fitness Center – Gym Management System!**
