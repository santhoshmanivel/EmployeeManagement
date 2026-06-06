#Employee Management System

##Overview

A Java-based Employee Management System developed using JDBC and MySQL for managing employee records efficiently. This application allows users to perform CRUD (Create, Read, Update, Delete) operations on employee records through an interactive menu-driven interface.

##Features
- Add New Employee
- View All Employees
- Search Employee by ID
- Update Employee Details
- Delete Employee Records
- MySQL Database Integration
- JDBC Connectivity

##Technologies Used

-Java
-JDBC
-MySQL
-Eclipse IDE

##Project Structure
```
EmployeeManagement/
│
├── src/
│   ├── com/santho/ems/app/
│   │   └── Main.java
│   │
│   ├── com/santho/ems/dao/
│   │   └── EmployeeDAO.java
│   │
│   ├── com/santho/ems/model/
│   │   └── Employee.java
│   │
│   ├── com/santho/ems/util/
│   │   └── DBConnection.java
│   │
│   └── module-info.java
│
├── .gitignore
├── .classpath
├── .project
└── README.md
```
##How to Run
1. Clone the repository.
2. Import the project into Eclipse.
3. Configure the MySQL database.
4. Update database credentials in DBConnection.java.
5. Run Main.java.

##Author
Santhosh Manivel

##GitHub Repository:
https://github.com/santhoshmanivel/EmployeeManagement
