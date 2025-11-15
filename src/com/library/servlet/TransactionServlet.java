package com.library.servlet;

import com.library.dao.TransactionDAO;
import com.library.dao.BookDAO;
import com.library.model.Transaction;
import com.library.model.Transaction.TransactionStatus;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

/**
 * Servlet for handling Transaction-related operations
 * Demonstrates Servlet technology in Library Management System
 */
@WebServlet("/TransactionServlet")
public class TransactionServlet extends HttpServlet {
    private TransactionDAO transactionDAO;
    private BookDAO bookDAO;
    
    @Override
    public void init() throws ServletException {
        transactionDAO = new TransactionDAO();
        bookDAO = new BookDAO();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String action = request.getParameter("action");
        
        if (action == null) {
            action = "list";
        }
        
        switch (action) {
            case "list":
                listTransactions(request, response);
                break;
            case "view":
                viewTransaction(request, response);
                break;
            case "active":
                listActiveTransactions(request, response);
                break;
            case "overdue":
                listOverdueTransactions(request, response);
                break;
            case "return":
                showReturnForm(request, response);
                break;
            default:
                listTransactions(request, response);
                break;
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String action = request.getParameter("action");
        
        if ("issue".equals(action)) {
            issueBook(request, response);
        } else if ("return".equals(action)) {
            returnBook(request, response);
        } else {
            response.sendRedirect("TransactionServlet");
        }
    }
    
    private void listTransactions(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        List<Transaction> transactions = transactionDAO.getAllTransactions();
        request.setAttribute("transactions", transactions);
        request.getRequestDispatcher("transactions.jsp").forward(request, response);
    }
    
    private void listActiveTransactions(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        List<Transaction> transactions = transactionDAO.getActiveTransactions();
        request.setAttribute("transactions", transactions);
        request.setAttribute("filter", "Active");
        request.getRequestDispatcher("transactions.jsp").forward(request, response);
    }
    
    private void listOverdueTransactions(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        List<Transaction> transactions = transactionDAO.getOverdueTransactions();
        request.setAttribute("transactions", transactions);
        request.setAttribute("filter", "Overdue");
        request.getRequestDispatcher("transactions.jsp").forward(request, response);
    }
    
    private void viewTransaction(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        int transactionId = Integer.parseInt(request.getParameter("id"));
        Transaction transaction = transactionDAO.getTransactionById(transactionId);
        request.setAttribute("transaction", transaction);
        request.getRequestDispatcher("transactionDetail.jsp").forward(request, response);
    }
    
    private void showReturnForm(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        int transactionId = Integer.parseInt(request.getParameter("id"));
        Transaction transaction = transactionDAO.getTransactionById(transactionId);
        
        Date returnDate = Date.valueOf(LocalDate.now());
        double fine = transactionDAO.calculateFine(transaction.getDueDate(), returnDate);
        
        request.setAttribute("transaction", transaction);
        request.setAttribute("fine", fine);
        request.getRequestDispatcher("returnBook.jsp").forward(request, response);
    }
    
    private void issueBook(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            int bookId = Integer.parseInt(request.getParameter("bookId"));
            int userId = Integer.parseInt(request.getParameter("userId"));
            int days = Integer.parseInt(request.getParameter("days"));
            
            LocalDate today = LocalDate.now();
            Date issueDate = Date.valueOf(today);
            Date dueDate = Date.valueOf(today.plusDays(days));
            
            Transaction transaction = new Transaction(
                bookId, userId, issueDate, dueDate, TransactionStatus.ISSUED
            );
            
            if (transactionDAO.issueBook(transaction)) {
                bookDAO.updateAvailability(bookId, -1);
                request.setAttribute("message", "Book issued successfully!");
            } else {
                request.setAttribute("error", "Failed to issue book!");
            }
        } catch (Exception e) {
            request.setAttribute("error", "Error: " + e.getMessage());
        }
        
        response.sendRedirect("TransactionServlet");
    }
    
    private void returnBook(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            int transactionId = Integer.parseInt(request.getParameter("id"));
            Transaction transaction = transactionDAO.getTransactionById(transactionId);
            
            Date returnDate = Date.valueOf(LocalDate.now());
            double fine = transactionDAO.calculateFine(transaction.getDueDate(), returnDate);
            
            if (transactionDAO.returnBook(transactionId, returnDate, fine)) {
                bookDAO.updateAvailability(transaction.getBookId(), 1);
                request.setAttribute("message", "Book returned successfully! Fine: Rs. " + fine);
            } else {
                request.setAttribute("error", "Failed to return book!");
            }
        } catch (Exception e) {
            request.setAttribute("error", "Error: " + e.getMessage());
        }
        
        response.sendRedirect("TransactionServlet");
    }
}
