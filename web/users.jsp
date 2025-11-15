<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.library.model.User" %>
<%
    User currentUser = (User) session.getAttribute("user");
    if(currentUser == null) {
        response.sendRedirect("login.jsp");
        return;
    }
    
    List<User> users = (List<User>) request.getAttribute("users");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Users - Library Management System</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <jsp:include page="header.jsp" />
    
    <div class="container">
        <h2>Users Management</h2>
        
        <div class="toolbar">
            <a href="addUser.jsp" class="btn btn-primary">Add New User</a>
        </div>
        
        <% if(request.getAttribute("message") != null) { %>
            <div class="success"><%= request.getAttribute("message") %></div>
        <% } %>
        
        <% if(request.getAttribute("error") != null) { %>
            <div class="error"><%= request.getAttribute("error") %></div>
        <% } %>
        
        <table class="data-table">
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Username</th>
                    <th>Full Name</th>
                    <th>Email</th>
                    <th>Phone</th>
                    <th>Type</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <% 
                if(users != null && !users.isEmpty()) {
                    for(User u : users) { 
                %>
                    <tr>
                        <td><%= u.getUserId() %></td>
                        <td><%= u.getUsername() %></td>
                        <td><%= u.getFullName() %></td>
                        <td><%= u.getEmail() %></td>
                        <td><%= u.getPhone() %></td>
                        <td><%= u.getUserType() %></td>
                        <td>
                            <a href="UserServlet?action=view&id=<%= u.getUserId() %>">View</a>
                            <a href="UserServlet?action=edit&id=<%= u.getUserId() %>">Edit</a>
                            <a href="UserServlet?action=delete&id=<%= u.getUserId() %>" 
                               onclick="return confirm('Are you sure?')">Delete</a>
                        </td>
                    </tr>
                <% 
                    }
                } else {
                %>
                    <tr>
                        <td colspan="7" style="text-align: center;">No users found</td>
                    </tr>
                <% } %>
            </tbody>
        </table>
    </div>
    
    <jsp:include page="footer.jsp" />
</body>
</html>
