<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isErrorPage="true"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Error - Library Management System</title>
    <link rel="stylesheet" href="css/style.css">
    <style>
        .error-container {
            max-width: 600px;
            margin: 100px auto;
            padding: 2rem;
            background: white;
            border-radius: 8px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
            text-align: center;
        }
        .error-code {
            font-size: 4rem;
            color: #e74c3c;
            font-weight: bold;
        }
        .error-message {
            font-size: 1.2rem;
            color: #7f8c8d;
            margin: 1rem 0;
        }
    </style>
</head>
<body>
    <div class="error-container">
        <div class="error-code">
            <%= response.getStatus() %>
        </div>
        <h2>Oops! Something went wrong</h2>
        <p class="error-message">
            <% 
            if(exception != null) {
                out.println(exception.getMessage());
            } else {
                out.println("The page you are looking for might have been removed or is temporarily unavailable.");
            }
            %>
        </p>
        <a href="index.jsp" class="btn btn-primary">Go to Home</a>
        <a href="javascript:history.back()" class="btn btn-secondary">Go Back</a>
    </div>
</body>
</html>
