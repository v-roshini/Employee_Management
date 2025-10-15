
# 🧑‍💼 Employee Management System (Week 2 - Web + Database)

## 📘 Project Objective
The **Employee Management System** is a web-based application built using **Java Servlets, JSP, and MySQL**.  
It allows HR/Admin users to **Add, View, Edit, and Delete** employee records in a database through a clean, responsive UI.

---

## 🚀 Features
- ➕ **Add Employee** – Add new employee details (name, role, salary, department)
- 👁 **View All Employees** – List all employees from the database
- ✏️ **Edit Employee** – Update employee details
- ❌ **Delete Employee** – Remove employee records
- 🔍 **Search Filter (Optional)** – Quickly find employees by name or department
- ✅ **Validation** – Name not empty, salary > 0
- 💾 **MySQL Integration** – All CRUD operations connected to a real database
- 💅 **Bootstrap UI** – Simple, modern, and responsive design

---

## 🏗️ Tech Stack
| Category | Technology Used |
|-----------|-----------------|
| Language | Java 8+ |
| Framework | Servlets + JSP |
| Database | MySQL |
| Build Tool | Maven |
| Server | Apache Tomcat 10 |
| IDE | Eclipse / IntelliJ IDEA |
| Version Control | GitHub |

---

## 🗂️ Project Structure



EmployeeManagementSystem/
│
├── src/main/java/net/javaguides/registration/
│ ├── controller/
│ │ ├── AddEmployeeServlet.java
│ │ ├── EditEmployeeServlet.java
│ │ ├── DeleteEmployeeServlet.java
│ │ ├── ViewAllEmployeesServlet.java
│ │ └── EmployeeServlet.java
│ │
│ ├── dao/
│ │ └── EmployeeDao.java
│ │
│ └── model/
│ └── Employee.java
│
├── src/main/webapp/
│ ├── WEB-INF/
│ │ └── views/
│ │ ├── add-employee.jsp
│ │ ├── edit-employee.jsp
│ │ ├── view-all-employees.jsp
│ │
│ ├── index.jsp
│ └── web.xml
│
└── pom.xml


---

## 🗃️ Database Setup

### Create Database
```sql
CREATE DATABASE ems_db;
USE ems_db;

Create Table
CREATE TABLE employees (
  id INT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(100) NOT NULL,
  role VARCHAR(50) NOT NULL,
  salary DECIMAL(10,2) NOT NULL,
  department VARCHAR(50) NOT NULL
);

Sample Data (Optional)
INSERT INTO employees (name, role, salary, department) VALUES
('Blaze', 'Manager', 35000.00, 'HR'),
('Niccolas Barron', 'Accountant', 25000.00, 'Finance'),
('Calia Park', 'Developer', 45000.00, 'IT'),
('Akarathi', 'Developer', 14000.00, 'IT');

⚙️ Setup Instructions
1. Clone the Project
git clone https://github.com/<your-username>/EmployeeManagementSystem.git

2. Import into Eclipse/IntelliJ

Go to File → Import → Existing Maven Project

Choose the cloned folder.

3. Configure Database

Open EmployeeDao.java

Update credentials:

private static final String URL = "jdbc:mysql://localhost:3306/ems_db?useSSL=false";
private static final String USER = "root";
private static final String PASSWORD = "rose";

4. Configure Tomcat

Add Tomcat 10 server in Eclipse.

Deploy the project to the server.

5. Run the Application

Start Tomcat server.

Open browser → http://localhost:8080/EmployeeManagementSystem

🧭 URL Mappings
Function	URL	Servlet
Add Employee	/addEmployee	AddEmployeeServlet
View All Employees	/viewAllEmployees	ViewAllEmployeesServlet
Edit Employee	/editEmployee?id=1	EditEmployeeServlet
Delete Employee	/employee?action=delete&id=1	EmployeeServlet
🧑‍💻 Validation Rules

Employee Name: cannot be empty

Role: required

Salary: must be greater than 0

Department: required

🧾 Deliverables

✅ Working Web Application (CRUD)
✅ Database connected (MySQL)
✅ Bootstrap UI
✅ Code pushed to GitHub
✅ README documentation (this file)
✅ Short demo to mentor

📸 Screenshots
Dashboard / Employee List

Displays all employees with edit and delete actions.

Add Employee Page

Add new employee details with form validation.

🧩 Future Enhancements

Add Login/Authentication for HR/Admin

Export Employee Data (CSV/PDF)

Search/Filter Employees dynamically using AJAX

👩‍💻 Author
Roshini-V

Roshini V
Java Full Stack Developer
