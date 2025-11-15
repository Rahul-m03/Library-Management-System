<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.library.model.User" %>
<%@ page import="com.library.model.User.UserType" %>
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
    <title>Add User - Library Management System</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <jsp:include page="header.jsp" />
    
    <div class="container">
        <h2>Add New User</h2>
        
        <form action="UserServlet" method="post" class="form">
            <input type="hidden" name="action" value="add">
            
            <div class="form-group">
                <label>Username:</label>
                <input type="text" name="username" required>
            </div>
            
            <div class="form-group">
                <label>Password:</label>
                <input type="password" name="password" required>
            </div>
            
            <div class="form-group">
                <label>Full Name:</label>
                <input type="text" name="fullName" required>
            </div>
            
            <div class="form-group">
                <label>Email:</label>
                <input type="email" name="email" required>
            </div>
            
            <div class="form-group">
                <label>Phone:</label>
                <input type="text" name="phone">
            </div>
            
            <div class="form-group">
                <label>Address:</label>
                <textarea name="address" rows="3"></textarea>
            </div>
            
            <div class="form-group">
                <label>User Type:</label>
                <select name="userType" required>
                    <% for(UserType type : UserType.values()) { %>
                        <option value="<%= type.name() %>"><%= type.name() %></option>
                    <% } %>
                </select>
            </div>
            
            <div class="form-actions">
                <button type="submit" class="btn btn-primary">Add User</button>
                <a href="UserServlet" class="btn btn-secondary">Cancel</a>
            </div>
        </form>
    </div>
    
    <jsp:include page="footer.jsp" />
</body>
</html>
