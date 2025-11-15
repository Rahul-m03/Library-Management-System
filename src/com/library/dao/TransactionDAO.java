package com.library.dao;

import com.library.model.Transaction;
import com.library.model.Transaction.TransactionStatus;
import com.library.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Transaction operations
 * Handles all database operations related to book transactions using JDBC
 */
public class TransactionDAO {
    
    /**
     * Issue a book to a user
     */
    public boolean issueBook(Transaction transaction) {
        String sql = "INSERT INTO transactions (book_id, user_id, issue_date, due_date, status) " +
                    "VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, transaction.getBookId());
            pstmt.setInt(2, transaction.getUserId());
            pstmt.setDate(3, transaction.getIssueDate());
            pstmt.setDate(4, transaction.getDueDate());
            pstmt.setString(5, transaction.getStatus().name());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Return a book
     */
    public boolean returnBook(int transactionId, Date returnDate, double fineAmount) {
        String sql = "UPDATE transactions SET return_date=?, status=?, fine_amount=? " +
                    "WHERE transaction_id=?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setDate(1, returnDate);
            pstmt.setString(2, TransactionStatus.RETURNED.name());
            pstmt.setDouble(3, fineAmount);
            pstmt.setInt(4, transactionId);
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Update transaction status
     */
    public boolean updateTransactionStatus(int transactionId, TransactionStatus status) {
        String sql = "UPDATE transactions SET status=? WHERE transaction_id=?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, status.name());
            pstmt.setInt(2, transactionId);
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Get transaction by ID
     */
    public Transaction getTransactionById(int transactionId) {
        String sql = "SELECT t.*, b.title as book_title, u.username " +
                    "FROM transactions t " +
                    "JOIN books b ON t.book_id = b.book_id " +
                    "JOIN users u ON t.user_id = u.user_id " +
                    "WHERE t.transaction_id=?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, transactionId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return extractTransactionFromResultSet(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    /**
     * Get all transactions
     */
    public List<Transaction> getAllTransactions() {
        List<Transaction> transactions = new ArrayList<>();
        String sql = "SELECT t.*, b.title as book_title, u.username " +
                    "FROM transactions t " +
                    "JOIN books b ON t.book_id = b.book_id " +
                    "JOIN users u ON t.user_id = u.user_id " +
                    "ORDER BY t.issue_date DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                transactions.add(extractTransactionFromResultSet(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return transactions;
    }
    
    /**
     * Get transactions by user ID
     */
    public List<Transaction> getTransactionsByUserId(int userId) {
        List<Transaction> transactions = new ArrayList<>();
        String sql = "SELECT t.*, b.title as book_title, u.username " +
                    "FROM transactions t " +
                    "JOIN books b ON t.book_id = b.book_id " +
                    "JOIN users u ON t.user_id = u.user_id " +
                    "WHERE t.user_id=? ORDER BY t.issue_date DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, userId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                transactions.add(extractTransactionFromResultSet(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return transactions;
    }
    
    /**
     * Get transactions by book ID
     */
    public List<Transaction> getTransactionsByBookId(int bookId) {
        List<Transaction> transactions = new ArrayList<>();
        String sql = "SELECT t.*, b.title as book_title, u.username " +
                    "FROM transactions t " +
                    "JOIN books b ON t.book_id = b.book_id " +
                    "JOIN users u ON t.user_id = u.user_id " +
                    "WHERE t.book_id=? ORDER BY t.issue_date DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, bookId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                transactions.add(extractTransactionFromResultSet(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return transactions;
    }
    
    /**
     * Get active (issued) transactions
     */
    public List<Transaction> getActiveTransactions() {
        List<Transaction> transactions = new ArrayList<>();
        String sql = "SELECT t.*, b.title as book_title, u.username " +
                    "FROM transactions t " +
                    "JOIN books b ON t.book_id = b.book_id " +
                    "JOIN users u ON t.user_id = u.user_id " +
                    "WHERE t.status='ISSUED' ORDER BY t.due_date";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                transactions.add(extractTransactionFromResultSet(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return transactions;
    }
    
    /**
     * Get overdue transactions
     */
    public List<Transaction> getOverdueTransactions() {
        List<Transaction> transactions = new ArrayList<>();
        String sql = "SELECT t.*, b.title as book_title, u.username " +
                    "FROM transactions t " +
                    "JOIN books b ON t.book_id = b.book_id " +
                    "JOIN users u ON t.user_id = u.user_id " +
                    "WHERE t.status='ISSUED' AND t.due_date < CURDATE() " +
                    "ORDER BY t.due_date";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                transactions.add(extractTransactionFromResultSet(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return transactions;
    }
    
    /**
     * Calculate fine for overdue book (Rs. 5 per day)
     */
    public double calculateFine(Date dueDate, Date returnDate) {
        long diffInMillies = returnDate.getTime() - dueDate.getTime();
        long diffInDays = diffInMillies / (1000 * 60 * 60 * 24);
        
        if (diffInDays > 0) {
            return diffInDays * 5.0; // Rs. 5 per day fine
        }
        return 0.0;
    }
    
    /**
     * Extract Transaction object from ResultSet
     */
    private Transaction extractTransactionFromResultSet(ResultSet rs) throws SQLException {
        Transaction transaction = new Transaction();
        transaction.setTransactionId(rs.getInt("transaction_id"));
        transaction.setBookId(rs.getInt("book_id"));
        transaction.setUserId(rs.getInt("user_id"));
        transaction.setIssueDate(rs.getDate("issue_date"));
        transaction.setDueDate(rs.getDate("due_date"));
        transaction.setReturnDate(rs.getDate("return_date"));
        transaction.setStatus(TransactionStatus.valueOf(rs.getString("status")));
        transaction.setFineAmount(rs.getDouble("fine_amount"));
        transaction.setCreatedAt(rs.getTimestamp("created_at"));
        transaction.setBookTitle(rs.getString("book_title"));
        transaction.setUsername(rs.getString("username"));
        return transaction;
    }
}
