<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.library.model.User" %>
<%
    User user = (User) session.getAttribute("user");
    if(user == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Dashboard - Library Management System</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <jsp:include page="header.jsp" />
    
    <div class="container">
        <h2>Welcome, <%= user.getFullName() %>!</h2>
        
        <div class="dashboard">
            <div class="card">
                <h3>Manage Books</h3>
                <p>Add, edit, view and search books in the library</p>
                <a href="BookServlet" class="btn">Go to Books</a>
            </div>
            
            <div class="card">
                <h3>Manage Users</h3>
                <p>Add, edit and manage library members</p>
                <a href="UserServlet" class="btn">Go to Users</a>
            </div>
            
            <div class="card">
                <h3>Transactions</h3>
                <p>Issue and return books, view transaction history</p>
                <a href="TransactionServlet" class="btn">Go to Transactions</a>
            </div>
            
            <div class="card">
                <h3>Reports</h3>
                <p>View overdue books and generate reports</p>
                <a href="TransactionServlet?action=overdue" class="btn">View Overdue</a>
            </div>
        </div>
    </div>
    
    <jsp:include page="footer.jsp" />
</body>
</html>
