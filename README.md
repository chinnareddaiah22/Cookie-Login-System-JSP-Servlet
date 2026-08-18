# Cookie Login System - JSP Servlet

A Java web application that implements user login authentication using **JSP, Servlets, JDBC, Oracle Database, Cookies, and Sessions**.

## 📌 Project Overview

The Cookie Login System is a Java-based web application developed to understand and implement user authentication in a web environment.

The application connects to an Oracle database using JDBC and provides a login system using HTTP sessions and cookies.

## 🚀 Features

* User login authentication
* Oracle database connectivity
* JDBC-based database operations
* Cookie-based login functionality
* HTTP session management
* JSP-based user interface
* Servlet-based request handling
* Login validation
* Logout functionality

## 🛠️ Technologies Used

* **Java**
* **JSP**
* **Servlet**
* **JDBC**
* **Oracle Database**
* **HTML/CSS**
* **Cookies**
* **HTTP Session**
* **Apache Tomcat**

## 🏗️ Application Flow

```text
User
  ↓
Login Page (JSP)
  ↓
Login Request
  ↓
Servlet
  ↓
JDBC
  ↓
Oracle Database
  ↓
Authentication Result
  ↓
Session / Cookie
  ↓
Home Page
```

## 📂 Project Structure

```text
Cookie-Login-System-JSP-Servlet
│
├── src
│   └── main
│       ├── java
│       └── webapp
│
├── .classpath
├── .project
└── README.md
```

## 🔐 Authentication

The application demonstrates two important concepts used in Java web applications:

### Cookies

Cookies are used to store client-side information that can be used to maintain login-related functionality.

### Sessions

HTTP sessions are used to maintain user information across multiple requests after successful authentication.

## 🗄️ Database

The application uses **Oracle Database** with **JDBC** for database connectivity.

The application performs database operations through JDBC and validates user login information against the stored data.

## ⚙️ How to Run

### 1. Clone the repository

```bash
git clone https://github.com/chinnareddaiah22/Cookie-Login-System-JSP-Servlet.git
```

### 2. Import the project

Import the project into Eclipse as an existing Java web project.

### 3. Configure Oracle Database

Create the required database/table and update the JDBC connection details according to your Oracle environment.

### 4. Configure Apache Tomcat

Deploy the application on Apache Tomcat.

### 5. Start the server

Start Tomcat and open the application in a browser.

## 🎯 Learning Outcomes

This project helped me understand:

* Java web application development
* JSP and Servlet communication
* JDBC database connectivity
* Oracle database integration
* Login authentication
* Cookies
* HTTP sessions
* Request and response handling
* Deployment using Apache Tomcat

## 👨‍💻 Author

**Chinnareddaiah**

GitHub:
https://github.com/chinnareddaiah22
