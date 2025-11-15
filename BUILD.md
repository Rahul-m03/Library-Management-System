# Build and Run Instructions

## Quick Start Guide

### Option 1: Using Eclipse IDE

1. **Import Project**
   - File → Import → Existing Projects into Workspace
   - Select LibraryManagementSystem folder

2. **Add Libraries**
   - Right-click project → Build Path → Configure Build Path
   - Add External JARs → Select MySQL Connector JAR

3. **Setup Database**
   - Run MySQL Server
   - Execute schema.sql file

4. **Run Desktop App**
   - Right-click LibraryManagementGUI.java → Run As → Java Application

5. **Run Web App**
   - Add Tomcat Server to Eclipse
   - Right-click project → Run As → Run on Server

### Option 2: Using Command Line

#### Compile Java Files
```bash
# Windows
javac -d bin -cp "lib/*" src/com/library/**/*.java

# Linux/Mac
javac -d bin -cp "lib/*" src/com/library/**/*.java
```

#### Run Desktop Application
```bash
# Windows
java -cp "bin;lib/*;src" com.library.gui.LibraryManagementGUI

# Linux/Mac
java -cp "bin:lib/*:src" com.library.gui.LibraryManagementGUI
```

#### Deploy Web Application
```bash
# Create WAR file structure
mkdir -p LibraryMS/WEB-INF/{classes,lib}
cp -r web/* LibraryMS/
cp -r bin/com LibraryMS/WEB-INF/classes/
cp lib/*.jar LibraryMS/WEB-INF/lib/
cp src/db.properties LibraryMS/WEB-INF/classes/

# Copy to Tomcat
cp -r LibraryMS /path/to/tomcat/webapps/
```

### Required Libraries

1. **MySQL Connector/J**
   - Download: https://dev.mysql.com/downloads/connector/j/
   - Version: 8.0 or higher
   - Place in: lib/mysql-connector-java.jar

2. **Servlet API** (Provided by Tomcat)
   - javax.servlet-api
   - javax.servlet.jsp-api

### Directory Structure for Deployment
```
LibraryManagementSystem/
├── lib/
│   └── mysql-connector-java-8.0.x.jar
├── bin/                    (compiled classes)
├── src/                    (source code)
├── web/                    (web resources)
└── database/               (SQL scripts)
```

## Testing Checklist

- [ ] Database connection successful
- [ ] Desktop app launches
- [ ] Login works (admin/admin123)
- [ ] Books CRUD operations work
- [ ] Users CRUD operations work
- [ ] Book issue/return works
- [ ] Fine calculation accurate
- [ ] Web app accessible at http://localhost:8080/LibraryMS

## Technologies Demonstrated

✅ JDBC - Database connectivity and operations
✅ Swing - Desktop GUI application
✅ Servlets - HTTP request handling
✅ JSP - Dynamic web pages
✅ MVC Pattern - Separation of concerns
✅ DAO Pattern - Data access abstraction
