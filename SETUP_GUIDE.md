# 📖 Complete Step-by-Step Setup Guide
## Library Management System

Follow these steps carefully to set up and run your project.

---

## 📋 Prerequisites Checklist

Before starting, make sure you have:
- [ ] Windows Operating System
- [ ] Internet connection (for downloading required software)
- [ ] Administrator access on your computer

---

## STEP 1: Install Required Software

### 1.1 Install Java Development Kit (JDK)

1. **Download JDK:**
   - Go to: https://www.oracle.com/java/technologies/downloads/
   - Download JDK 8 or higher (recommend JDK 11 or 17)
   - Choose Windows installer (.exe file)

2. **Install JDK:**
   - Run the downloaded .exe file
   - Click "Next" and follow the installation wizard
   - Note the installation path (usually: `C:\Program Files\Java\jdk-17`)

3. **Set JAVA_HOME Environment Variable:**
   - Right-click "This PC" → Properties
   - Click "Advanced system settings"
   - Click "Environment Variables"
   - Under "System Variables", click "New"
   - Variable name: `JAVA_HOME`
   - Variable value: `C:\Program Files\Java\jdk-17` (your JDK path)
   - Click OK

4. **Add Java to PATH:**
   - In Environment Variables, find "Path" under System Variables
   - Click "Edit"
   - Click "New"
   - Add: `%JAVA_HOME%\bin`
   - Click OK

5. **Verify Installation:**
   ```powershell
   java -version
   javac -version
   ```
   Should show version information.

---

### 1.2 Install MySQL Server

1. **Download MySQL:**
   - Go to: https://dev.mysql.com/downloads/installer/
   - Download MySQL Installer for Windows
   - Choose "mysql-installer-community" (larger file)

2. **Install MySQL:**
   - Run the installer
   - Choose "Developer Default" setup type
   - Click "Next" and "Execute" to install components
   
3. **Configure MySQL Server:**
   - **Config Type:** Development Computer
   - **Port:** 3306 (default)
   - **Authentication Method:** Use Strong Password Encryption
   - **Root Password:** Set a password (remember this!)
     - Example: `root` (for learning purposes)
   - Click "Next" and "Execute"
   - Click "Finish"

4. **Verify MySQL Installation:**
   ```powershell
   mysql --version
   ```

5. **Start MySQL Service:**
   ```powershell
   net start MySQL80
   ```
   (Service name might be MySQL80, MySQL57, etc.)

---

### 1.3 Install Apache Tomcat (for Web Application)

1. **Download Tomcat:**
   - Go to: https://tomcat.apache.org/download-90.cgi
   - Under "Binary Distributions" → "Core"
   - Download "64-bit Windows zip"
   - Example: `apache-tomcat-9.0.xx-windows-x64.zip`

2. **Extract Tomcat:**
   - Extract the zip file to: `C:\apache-tomcat-9.0.xx`
   - Rename folder to `C:\tomcat9` (for simplicity)

3. **Set CATALINA_HOME (Optional but recommended):**
   - Environment Variables → System Variables → New
   - Variable name: `CATALINA_HOME`
   - Variable value: `C:\tomcat9`

4. **Test Tomcat:**
   ```powershell
   cd C:\tomcat9\bin
   .\startup.bat
   ```
   - Open browser: http://localhost:8080
   - You should see Tomcat welcome page
   - To stop: Run `shutdown.bat`

---

### 1.4 Install Java IDE (Choose ONE)

**Option A: Apache NetBeans (RECOMMENDED - Easier for beginners)**

1. **Download NetBeans:**
   - Go to: https://netbeans.apache.org/download/index.html
   - Download Apache NetBeans 17 or later (Latest LTS version)
   - Choose Binary zip or Installer for Windows

2. **Install NetBeans:**
   - Run the installer or extract the ZIP file
   - Launch NetBeans (run `bin\netbeans64.exe`)
   - It will auto-detect your JDK
   - Choose a workspace folder

3. **Why NetBeans?**
   - ✅ Built-in Database Explorer
   - ✅ Integrated Tomcat Management
   - ✅ One-click Web Deployment
   - ✅ Easier for beginners
   - ✅ No additional plugins needed

**Option B: Eclipse IDE**

1. **Download Eclipse:**
   - Go to: https://www.eclipse.org/downloads/
   - Download "Eclipse IDE for Enterprise Java and Web Developers"

2. **Install Eclipse:**
   - Run the installer
   - Choose "Eclipse IDE for Enterprise Java and Web Developers"
   - Select installation folder
   - Click "Install"
   - Launch Eclipse and choose a workspace (e.g., `D:\AJT\workspace`)

**Option C: IntelliJ IDEA (Alternative)**
   - Download Community Edition from: https://www.jetbrains.com/idea/download/
   - Run installer and follow wizard

**Note:** The rest of this guide shows steps for both **NetBeans** and **Eclipse**. Choose the sections that match your IDE.

---

### 1.5 Download MySQL Connector/J

1. **Download JDBC Driver:**
   - Go to: https://dev.mysql.com/downloads/connector/j/
   - Select "Platform Independent"
   - Download ZIP Archive
   - Example: `mysql-connector-j-8.2.0.zip`

2. **Extract the JAR file:**
   - Extract the zip file
   - Find `mysql-connector-j-8.2.0.jar` (or similar)
   - Copy this JAR file to:
     ```
     d:\AJT\LibraryManagementSystem\lib\mysql-connector-j-8.2.0.jar
     ```
   - Create `lib` folder if it doesn't exist

---

## STEP 2: Setup Database

### 2.1 Start MySQL Service

```powershell
# Start MySQL
net start MySQL80

# Or check if already running
sc query MySQL80
```

### 2.2 Login to MySQL

```powershell
mysql -u root -p
```
Enter your root password when prompted.

### 2.3 Create Database and Tables

**Option A: Using Command Line**

```sql
-- Create database
CREATE DATABASE library_db;

-- Use the database
USE library_db;

-- Copy and paste the entire content from schema.sql file
-- Or run the file directly:
```

```powershell
# Exit MySQL first (type 'exit')
# Then run:
mysql -u root -p library_db < d:\AJT\LibraryManagementSystem\database\schema.sql
```

**Option B: Using MySQL Workbench (GUI)**

1. Open MySQL Workbench
2. Connect to localhost (root user)
3. Click "File" → "Open SQL Script"
4. Navigate to: `d:\AJT\LibraryManagementSystem\database\schema.sql`
5. Click "Execute" (⚡ lightning icon)

### 2.4 Verify Database Creation

```sql
-- Login to MySQL
mysql -u root -p

-- Check database
SHOW DATABASES;

-- Use library_db
USE library_db;

-- Check tables
SHOW TABLES;

-- Should show: books, users, transactions

-- Check sample data
SELECT * FROM users;
SELECT * FROM books;

-- You should see default admin user and 5 sample books
```

---

## STEP 3: Configure Project

### 3.1 Update Database Configuration

1. Open file: `d:\AJT\LibraryManagementSystem\src\db.properties`

2. Update with YOUR MySQL credentials:
   ```properties
   db.url=jdbc:mysql://localhost:3306/library_db
   db.username=root
   db.password=YOUR_MYSQL_PASSWORD
   db.driver=com.mysql.cj.jdbc.Driver
   ```

3. Replace `YOUR_MYSQL_PASSWORD` with your actual MySQL root password

4. Save the file

---

## STEP 4: Setup Project in IDE

### **Option A: Using Apache NetBeans**

#### 4.1 Import Project in NetBeans

1. **Open NetBeans**
   - Launch Apache NetBeans IDE

2. **Import Project:**
   - File → New Project
   - Categories: Java with Ant → Java Project with Existing Sources
   - Click "Next"
   - Project Name: `LibraryManagementSystem`
   - Project Folder: `D:\AJT\LibraryManagementSystem`
   - Click "Next"
   - Click "Add Folder" next to "Source Package Folders"
   - Browse to: `D:\AJT\LibraryManagementSystem\src`
   - Click "Open" → Click "Finish"

#### 4.2 Add MySQL Connector to Libraries

1. **Right-click on project name** → Properties
2. **Click "Libraries"** in left panel
3. **Click "Add JAR/Folder"** (or + button)
4. **Navigate to:** `D:\AJT\LibraryManagementSystem\lib\`
5. **Select:** `mysql-connector-j-8.2.0.jar`
6. **Click "Open"**
7. **Click "OK"**

#### 4.3 Configure Tomcat Server in NetBeans

1. **Tools → Servers**
2. **Click "Add Server"**
3. **Select:** "Apache Tomcat or TomEE"
4. **Click "Next"**
5. **Server Location:** Browse to `C:\tomcat9`
6. **Server Name:** Apache Tomcat 9
7. **Click "Next" → Click "Finish"**

---

### **Option B: Using Eclipse**

#### 4.1 Import Project in Eclipse

1. **Open Eclipse**
   - Launch Eclipse IDE

2. **Import Project:**
   - File → Import
   - General → Existing Projects into Workspace
   - Click "Next"
   - Browse to: `d:\AJT\LibraryManagementSystem`
   - Select "LibraryManagementSystem"
   - Click "Finish"

#### 4.2 Add MySQL Connector to Build Path

1. **Right-click on project** → Build Path → Configure Build Path

2. **Click "Add External JARs"**
   - Navigate to: `d:\AJT\LibraryManagementSystem\lib\`
   - Select `mysql-connector-j-8.2.0.jar`
   - Click "Open"
   - Click "Apply and Close"

#### 4.3 Set Java Compliance Level

1. Right-click project → Properties
2. Java Compiler
3. Set "Compiler compliance level" to 1.8 or higher
4. Click "Apply and Close"

---

## STEP 5: Run Desktop Application (Swing)

### **Using NetBeans:**

#### 5.1 Build and Run

1. **Build Project:**
   - Right-click project → Clean and Build (or press Shift+F11)

2. **Navigate to Main Class:**
   - In Projects view, expand:
   - Source Packages → com.library.gui → LibraryManagementGUI.java

3. **Run the Application:**
   - Right-click on `LibraryManagementGUI.java`
   - Select "Run File" (or press Shift+F6)

4. **Set as Main Class (Optional):**
   - Right-click project → Properties → Run
   - Main Class: Click "Browse"
   - Select: `com.library.gui.LibraryManagementGUI`
   - Click "OK"
   - Now you can press **F6** to run directly

5. **Login Dialog appears:**
   - Username: `admin`
   - Password: `admin123`
   - Click "Login"

---

### **Using Eclipse:**

#### 5.1 Run from Eclipse

1. **Navigate to:**
   ```
   src → com.library.gui → LibraryManagementGUI.java
   ```

2. **Right-click on file** → Run As → Java Application

3. **Login Dialog should appear:**
   - Username: `admin`
   - Password: `admin123`
   - Click "Login"

4. **You should see the main application window** with:
   - Dashboard tab
   - Books tab
   - Users tab
   - Transactions tab

---

### 5.2 Test Desktop Application (Same for Both IDEs)

**Test Book Management:**
1. Click "Books" tab
2. Click "Add Book" button
3. Fill in book details:
   - Title: `Test Book`
   - Author: `Test Author`
   - ISBN: `123-456-789`
   - Publisher: `Test Publisher`
   - Year: `2024`
   - Category: `Test`
   - Quantity: `5`
4. Click "Save"
5. Book should appear in the table

**Test Search:**
1. In Books tab, enter "Java" in search field
2. Click "Search"
3. Should show Java-related books

**Test Transaction:**
1. Click "Transactions" tab
2. Click "Issue Book"
3. Enter Book ID: `1` (from books table)
4. Enter User ID: `1` (admin user)
5. Days: `14`
6. Click "Issue"
7. Transaction should be created

### 5.3 Troubleshooting Desktop App (Both IDEs)

**If you get "ClassNotFoundException":**
- **NetBeans:** Make sure MySQL Connector JAR is in Libraries folder
- **Eclipse:** Make sure MySQL Connector JAR is added to build path
- Clean and rebuild project
  - NetBeans: Right-click project → Clean and Build
  - Eclipse: Project → Clean

**If you get "SQLException":**
- Check MySQL service is running: `sc query MySQL80`
- Verify database credentials in db.properties
- Ensure library_db database exists
- Test connection: `mysql -u root -p library_db`

**If application doesn't start:**
- Check Java version: `java -version` (should be 8+)
- **NetBeans:** Check Output window for errors
- **Eclipse:** Check Problems view for compilation errors
- Verify main class is set correctly

---

## STEP 6: Setup Web Application (Servlets & JSP)

### **Option A: Using NetBeans (EASIER)**

#### 6.1 Add Tomcat Server (if not already done)

Already covered in Step 4.3 above. Tomcat should be visible in Services window (Ctrl+5).

#### 6.2 Configure Project Properties

1. **Right-click project** → Properties

2. **Build → Packaging:**
   - Check "Build WAR"
   - WAR name: `LibraryManagementSystem.war`

3. **Run:**
   - Server: Select "Apache Tomcat"
   - Context Path: `/LibraryManagementSystem`

4. **Click "OK"**

#### 6.3 Add Servlet/JSP Libraries

1. **Right-click project** → Properties → Libraries
2. **Click "Add Library"**
3. **Select:** "Servlet and JSP API" (if available)
4. Or manually add from Tomcat:
   - Click "Add JAR/Folder"
   - Browse to: `C:\tomcat9\lib\`
   - Add: `servlet-api.jar` and `jsp-api.jar`

#### 6.4 Deploy and Run (NetBeans - One Click!)

1. **Right-click project** → Run (or press F6)
2. NetBeans will automatically:
   - Build the project
   - Start Tomcat
   - Deploy your application
   - Open browser with your app

3. **Access the application:**
   ```
   http://localhost:8080/LibraryManagementSystem/login.jsp
   ```

---

### **Option B: Using Eclipse**

#### 6.1 Configure Tomcat in Eclipse

1. **Open Server View:**
   - Window → Show View → Servers
   - If "Servers" not visible, go to Window → Show View → Other → Server → Servers

2. **Add Tomcat Server:**
   - Click link "No servers are available. Click this link to create a new server..."
   - Or right-click in Servers view → New → Server

3. **Configure Server:**
   - Select "Apache" → "Tomcat v9.0 Server"
   - Click "Next"
   - Browse to Tomcat installation: `C:\tomcat9`
   - Click "Finish"

### 6.2 Create Dynamic Web Project (if not already configured)

Since your project is already created, we need to configure it as a web project:

1. **Right-click project** → Properties

2. **Project Facets:**
   - Check "Dynamic Web Module" (version 4.0)
   - Check "Java" (version 1.8 or higher)
   - Click "Apply"

3. **Configure Web Module:**
   - Content directory: `web`
   - Click "OK"

### 6.3 Configure Deployment Assembly

1. **Right-click project** → Properties → Deployment Assembly

2. **Add entries if not present:**
   - /src → WEB-INF/classes
   - /web → /
   - /lib → WEB-INF/lib

3. **Click "Apply and Close"**

### 6.4 Add Project to Tomcat

1. **Right-click on Tomcat server** in Servers view
2. **Select "Add and Remove..."**
3. **Select your project** from "Available" list
4. **Click "Add >"**
5. **Click "Finish"**

### 6.6 Deploy and Run Web Application (Eclipse)

1. **Right-click on Tomcat server** → Start

2. **Wait for server to start** (check Console view)

3. **Open Browser:**
   ```
   http://localhost:8080/LibraryManagementSystem/login.jsp
   ```

4. **Login:**
   - Username: `admin`
   - Password: `admin123`
   - Click "Login"

5. **You should see the Dashboard page**

---

### 6.7 Test Web Application (Same for Both IDEs)

**Test Book Listing:**
1. Click "Books" in navigation
2. Should show list of all books

**Test Add Book:**
1. Click "Add New Book" button
2. Fill in form
3. Click "Add Book"
4. Should redirect to books list with new book

**Test Transactions:**
1. Click "Transactions" in navigation
2. Click "Issue Book"
3. Enter Book ID and User ID
4. Click "Issue Book"
5. Transaction should be created

### 6.8 Troubleshooting Web App

**If you get HTTP 404:**
- **NetBeans:** Check Output window for deployment status
- **Eclipse:** Check Tomcat is running (green arrow in Servers view)
- Verify project is deployed
  - **NetBeans:** Services → Servers → Tomcat → Applications
  - **Eclipse:** Should show "Synchronized" or "Published"
- Try: Clean Tomcat work directory and redeploy
  - **NetBeans:** Right-click Tomcat → Remove All, then Run project again
  - **Eclipse:** Right-click server → Clean... → Clean Tomcat work directory
- Restart server

**If you get HTTP 500:**
- **Both IDEs:** Check Console/Output for error messages
- Verify MySQL is running: `sc query MySQL80`
- Check db.properties is correctly placed:
  - Should be in WEB-INF/classes/ after build
- Verify all servlets compiled without errors

**If JSP doesn't load:**
- Verify JSP files are in `web` folder (not src/)
- Check web.xml configuration exists
- Rebuild project
  - **NetBeans:** Shift+F11 (Clean and Build)
  - **Eclipse:** Project → Clean

**If Servlet not found:**
- Check @WebServlet annotations in servlet classes
- Verify servlets are compiled (should be in WEB-INF/classes/)
- **NetBeans:** Check if WAR file contains classes
- **Eclipse:** Check Deployment Assembly includes /src

**NetBeans Specific:**
- Check Services → Servers → Tomcat is running
- View server log: Right-click Tomcat → View Server Log
- Undeploy and redeploy: Right-click project → Clean and Build → Run

**Eclipse Specific:**
- Check Servers view shows Tomcat status
- View console for Tomcat logs
- Try: Remove from server, Clean, Add back, Publish

---

## STEP 7: Verify Everything Works

### 7.1 Desktop Application Checklist

- [ ] Application launches
- [ ] Login works
- [ ] Dashboard shows statistics
- [ ] Can view books list
- [ ] Can add new book
- [ ] Can edit book
- [ ] Can delete book
- [ ] Can search books
- [ ] Can view users
- [ ] Can add user
- [ ] Can view transactions
- [ ] Can issue book
- [ ] Can return book
- [ ] Fine calculation works

### 7.2 Web Application Checklist

- [ ] Can access login page
- [ ] Login works
- [ ] Dashboard loads
- [ ] Books page shows list
- [ ] Can add book via web
- [ ] Users page works
- [ ] Can add user via web
- [ ] Transactions page works
- [ ] Can issue book via web
- [ ] Navigation menu works
- [ ] Logout works
- [ ] Error page works (try invalid URL)

---

## STEP 8: Common Issues and Solutions

### Issue 1: "Unable to find db.properties"

**Solution:**
```powershell
# Make sure db.properties is in src folder
# Path should be: d:\AJT\LibraryManagementSystem\src\db.properties
```

### Issue 2: "Access denied for user 'root'@'localhost'"

**Solution:**
1. Check MySQL password in db.properties
2. Try connecting via MySQL command line:
   ```powershell
   mysql -u root -p
   ```
3. Reset MySQL password if needed

### Issue 3: "Communications link failure"

**Solution:**
```powershell
# Start MySQL service
net start MySQL80

# Check if MySQL is running
sc query MySQL80
```

### Issue 4: Tomcat won't start

**Solution:**
1. Check if port 8080 is in use:
   ```powershell
   netstat -ano | findstr :8080
   ```
2. Change Tomcat port if needed:
   - Edit: `C:\tomcat9\conf\server.xml`
   - Change `<Connector port="8080"` to another port

### Issue 5: "ClassNotFoundException: com.mysql.cj.jdbc.Driver"

**Solution:**
- Ensure MySQL Connector JAR is in:
  - Desktop: Eclipse build path
  - Web: `web/WEB-INF/lib/` folder

---

## STEP 9: Alternative - Run from Command Line

### 9.1 Compile Project

```powershell
# Navigate to project directory
cd d:\AJT\LibraryManagementSystem

# Create bin directory
mkdir bin

# Compile all Java files
javac -d bin -cp "lib\mysql-connector-j-8.2.0.jar;src" src\com\library\model\*.java src\com\library\util\*.java src\com\library\dao\*.java src\com\library\gui\*.java
```

### 9.2 Copy Resources

```powershell
# Copy db.properties to bin folder
copy src\db.properties bin\
```

### 9.3 Run Desktop Application

```powershell
java -cp "bin;lib\mysql-connector-j-8.2.0.jar" com.library.gui.LibraryManagementGUI
```

---

## 📊 Quick IDE Comparison

| Feature | NetBeans | Eclipse |
|---------|----------|---------|
| **Ease of Use** | ⭐⭐⭐⭐⭐ Easiest | ⭐⭐⭐⭐ Easy |
| **Tomcat Integration** | Built-in, one-click | Requires configuration |
| **Database Explorer** | ✅ Built-in | ❌ Needs plugin |
| **Web Deployment** | One-click (F6) | Manual steps |
| **Learning Curve** | Gentler | Steeper |
| **Community** | Good | Excellent |
| **Enterprise Features** | Very Good | Excellent |

**Recommendation:** 
- **Beginners:** Use NetBeans (easier setup)
- **Advanced:** Either works great
- **This Project:** NetBeans recommended for simplicity

---

## 🎯 Quick Commands by IDE

### NetBeans Shortcuts
- **F6** - Run project
- **Shift+F6** - Run current file
- **F11** - Build project
- **Shift+F11** - Clean and Build
- **Ctrl+5** - Services window
- **Alt+Shift+F** - Format code

### Eclipse Shortcuts
- **Ctrl+F11** - Run project
- **F11** - Debug
- **Ctrl+B** - Build project
- **Alt+Shift+X, J** - Run as Java Application
- **Ctrl+Shift+F** - Format code
- **Ctrl+Shift+O** - Organize imports

---

## STEP 10: Quick Reference

### Start MySQL
```powershell
net start MySQL80
```

### Stop MySQL
```powershell
net stop MySQL80
```

### Login to MySQL
```powershell
mysql -u root -p
```

### Start Tomcat (from IDE)

**NetBeans:**
- Services (Ctrl+5) → Servers → Right-click Tomcat → Start

**Eclipse:**
- Servers view → Right-click Tomcat → Start

### Start Tomcat (Command Line)
```powershell
cd C:\tomcat9\bin
.\startup.bat
```

### Stop Tomcat
```powershell
cd C:\tomcat9\bin
.\shutdown.bat
```

### Default Credentials
- Username: `admin`
- Password: `admin123`

### Important URLs
- Web App: http://localhost:8080/LibraryManagementSystem/login.jsp
- Tomcat Manager: http://localhost:8080/manager/html

---

## 🎉 Congratulations!

If you've followed all steps, you should now have:
- ✅ MySQL database running with library_db
- ✅ Desktop application (Swing) working
- ✅ Web application (Servlets & JSP) running on Tomcat
- ✅ Both interfaces connected to same database

## 📞 Need Help?

### Check Error Logs

**NetBeans:**
1. Output window (bottom panel)
2. Services → Servers → Tomcat → View Server Log
3. Build output shows compilation errors

**Eclipse:**
1. Console view for runtime errors
2. Problems view for compilation errors
3. Tomcat logs: `C:\tomcat9\logs\catalina.out`

### Common Checks
1. Verify MySQL is running: `sc query MySQL80`
2. Check db.properties has correct credentials
3. Ensure MySQL Connector JAR is in Libraries/Build Path
4. Verify Tomcat server is running (green indicator)

### Additional Resources
- **Detailed NetBeans Guide:** See `NETBEANS_SETUP.md`
- **Project Overview:** See `PROJECT_OVERVIEW.md`
- **Quick Start:** See `GETTING_STARTED.md`

---

**Project Location:** `d:\AJT\LibraryManagementSystem\`
**Database:** `library_db` on MySQL (localhost:3306)
**Web URL:** http://localhost:8080/LibraryManagementSystem/

Happy Coding! 🚀
