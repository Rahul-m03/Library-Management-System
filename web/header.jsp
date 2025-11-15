<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.library.model.User" %>
<%
    User user = (User) session.getAttribute("user");
%>
<header>
    <nav class="navbar">
        <div class="nav-brand">
            <h1>Library Management System</h1>
        </div>
        <div class="nav-menu">
            <a href="index.jsp">Home</a>
            <a href="BookServlet">Books</a>
            <a href="UserServlet">Users</a>
            <a href="TransactionServlet">Transactions</a>
            <% if(user != null) { %>
                <span class="user-info">Welcome, <%= user.getUsername() %></span>
                <a href="UserServlet?action=logout">Logout</a>
            <% } %>
        </div>
    </nav>
</header>
