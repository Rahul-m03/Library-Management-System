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
    <title>Add Book - Library Management System</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <jsp:include page="header.jsp" />
    
    <div class="container">
        <h2>Add New Book</h2>
        
        <form action="BookServlet" method="post" class="form">
            <input type="hidden" name="action" value="add">
            
            <div class="form-group">
                <label>Title:</label>
                <input type="text" name="title" required>
            </div>
            
            <div class="form-group">
                <label>Author:</label>
                <input type="text" name="author" required>
            </div>
            
            <div class="form-group">
                <label>ISBN:</label>
                <input type="text" name="isbn" required>
            </div>
            
            <div class="form-group">
                <label>Publisher:</label>
                <input type="text" name="publisher">
            </div>
            
            <div class="form-group">
                <label>Publication Year:</label>
                <input type="number" name="year" required>
            </div>
            
            <div class="form-group">
                <label>Category:</label>
                <input type="text" name="category" required>
            </div>
            
            <div class="form-group">
                <label>Quantity:</label>
                <input type="number" name="quantity" required>
            </div>
            
            <div class="form-actions">
                <button type="submit" class="btn btn-primary">Add Book</button>
                <a href="BookServlet" class="btn btn-secondary">Cancel</a>
            </div>
        </form>
    </div>
    
    <jsp:include page="footer.jsp" />
</body>
</html>
