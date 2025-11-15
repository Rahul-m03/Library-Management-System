# Library Management System

A comprehensive Library Management System developed using **Advanced Java** technologies including JDBC, Swing, Servlets, and JSP.

## 🚀 Technologies Used

- **Java SE** - Core Java programming
- **JDBC** - Java Database Connectivity for database operations
- **Swing** - Desktop GUI application
- **Servlets** - Server-side request handling
- **JSP** - JavaServer Pages for dynamic web pages
- **MySQL** - Database management system

## 📋 Features

### Desktop Application (Swing)
- **User Authentication** - Secure login system
- **Dashboard** - Overview of library statistics
- **Book Management** - Add, edit, delete, and search books
- **User Management** - Manage library members and staff
- **Transaction Management** - Issue and return books
- **Fine Calculation** - Automatic fine calculation for overdue books
- **Reports** - View active and overdue transactions

### Web Application (Servlets & JSP)
- **Responsive Web Interface** - Modern and user-friendly design
- **Session Management** - Secure user sessions
- **RESTful Servlets** - Clean MVC architecture
- **Dynamic JSP Pages** - Server-side rendering
- **CRUD Operations** - Complete Create, Read, Update, Delete functionality

## 🗂️ Project Structure

```
LibraryManagementSystem/
├── src/
│   ├── com/library/
│   │   ├── model/          # Entity classes (Book, User, Transaction)
│   │   ├── dao/            # Data Access Objects (JDBC operations)
│   │   ├── util/           # Utility classes (DatabaseConnection)
│   │   ├── servlet/        # Servlet classes
│   │   └── gui/            # Swing GUI classes
│   └── db.properties       # Database configuration
├── web/
│   ├── WEB-INF/
│   │   └── web.xml         # Web application configuration
│   ├── css/
│   │   └── style.css       # Stylesheet
│   ├── *.jsp               # JSP pages
│   └── index.jsp           # Home page
├── database/
│   └── schema.sql          # Database schema
└── README.md
```

## 🛠️ Setup Instructions

### Prerequisites
- **JDK 8 or higher** installed
- **MySQL Server** installed and running
- **Apache Tomcat 9.x** (for web application)
- **MySQL Connector/J** JDBC driver
- **Java IDE** (Eclipse, IntelliJ IDEA, or NetBeans)

### Database Setup

1. **Start MySQL Server**
   ```bash
   # Windows
   net start MySQL80
   
   # Linux/Mac
   sudo service mysql start
   ```

2. **Create Database and Tables**
   ```bash
   mysql -u root -p < database/schema.sql
   ```
   
   Or manually execute the SQL commands:
   ```sql
   CREATE DATABASE library_db;
   USE library_db;
   -- Run all commands from schema.sql
   ```

3. **Configure Database Connection**
   
   Edit `src/db.properties`:
   ```properties
   db.url=jdbc:mysql://localhost:3306/library_db
   db.username=root
   db.password=your_password
   db.driver=com.mysql.cj.jdbc.Driver
   ```

### Running the Desktop Application (Swing)

1. **Add MySQL Connector to Classpath**
   - Download MySQL Connector/J from: https://dev.mysql.com/downloads/connector/j/
   - Add JAR to project build path

2. **Compile the Project**
   ```bash
   javac -d bin -cp "lib/mysql-connector-java.jar" src/com/library/**/*.java
   ```

3. **Run the Application**
   ```bash
   java -cp "bin;lib/mysql-connector-java.jar" com.library.gui.LibraryManagementGUI
   ```

4. **Login Credentials**
   - Username: `admin`
   - Password: `admin123`

### Running the Web Application (Servlets & JSP)

1. **Setup Tomcat Server**
   - Download and install Apache Tomcat 9.x
   - Configure in your IDE

2. **Create Web Application Structure**
   ```
   - Copy 'web' folder content to Tomcat's webapps/LibraryMS/
   - Copy compiled classes to webapps/LibraryMS/WEB-INF/classes/
   - Copy MySQL Connector JAR to webapps/LibraryMS/WEB-INF/lib/
   ```

3. **Deploy to Tomcat**
   - Using IDE: Right-click project → Run on Server
   - Manual: Copy files to Tomcat webapps directory

4. **Access the Application**
   ```
   http://localhost:8080/LibraryMS/login.jsp
   ```

5. **Default Login**
   - Username: `admin`
   - Password: `admin123`

## 📊 Database Schema

### Tables

**books**
- book_id (Primary Key)
- title, author, isbn
- publisher, publication_year, category
- quantity, available_quantity
- created_at

**users**
- user_id (Primary Key)
- username, password
- full_name, email, phone, address
- user_type (ADMIN, LIBRARIAN, MEMBER)
- created_at

**transactions**
- transaction_id (Primary Key)
- book_id (Foreign Key)
- user_id (Foreign Key)
- issue_date, due_date, return_date
- status (ISSUED, RETURNED, OVERDUE)
- fine_amount
- created_at

## 🎯 Key Functionalities

### JDBC Features
- Connection pooling with DatabaseConnection utility
- Prepared statements to prevent SQL injection
- Transaction management for data consistency
- CRUD operations for all entities

### Swing Features
- JFrame-based main window
- JTable for data display
- JDialog for forms
- Event handling for user interactions
- Model-View-Controller architecture

### Servlet Features
- HTTP request/response handling
- Session management
- Request forwarding and redirection
- Servlet annotations (@WebServlet)
- MVC pattern implementation

### JSP Features
- Dynamic content generation
- JSP directives and scriptlets
- JSTL and Expression Language
- Include directives for reusable components
- Session tracking

## 🔐 User Roles

- **ADMIN** - Full system access
- **LIBRARIAN** - Manage books and transactions
- **MEMBER** - View books and personal transactions

## 💰 Fine Calculation

- Fine Rate: Rs. 5 per day
- Calculated automatically on book return
- Overdue status updates automatically

## 🧪 Testing the Application

### Test Scenarios

1. **Book Management**
   - Add a new book
   - Search for books
   - Update book details
   - Delete a book

2. **User Management**
   - Register new member
   - Update user profile
   - View user list

3. **Transactions**
   - Issue a book to a user
   - Return a book
   - Calculate fine for overdue books
   - View transaction history

## 📝 Future Enhancements

- [ ] Email notifications for due dates
- [ ] Book reservation system
- [ ] Advanced search filters
- [ ] Report generation (PDF)
- [ ] Barcode scanning integration
- [ ] Mobile application
- [ ] REST API development

## 🐛 Troubleshooting

### Common Issues

1. **Database Connection Failed**
   - Verify MySQL is running
   - Check credentials in db.properties
   - Ensure database exists

2. **ClassNotFoundException: com.mysql.cj.jdbc.Driver**
   - Add MySQL Connector JAR to classpath
   - Verify JAR is in WEB-INF/lib for web app

3. **HTTP 404 Error**
   - Check Tomcat is running
   - Verify application is deployed
   - Check URL path

4. **Compilation Errors**
   - Ensure JDK version compatibility
   - Check all dependencies are in classpath

## 👥 Contributors

- Your Name - Developer

## 📄 License

This project is developed for educational purposes.

## 📞 Support

For any queries or issues, please contact:
- Email: your.email@example.com
- GitHub: https://github.com/yourusername

---

**Note**: This is an educational project demonstrating the use of JDBC, Swing, Servlets, and JSP technologies in building a complete application.
