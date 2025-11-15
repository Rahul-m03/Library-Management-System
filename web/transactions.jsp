<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.library.model.Transaction" %>
<%@ page import="com.library.model.User" %>
<%
    User user = (User) session.getAttribute("user");
    if(user == null) {
        response.sendRedirect("login.jsp");
        return;
    }
    
    List<Transaction> transactions = (List<Transaction>) request.getAttribute("transactions");
    String filter = (String) request.getAttribute("filter");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Transactions - Library Management System</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <jsp:include page="header.jsp" />
    
    <div class="container">
        <h2>Transaction Management <%= filter != null ? "(" + filter + ")" : "" %></h2>
        
        <div class="toolbar">
            <a href="issueBook.jsp" class="btn btn-primary">Issue Book</a>
            <a href="TransactionServlet?action=active" class="btn">Active Issues</a>
            <a href="TransactionServlet?action=overdue" class="btn btn-warning">Overdue</a>
            <a href="TransactionServlet" class="btn">All</a>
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
                    <th>Trans ID</th>
                    <th>Book</th>
                    <th>User</th>
                    <th>Issue Date</th>
                    <th>Due Date</th>
                    <th>Return Date</th>
                    <th>Status</th>
                    <th>Fine</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <% 
                if(transactions != null && !transactions.isEmpty()) {
                    for(Transaction trans : transactions) { 
                %>
                    <tr>
                        <td><%= trans.getTransactionId() %></td>
                        <td><%= trans.getBookTitle() %></td>
                        <td><%= trans.getUsername() %></td>
                        <td><%= trans.getIssueDate() %></td>
                        <td><%= trans.getDueDate() %></td>
                        <td><%= trans.getReturnDate() != null ? trans.getReturnDate() : "Not Returned" %></td>
                        <td><%= trans.getStatus() %></td>
                        <td>Rs. <%= trans.getFineAmount() %></td>
                        <td>
                            <% if(trans.getStatus().name().equals("ISSUED")) { %>
                                <a href="TransactionServlet?action=return&id=<%= trans.getTransactionId() %>">Return</a>
                            <% } %>
                        </td>
                    </tr>
                <% 
                    }
                } else {
                %>
                    <tr>
                        <td colspan="9" style="text-align: center;">No transactions found</td>
                    </tr>
                <% } %>
            </tbody>
        </table>
    </div>
    
    <jsp:include page="footer.jsp" />
</body>
</html>
