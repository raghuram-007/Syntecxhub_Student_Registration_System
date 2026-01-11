
# 🎓 Student Registration System (Java + JDBC)

A **console-based Student Registration System** developed as part of the **Syntecxhub Java Internship Program**.  
This project demonstrates **CRUD operations** using **Java, JDBC, and MySQL**, with a clean console UI and secure database handling.

---

## 🏢 Internship Details
- **Company**: Syntecxhub  
- **Internship Domain**: Java Programming  
- **Project Name**: Student Registration System  
- **Task**: Database-driven Java application using JDBC  

---

## ✨ Features
✅ Add new student records  
✅ View all registered students  
✅ Update student course details  
✅ Delete student records  
✅ Persistent data storage using MySQL  
✅ Clean and user-friendly console interface  

---

## 🛠️ Technologies Used
- ☕ **Java (Core Java)**
- 🗄️ **MySQL**
- 🔗 **JDBC (MySQL Connector/J)**
- 🧰 **MySQL Workbench**
- 💻 **VS Code / Command Line**

---

## 📂 Project Structure
```

Syntecxhub_Student_Registration_System
│
├── src/
│   ├── Main.java
│   ├── StudentDAO.java
│   ├── DBConnection.java
│   └── Student.java
│
├── lib/
│   └── mysql-connector-j-9.5.0.jar
│
├── database/
│   └── student_db.sql
│
├── README.md
└── screenshots/

````

---

## 🗃️ Database Details
- **Database Name**: `student_db`
- **Table Name**: `students`

### Table Structure
```sql
CREATE TABLE students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    email VARCHAR(100),
    course VARCHAR(100),
    age INT
);
````

---

## ⚙️ How to Run the Project

### 1️⃣ Clone the Repository

```bash
git clone https://github.com/your-username/Syntecxhub_Student_Registration_System.git
```

### 2️⃣ Compile the Project

```bash
javac -cp ".;lib/mysql-connector-j-9.5.0.jar" *.java
```

### 3️⃣ Run the Application

```bash
java -cp ".;lib/mysql-connector-j-9.5.0.jar" Main
```

---

## 🖥️ Console Menu Preview

```
----------- MENU -----------
1. Add Student
2. View Students
3. Update Student
4. Delete Student
5. Exit
----------------------------
```

---

## 🔐 Security & Best Practices

* ✔️ Used **PreparedStatement** to prevent SQL Injection
* ✔️ Proper exception handling for database operations
* ✔️ Modular code structure (DAO pattern)

---


## 🎯 Learning Outcomes

* Practical experience with **JDBC**
* Hands-on **CRUD operations**
* Understanding **Java–Database connectivity**
* Improved **console UI design**
* Real-world internship project exposure

---

## 🙏 Acknowledgment

Special thanks to **Syntecxhub** for providing this internship opportunity and hands-on project experience.


