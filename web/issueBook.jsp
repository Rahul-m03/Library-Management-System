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
    <title>Issue Book - Library Management System</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <jsp:include page="header.jsp" />
    
    <div class="container">
        <h2>Issue Book</h2>
        
        <form action="TransactionServlet" method="post" class="form">
            <input type="hidden" name="action" value="issue">
            
            <div class="form-group">
                <label>Book ID:</label>
                <input type="number" name="bookId" required>
                <small>Enter the ID of the book to issue</small>
            </div>
            
            <div class="form-group">
                <label>User ID:</label>
                <input type="number" name="userId" required>
                <small>Enter the ID of the user</small>
            </div>
            
            <div class="form-group">
                <label>Number of Days:</label>
                <input type="number" name="days" value="14" required>
                <small>Default is 14 days</small>
            </div>
            
            <div class="form-actions">
                <button type="submit" class="btn btn-primary">Issue Book</button>
                <a href="TransactionServlet" class="btn btn-secondary">Cancel</a>
            </div>
        </form>
    </div>
    
    <jsp:include page="footer.jsp" />
</body>
</html>
