# 🚆 Railway Ticket Booking System (Java – Console Based)

## 📌 Project Overview
The Railway Ticket Booking System is a console-based Java application designed to simulate a basic railway reservation process.  
It allows users to book tickets, view booked tickets, and cancel tickets using a menu-driven interface.

This project demonstrates the use of **core Java concepts** and follows a **proper package-based folder structure**, making it suitable for academic submissions and beginner-level system design practice.

---

## 🎯 Objectives
- To understand object-oriented programming in Java
- To implement a real-world booking system using console input/output
- To practice package structuring and modular coding
- To use collections for dynamic data handling

---

## ✨ Features
- Book a railway ticket
- View all booked tickets
- Cancel a ticket using Ticket ID
- Auto-generated Ticket ID
- Menu-driven user interface

---

## 🛠️ Technologies Used
- Java (JDK 8 or above)
- Core Java concepts
- Collections (`ArrayList`)
- Packages
- Scanner class

---

## 🧱 Project Folder Structure
RailwayTicketBooking/
│
├── com/
│ └── railway/
│ ├── model/
│ │ └── Ticket.java
│ │
│ ├── service/
│ │ └── BookingService.java
│ │
│ └── main/
│ └── Main.java
│
├── README.md
└── .gitignore

yaml
Copy code

---

## 🧩 Modules Description

### 1. Ticket Module (`model`)
- Represents ticket details such as:
  - Ticket ID
  - Passenger name
  - Age
  - Source
  - Destination

### 2. Booking Service Module (`service`)
- Contains business logic:
  - Booking tickets
  - Viewing tickets
  - Cancelling tickets
- Manages ticket storage using `ArrayList`

### 3. Main Module (`main`)
- Entry point of the application
- Displays menu
- Handles user interaction

---

## ▶️ How to Compile and Run

### Step 1: Open Terminal in Project Directory
Navigate to the `RailwayTicketBooking` folder.

### Step 2: Compile the Program
```bash
javac com/railway/model/Ticket.java com/railway/service/BookingService.java com/railway/main/Main.java
Step 3: Run the Program
bash
Copy code
java com.railway.main.Main
📷 Sample Output
yaml
Copy code
--- Railway Ticket Booking System ---
1. Book Ticket
2. View Tickets
3. Cancel Ticket
4. Exit
Enter choice: 1

Passenger Name: Dhivya
Age: 21
Source: Coimbatore
Destination: Chennai

Ticket booked successfully!
Ticket ID: 1001
##📚 Concepts Applied
Object-Oriented Programming

Encapsulation

Classes and Objects

Java Packages

Collections Framework

Menu-driven console programming

##🚀 Future Enhancements
Seat availability tracking

Fare calculation

Date of journey

File handling for permanent storage

Database integration using MySQL

User authentication

##👩‍💻 Author
Dhivya Sathasivam
Bachelor of Information Technology
Sri Shakthi Institute of Engineering and Technology, Coimbatore

##📄 License
This project is created for educational purposes and is free to use for learning and academic submissions.

markdown
Copy code

---

## ✅ Why This README Is “Proper”
- Clear structure  
- Professional headings  
- Easy to understand  
- Interview & GitHub friendly  
- Accepted for college evaluation  

If you want, I can:
- Customize this README for **placement resume**
- Add **badges** (Java, GitHub)
- Write a **short GitHub description**
- Help you add **screenshots**

Just tell me what you want next.










