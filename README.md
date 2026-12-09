💰 Expense Tracker – Full Stack Application

A full-stack Expense Tracker Application developed using Spring Boot and React.js that helps users manage their daily expenses efficiently. The application provides REST APIs to create, retrieve, update, and delete expenses, along with filtering expenses based on categories.

🚀 Technologies Used
Backend
Java
Spring Boot
Spring Web (REST API)
Spring Data JPA
Hibernate
MySQL
Maven
Frontend
React.js
JavaScript
HTML5
CSS3
Axios
React Hooks
Tools
Eclipse / IntelliJ IDEA
VS Code
Postman
MySQL Workbench
Git & GitHub
📁 Project Structure
text
Expense-Tracker/
│
├── backend/
│   └── src/main/java/com/vcube/expensetracker/
│       ├── controller/
│       │   └── ExpenseController.java
│       ├── model/
│       │   └── ExpenseTracker.java
│       ├── service/
│       │   └── ExpenseTrackerService.java
│       └── repository/
│           └── ExpenseTrackerRepository.java
│
├── frontend/
│   ├── public/
│   └── src/
│       ├── components/
│       ├── App.js
│       ├── App.css
│       └── index.js
│
└── README.md

✨ Features
Add new expenses.
View all expenses.
View a particular expense using its ID.
Update existing expense details.
Delete expenses by ID.
Filter expenses based on category.
RESTful API integration between React and Spring Boot.
User-friendly frontend interface.
🔗 REST API Endpoints

Base URL:

text
http://localhost:8080/expense

HTTP Method	Endpoint	Description
POST	/create	Create a new expense
GET	/getExpenses	Retrieve all expenses
GET	/getExpense/{expenseId}	Retrieve expense by ID
GET	/getExpense/cat/{category}	Retrieve expenses by category
PUT	/update/{expenseId}	Update an existing expense
DELETE	/del/{expenseId}	Delete an expense
GET	/hello	Check backend application
📌 API Usage Examples
1. Create Expense

POST

text
http://localhost:8080/expense/create


Request Body:

json
{
  "expenseName": "Food",
  "category": "Personal",
  "amount": 500,
  "description": "Lunch expenses"
}

2. Get All Expenses

GET

text
http://localhost:8080/expense/getExpenses

3. Get Expense By ID

GET

text
http://localhost:8080/expense/getExpense/1

4. Get Expenses By Category

GET

text
http://localhost:8080/expense/getExpense/cat/Personal

5. Update Expense

PUT

text
http://localhost:8080/expense/update/1


Request Body:

json
{
  "expenseName": "Shopping",
  "category": "Personal",
  "amount": 1500,
  "description": "Shopping expenses"
}

6. Delete Expense

DELETE

text
http://localhost:8080/expense/del/1

7. Test Backend

GET

text
http://localhost:8080/expense/hello


Response:

text
Spring boot is more simple than core java

⚙️ Installation and Setup
Prerequisites

Make sure you have installed:

Java JDK 17 or above (depending on your Spring Boot version)
Node.js and npm
MySQL Server
Maven
VS Code / Eclipse / IntelliJ IDEA
Step 1: Clone the Repository
bash
git clone https://github.com/your-username/Expense-Tracker.git

bash
cd Expense-Tracker

Step 2: Backend Setup (Spring Boot)
Open the backend project in Eclipse or IntelliJ IDEA.
Configure your MySQL database in application.properties.

Example:

properties
spring.datasource.url=jdbc:mysql://localhost:3306/expense_tracker
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

server.port=8080

Create the MySQL database:
sql
CREATE DATABASE expense_tracker;

Run the Spring Boot application.

Using Maven:

bash
mvn spring-boot:run


Backend runs at:

text
http://localhost:8080

Step 3: Frontend Setup (React)

Navigate to the frontend directory:

bash
cd frontend


Install dependencies:

bash
npm install


Install Axios:

bash
npm install axios


Start the React application:

bash
npm start


Frontend runs at:

text
http://localhost:3000

🔄 Application Workflow
User interacts with the React frontend.
React sends HTTP requests to the Spring Boot REST API using Axios.
Spring Boot Controller receives the requests.
Service layer handles the business logic.
Repository layer communicates with the MySQL database using Spring Data JPA.
The response is returned to React in JSON format.
React displays the updated expense information to the user.
🏗️ Application Architecture
text
        React Frontend
              |
              | Axios / HTTP Requests
              |
              v
     Spring Boot Controller
              |
              v
       Service Layer
              |
              v
      Repository Layer
              |
              v
          MySQL DB

🔮 Future Enhancements
User Registration and Login.
JWT Authentication and Authorization.
Monthly and yearly expense reports.
Expense visualization using charts.
Search and sorting functionality.
Budget management.
Export expense reports to PDF or Excel.
Responsive UI for mobile devices.
👨‍💻 Author

N.Tarangini


📄 License

This project is developed for educational and learning purposes. You are free to modify and enhance it for your own use.

⭐ If you find this project useful, consider giving it a star on GitHub!
