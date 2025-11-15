<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.library.model.Book" %>
<%@ page import="com.library.model.User" %>
<%
    User user = (User) session.getAttribute("user");
    if(user == null) {
        response.sendRedirect("login.jsp");
        return;
    }
    
    List<Book> books = (List<Book>) request.getAttribute("books");
    String keyword = (String) request.getAttribute("keyword");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Books - Library Management System</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <jsp:include page="header.jsp" />
    
    <div class="container">
        <h2>Books Management</h2>
        
        <div class="toolbar">
            <a href="addBook.jsp" class="btn btn-primary">Add New Book</a>
            
            <form action="BookServlet" method="get" class="search-form">
                <input type="hidden" name="action" value="search">
                <input type="text" name="keyword" placeholder="Search books..." 
                       value="<%= keyword != null ? keyword : "" %>">
                <button type="submit">Search</button>
            </form>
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
                    <th>Title</th>
                    <th>Author</th>
                    <th>ISBN</th>
                    <th>Category</th>
                    <th>Available</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <% 
                if(books != null && !books.isEmpty()) {
                    for(Book book : books) { 
                %>
                    <tr>
                        <td><%= book.getBookId() %></td>
                        <td><%= book.getTitle() %></td>
                        <td><%= book.getAuthor() %></td>
                        <td><%= book.getIsbn() %></td>
                        <td><%= book.getCategory() %></td>
                        <td><%= book.getAvailableQuantity() %> / <%= book.getQuantity() %></td>
                        <td>
                            <a href="BookServlet?action=view&id=<%= book.getBookId() %>">View</a>
                            <a href="BookServlet?action=edit&id=<%= book.getBookId() %>">Edit</a>
                            <a href="BookServlet?action=delete&id=<%= book.getBookId() %>" 
                               onclick="return confirm('Are you sure?')">Delete</a>
                        </td>
                    </tr>
                <% 
                    }
                } else {
                %>
                    <tr>
                        <td colspan="7" style="text-align: center;">No books found</td>
                    </tr>
                <% } %>
            </tbody>
        </table>
    </div>
    
    <jsp:include page="footer.jsp" />
</body>
</html>
