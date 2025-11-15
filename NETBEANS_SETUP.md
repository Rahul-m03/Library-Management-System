# 📖 Setup Guide for Apache NetBeans IDE
## Library Management System

This guide is for setting up the project using **Apache NetBeans** instead of Eclipse.

---

## STEP 1: Install Apache NetBeans

### 1.1 Download NetBeans

1. **Go to:** https://netbeans.apache.org/download/index.html
2. **Download:** Apache NetBeans 17 or later (Latest LTS version)
3. **Choose:** Binary zip for Windows or Installer

### 1.2 Install NetBeans

**Option A: Using Installer**
1. Run the downloaded installer
2. Follow the installation wizard
3. Select installation directory (e.g., `C:\Program Files\NetBeans`)
4. Click "Install"

**Option B: Using ZIP File**
1. Extract the zip file to a folder (e.g., `C:\netbeans`)
2. Run `bin\netbeans64.exe` to start NetBeans

### 1.3 Configure NetBeans for First Use

1. Launch NetBeans
2. It will automatically detect JDK
3. If not, go to: Tools → Java Platforms → Add Platform
4. Browse to your JDK installation folder

---

## STEP 2: Install Other Required Software

Follow **STEP 1** from the main SETUP_GUIDE.md for:
- ✅ JDK 8+ installation
- ✅ MySQL Server installation  
- ✅ Apache Tomcat installation
- ✅ MySQL Connector/J download

---

## STEP 3: Setup Database

Follow **STEP 2** from the main SETUP_GUIDE.md:

```powershell
# Start MySQL
net start MySQL80

# Create database
mysql -u root -p library_db < d:\AJT\LibraryManagementSystem\database\schema.sql
```

Update `src/db.properties` with your MySQL password.

---

## STEP 4: Import Project into NetBeans

### 4.1 Create Java Project from Existing Sources

1. **Open NetBeans**

2. **File → New Project**

3. **Categories:** Java with Ant → Java Project with Existing Sources
   - Click "Next"

4. **Project Configuration:**
   - Project Name: `LibraryManagementSystem`
   - Project Folder: `D:\AJT\LibraryManagementSystem`
   - Click "Next"

5. **Existing Sources:**
   - Click "Add Folder" next to "Source Package Folders"
   - Browse to: `D:\AJT\LibraryManagementSystem\src`
   - Click "Open"
   - Click "Finish"

### 4.2 Alternative: Open Existing Project

If the project structure is already compatible:

1. **File → Open Project**
2. **Browse to:** `D:\AJT\LibraryManagementSystem`
3. **Select the folder** and click "Open Project"

---

## STEP 5: Add MySQL Connector to Project

### 5.1 Add JAR to Libraries

1. **In Projects view**, right-click on project name
2. **Select "Properties"**
3. **Click "Libraries"** in left panel
4. **Click "Add JAR/Folder"** (or + button)
5. **Browse to:** `D:\AJT\LibraryManagementSystem\lib\mysql-connector-j-8.2.0.jar`
6. **Click "Open"**
7. **Click "OK"**

### 5.2 Verify Library Added

- Expand "Libraries" folder in project tree
- You should see `mysql-connector-j-8.2.0.jar`

---

## STEP 6: Run Desktop Application (Swing)

### 6.1 Build the Project

1. **Right-click on project** → Clean and Build
2. Wait for build to complete (check Output window)

### 6.2 Run the Desktop Application

1. **Navigate to:**
   - In Projects view, expand:
   - Source Packages → com.library.gui → LibraryManagementGUI.java

2. **Right-click on LibraryManagementGUI.java**
3. **Select "Run File"** (or press Shift+F6)

4. **Login Dialog appears:**
   - Username: `admin`
   - Password: `admin123`
   - Click "Login"

### 6.3 Set as Main Class (Optional)

To run directly with F6:

1. **Right-click project** → Properties
2. **Click "Run"**
3. **Main Class:** Click "Browse"
4. **Select:** `com.library.gui.LibraryManagementGUI`
5. **Click "OK"**

Now you can press **F6** to run the application anytime.

---

## STEP 7: Setup Web Application for Tomcat

### 7.1 Configure Project as Web Application

1. **Right-click on project** → Properties

2. **Add Web Framework:**
   - In left panel, look for "Frameworks"
   - If not available, close Properties

3. **Create Web Module Manually:**
   - Your `web` folder already contains JSP files
   - We need to configure it properly

### 7.2 Alternative: Create New Web Project Structure

**Option A: Convert to Web Application**

1. **File → New Project**
2. **Java Web → Web Application**
3. **Project Name:** `LibraryManagementSystemWeb`
4. **Project Location:** Choose a location
5. **Click "Next"**
6. **Server:** Add/Select Apache Tomcat
7. **Click "Finish"**

Then copy your files:
- Copy `src/com/library/**` to new project's `src` folder
- Copy `web/**` to new project's `web` folder
- Copy `lib/**` jars to new project's libraries

**Option B: Configure Existing Project (Recommended)**

1. Right-click project → Properties
2. Add Web framework if available
3. Configure web content folder as `web`

### 7.3 Add Tomcat Server to NetBeans

1. **Tools → Servers**

2. **Click "Add Server"**

3. **Choose Server:**
   - Select "Apache Tomcat or TomEE"
   - Click "Next"

4. **Server Location:**
   - Browse to: `C:\tomcat9`
   - Server Name: `Apache Tomcat 9`
   - Click "Next"

5. **Administrator Credentials (Optional):**
   - Leave blank for now
   - Click "Finish"

### 7.4 Add Web Libraries

1. **Right-click project** → Properties → Libraries

2. **Add the following JARs from Tomcat:**
   - Click "Add JAR/Folder"
   - Browse to `C:\tomcat9\lib\`
   - Add:
     - `servlet-api.jar`
     - `jsp-api.jar`
   - Click "OK"

---

## STEP 8: Configure Web Application Deployment

### 8.1 Create/Verify web.xml

Your `web/WEB-INF/web.xml` already exists. Verify it's correct.

### 8.2 Set Project Properties

1. **Right-click project** → Properties

2. **Build → Packaging:**
   - Check "Build WAR"
   - WAR name: `LibraryManagementSystem.war`

3. **Run:**
   - Server: Select "Apache Tomcat"
   - Context Path: `/LibraryManagementSystem`

4. **Click "OK"**

---

## STEP 9: Deploy and Run Web Application

### 9.1 Clean and Build

1. **Right-click project** → Clean and Build
2. Check Output window for successful build

### 9.2 Deploy to Tomcat

**Method 1: From NetBeans**

1. **Right-click on project**
2. **Select "Run"** (or press F6)
3. NetBeans will:
   - Start Tomcat automatically
   - Deploy your application
   - Open browser with your app

**Method 2: Manual Deployment**

1. **Build the project** (Right-click → Build)
2. **Find the WAR file:**
   - Location: `D:\AJT\LibraryManagementSystem\dist\LibraryManagementSystem.war`
3. **Copy WAR to Tomcat:**
   ```powershell
   copy D:\AJT\LibraryManagementSystem\dist\LibraryManagementSystem.war C:\tomcat9\webapps\
   ```
4. **Start Tomcat:**
   ```powershell
   cd C:\tomcat9\bin
   .\startup.bat
   ```

### 9.3 Access Web Application

1. **Open Browser**
2. **Navigate to:**
   ```
   http://localhost:8080/LibraryManagementSystem/login.jsp
   ```
3. **Login:**
   - Username: `admin`
   - Password: `admin123`

---

## STEP 10: NetBeans Specific Features

### 10.1 Database Explorer

NetBeans has built-in database viewer:

1. **Window → Services** (or Ctrl+5)
2. **Expand "Databases"**
3. **Right-click "Databases" → New Connection**
4. **Configure:**
   - Driver: MySQL (Connector/J driver)
   - Host: localhost
   - Port: 3306
   - Database: library_db
   - User: root
   - Password: your_password
5. **Click "OK"**

Now you can browse tables, run queries directly from NetBeans!

### 10.2 HTTP Server Monitor

1. **Window → HTTP Server Monitor**
2. View HTTP requests/responses
3. Debug servlets easily

### 10.3 Profiler

1. **Profile → Profile Project**
2. Monitor memory, CPU usage
3. Find performance bottlenecks

---

## STEP 11: Troubleshooting in NetBeans

### Issue 1: Cannot find main class

**Solution:**
1. Right-click project → Clean and Build
2. Right-click project → Properties → Run
3. Set Main Class manually

### Issue 2: MySQL Driver not found

**Solution:**
1. Make sure MySQL Connector JAR is in Libraries
2. Clean and Build project
3. Check if jar is in dist/lib/ folder after build

### Issue 3: Web application won't deploy

**Solution:**
1. Check Tomcat is added in Tools → Servers
2. Verify web.xml exists in WEB-INF/
3. Check Output window for error messages
4. Try: Right-click Tomcat → Remove All
5. Then deploy again

### Issue 4: JSP pages not found

**Solution:**
1. Verify JSP files are in `web/` folder (not src/)
2. Check context path in Properties → Run
3. Verify URL: `http://localhost:8080/LibraryManagementSystem/login.jsp`

### Issue 5: Port already in use

**Solution:**
```powershell
# Check what's using port 8080
netstat -ano | findstr :8080

# Change Tomcat port in NetBeans:
# Services → Servers → Right-click Tomcat → Properties
# Change HTTP Port to 8081 or 9090
```

---

## STEP 12: NetBeans Project Structure

After setup, your project in NetBeans should look like:

```
LibraryManagementSystem
├── Source Packages
│   └── com.library
│       ├── dao
│       │   ├── BookDAO.java
│       │   ├── UserDAO.java
│       │   └── TransactionDAO.java
│       ├── gui
│       │   └── LibraryManagementGUI.java
│       ├── model
│       │   ├── Book.java
│       │   ├── User.java
│       │   └── Transaction.java
│       ├── servlet
│       │   ├── BookServlet.java
│       │   ├── UserServlet.java
│       │   └── TransactionServlet.java
│       └── util
│           └── DatabaseConnection.java
├── Libraries
│   ├── JDK 1.8 (or higher)
│   └── mysql-connector-j-8.2.0.jar
├── Web Pages (if configured as web project)
│   ├── WEB-INF
│   │   └── web.xml
│   ├── css
│   │   └── style.css
│   └── *.jsp files
└── Resources
    └── db.properties
```

---

## STEP 13: Useful NetBeans Shortcuts

| Action | Shortcut |
|--------|----------|
| Run Project | F6 |
| Debug Project | Ctrl+F5 |
| Build Project | F11 |
| Clean & Build | Shift+F11 |
| Run File | Shift+F6 |
| Fix Imports | Ctrl+Shift+I |
| Format Code | Alt+Shift+F |
| Find | Ctrl+F |
| Navigate to File | Alt+Shift+O |
| Show Services | Ctrl+5 |

---

## STEP 14: Quick Commands Reference

### Start MySQL
```powershell
net start MySQL80
```

### Start Tomcat (from NetBeans)
- Right-click Tomcat in Services → Start

### Start Tomcat (Command Line)
```powershell
cd C:\tomcat9\bin
.\startup.bat
```

### Run Desktop App
- Press **F6** (or Right-click main class → Run File)

### Run Web App
- Right-click project → Run

### Access Web App
```
http://localhost:8080/LibraryManagementSystem/login.jsp
```

### Default Login
- Username: `admin`
- Password: `admin123`

---

## STEP 15: Build WAR File for Production

1. **Right-click project** → Clean and Build

2. **WAR file location:**
   ```
   D:\AJT\LibraryManagementSystem\dist\LibraryManagementSystem.war
   ```

3. **Deploy to any Tomcat server:**
   - Copy WAR to `TOMCAT_HOME/webapps/`
   - Restart Tomcat
   - Access application

---

## 🎯 Quick Setup Checklist for NetBeans

- [ ] Install JDK 8+
- [ ] Install MySQL Server
- [ ] Install Apache Tomcat 9.x
- [ ] Download MySQL Connector JAR
- [ ] Install Apache NetBeans
- [ ] Create database using schema.sql
- [ ] Update db.properties with password
- [ ] Import project into NetBeans
- [ ] Add MySQL Connector to Libraries
- [ ] Add Tomcat to NetBeans (Tools → Servers)
- [ ] Build project (F11)
- [ ] Run desktop app (F6 on main class)
- [ ] Deploy web app (Right-click → Run)
- [ ] Test both applications

---

## 🎉 Success!

You should now have:
- ✅ Project imported in NetBeans
- ✅ Desktop application running (Swing)
- ✅ Web application deployed on Tomcat
- ✅ Both connected to MySQL database

**NetBeans makes it even easier with:**
- Built-in database explorer
- Integrated Tomcat management
- One-click deployment
- Visual debugging tools

---

## 📞 Need Help?

Check these locations for errors:

1. **NetBeans Output Window** - Build errors
2. **NetBeans Services → Servers → Tomcat → View Server Log**
3. **Tomcat Logs:** `C:\tomcat9\logs\catalina.out`
4. **MySQL Status:** `sc query MySQL80`

---

**Happy Coding with NetBeans! 🚀**
