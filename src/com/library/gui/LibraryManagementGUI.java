package com.library.gui;

import com.library.dao.BookDAO;
import com.library.dao.UserDAO;
import com.library.dao.TransactionDAO;
import com.library.model.Book;
import com.library.model.User;
import com.library.model.Transaction;
import com.library.model.User.UserType;
import com.library.model.Transaction.TransactionStatus;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.Date;
import java.util.List;
import java.time.LocalDate;

/**
 * Swing GUI for Library Management System
 * Provides desktop interface for library operations
 */
public class LibraryManagementGUI extends JFrame {
    
    private BookDAO bookDAO;
    private UserDAO userDAO;
    private TransactionDAO transactionDAO;
    private User currentUser;
    
    private JTabbedPane tabbedPane;
    private JPanel booksPanel, usersPanel, transactionsPanel, dashboardPanel;
    
    public LibraryManagementGUI(User user) {
        this.currentUser = user;
        this.bookDAO = new BookDAO();
        this.userDAO = new UserDAO();
        this.transactionDAO = new TransactionDAO();
        
        initializeGUI();
    }
    
    private void initializeGUI() {
        setTitle("Library Management System - " + currentUser.getFullName());
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Create menu bar
        createMenuBar();
        
        // Create tabbed pane
        tabbedPane = new JTabbedPane();
        
        // Add tabs
        dashboardPanel = createDashboardPanel();
        booksPanel = createBooksPanel();
        usersPanel = createUsersPanel();
        transactionsPanel = createTransactionsPanel();
        
        tabbedPane.addTab("Dashboard", dashboardPanel);
        tabbedPane.addTab("Books", booksPanel);
        tabbedPane.addTab("Users", usersPanel);
        tabbedPane.addTab("Transactions", transactionsPanel);
        
        add(tabbedPane);
        setVisible(true);
    }
    
    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        
        JMenu fileMenu = new JMenu("File");
        JMenuItem logoutItem = new JMenuItem("Logout");
        JMenuItem exitItem = new JMenuItem("Exit");
        
        logoutItem.addActionListener(e -> {
            dispose();
            new LoginDialog();
        });
        
        exitItem.addActionListener(e -> System.exit(0));
        
        fileMenu.add(logoutItem);
        fileMenu.add(exitItem);
        
        JMenu helpMenu = new JMenu("Help");
        JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.addActionListener(e -> 
            JOptionPane.showMessageDialog(this, 
                "Library Management System\nVersion 1.0\nDeveloped using Java, JDBC, Swing, Servlets & JSP",
                "About", JOptionPane.INFORMATION_MESSAGE));
        helpMenu.add(aboutItem);
        
        menuBar.add(fileMenu);
        menuBar.add(helpMenu);
        
        setJMenuBar(menuBar);
    }
    
    private JPanel createDashboardPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Statistics cards
        List<Book> allBooks = bookDAO.getAllBooks();
        List<User> allUsers = userDAO.getAllUsers();
        List<Transaction> activeTransactions = transactionDAO.getActiveTransactions();
        List<Transaction> overdueTransactions = transactionDAO.getOverdueTransactions();
        
        panel.add(createStatCard("Total Books", String.valueOf(allBooks.size()), Color.BLUE));
        panel.add(createStatCard("Total Users", String.valueOf(allUsers.size()), Color.GREEN));
        panel.add(createStatCard("Active Issues", String.valueOf(activeTransactions.size()), Color.ORANGE));
        panel.add(createStatCard("Overdue Books", String.valueOf(overdueTransactions.size()), Color.RED));
        
        return panel;
    }
    
    private JPanel createStatCard(String title, String value, Color color) {
        JPanel card = new JPanel(new BorderLayout(10, 10));
        card.setBorder(BorderFactory.createLineBorder(color, 2));
        card.setBackground(new Color(color.getRed(), color.getGreen(), color.getBlue(), 30));
        
        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        
        JLabel valueLabel = new JLabel(value, SwingConstants.CENTER);
        valueLabel.setFont(new Font("Arial", Font.BOLD, 48));
        valueLabel.setForeground(color);
        
        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        
        return card;
    }
    
    private JPanel createBooksPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Table
        String[] columns = {"ID", "Title", "Author", "ISBN", "Category", "Available/Total"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable table = new JTable(model);
        loadBooksData(model);
        
        JScrollPane scrollPane = new JScrollPane(table);
        
        // Buttons panel
        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton addBtn = new JButton("Add Book");
        JButton editBtn = new JButton("Edit Book");
        JButton deleteBtn = new JButton("Delete Book");
        JButton refreshBtn = new JButton("Refresh");
        JTextField searchField = new JTextField(20);
        JButton searchBtn = new JButton("Search");
        
        addBtn.addActionListener(e -> showAddBookDialog(model));
        editBtn.addActionListener(e -> showEditBookDialog(table, model));
        deleteBtn.addActionListener(e -> deleteBook(table, model));
        refreshBtn.addActionListener(e -> loadBooksData(model));
        searchBtn.addActionListener(e -> searchBooks(searchField.getText(), model));
        
        buttonsPanel.add(addBtn);
        buttonsPanel.add(editBtn);
        buttonsPanel.add(deleteBtn);
        buttonsPanel.add(refreshBtn);
        buttonsPanel.add(new JLabel("Search:"));
        buttonsPanel.add(searchField);
        buttonsPanel.add(searchBtn);
        
        panel.add(buttonsPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createUsersPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Table
        String[] columns = {"ID", "Username", "Full Name", "Email", "Phone", "Type"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable table = new JTable(model);
        loadUsersData(model);
        
        JScrollPane scrollPane = new JScrollPane(table);
        
        // Buttons panel
        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton addBtn = new JButton("Add User");
        JButton editBtn = new JButton("Edit User");
        JButton deleteBtn = new JButton("Delete User");
        JButton refreshBtn = new JButton("Refresh");
        
        addBtn.addActionListener(e -> showAddUserDialog(model));
        editBtn.addActionListener(e -> showEditUserDialog(table, model));
        deleteBtn.addActionListener(e -> deleteUser(table, model));
        refreshBtn.addActionListener(e -> loadUsersData(model));
        
        buttonsPanel.add(addBtn);
        buttonsPanel.add(editBtn);
        buttonsPanel.add(deleteBtn);
        buttonsPanel.add(refreshBtn);
        
        panel.add(buttonsPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createTransactionsPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Table
        String[] columns = {"Trans ID", "Book", "User", "Issue Date", "Due Date", "Return Date", "Status", "Fine"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable table = new JTable(model);
        loadTransactionsData(model);
        
        JScrollPane scrollPane = new JScrollPane(table);
        
        // Buttons panel
        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton issueBtn = new JButton("Issue Book");
        JButton returnBtn = new JButton("Return Book");
        JButton refreshBtn = new JButton("Refresh");
        JButton overdueBtn = new JButton("Show Overdue");
        
        issueBtn.addActionListener(e -> showIssueBookDialog(model));
        returnBtn.addActionListener(e -> showReturnBookDialog(table, model));
        refreshBtn.addActionListener(e -> loadTransactionsData(model));
        overdueBtn.addActionListener(e -> loadOverdueTransactions(model));
        
        buttonsPanel.add(issueBtn);
        buttonsPanel.add(returnBtn);
        buttonsPanel.add(refreshBtn);
        buttonsPanel.add(overdueBtn);
        
        panel.add(buttonsPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    // Data loading methods
    private void loadBooksData(DefaultTableModel model) {
        model.setRowCount(0);
        List<Book> books = bookDAO.getAllBooks();
        for (Book book : books) {
            model.addRow(new Object[]{
                book.getBookId(),
                book.getTitle(),
                book.getAuthor(),
                book.getIsbn(),
                book.getCategory(),
                book.getAvailableQuantity() + "/" + book.getQuantity()
            });
        }
    }
    
    private void loadUsersData(DefaultTableModel model) {
        model.setRowCount(0);
        List<User> users = userDAO.getAllUsers();
        for (User user : users) {
            model.addRow(new Object[]{
                user.getUserId(),
                user.getUsername(),
                user.getFullName(),
                user.getEmail(),
                user.getPhone(),
                user.getUserType()
            });
        }
    }
    
    private void loadTransactionsData(DefaultTableModel model) {
        model.setRowCount(0);
        List<Transaction> transactions = transactionDAO.getAllTransactions();
        for (Transaction trans : transactions) {
            model.addRow(new Object[]{
                trans.getTransactionId(),
                trans.getBookTitle(),
                trans.getUsername(),
                trans.getIssueDate(),
                trans.getDueDate(),
                trans.getReturnDate(),
                trans.getStatus(),
                "Rs. " + trans.getFineAmount()
            });
        }
    }
    
    private void loadOverdueTransactions(DefaultTableModel model) {
        model.setRowCount(0);
        List<Transaction> transactions = transactionDAO.getOverdueTransactions();
        for (Transaction trans : transactions) {
            model.addRow(new Object[]{
                trans.getTransactionId(),
                trans.getBookTitle(),
                trans.getUsername(),
                trans.getIssueDate(),
                trans.getDueDate(),
                trans.getReturnDate(),
                "OVERDUE",
                "Rs. " + trans.getFineAmount()
            });
        }
    }
    
    private void searchBooks(String keyword, DefaultTableModel model) {
        model.setRowCount(0);
        List<Book> books = bookDAO.searchBooks(keyword);
        for (Book book : books) {
            model.addRow(new Object[]{
                book.getBookId(),
                book.getTitle(),
                book.getAuthor(),
                book.getIsbn(),
                book.getCategory(),
                book.getAvailableQuantity() + "/" + book.getQuantity()
            });
        }
    }
    
    // Book operations
    private void showAddBookDialog(DefaultTableModel model) {
        JDialog dialog = new JDialog(this, "Add Book", true);
        dialog.setSize(400, 450);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel(new GridLayout(9, 2, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JTextField titleField = new JTextField();
        JTextField authorField = new JTextField();
        JTextField isbnField = new JTextField();
        JTextField publisherField = new JTextField();
        JTextField yearField = new JTextField();
        JTextField categoryField = new JTextField();
        JTextField quantityField = new JTextField();
        
        panel.add(new JLabel("Title:"));
        panel.add(titleField);
        panel.add(new JLabel("Author:"));
        panel.add(authorField);
        panel.add(new JLabel("ISBN:"));
        panel.add(isbnField);
        panel.add(new JLabel("Publisher:"));
        panel.add(publisherField);
        panel.add(new JLabel("Year:"));
        panel.add(yearField);
        panel.add(new JLabel("Category:"));
        panel.add(categoryField);
        panel.add(new JLabel("Quantity:"));
        panel.add(quantityField);
        
        JButton saveBtn = new JButton("Save");
        JButton cancelBtn = new JButton("Cancel");
        
        saveBtn.addActionListener(e -> {
            try {
                Book book = new Book(
                    titleField.getText(),
                    authorField.getText(),
                    isbnField.getText(),
                    publisherField.getText(),
                    Integer.parseInt(yearField.getText()),
                    categoryField.getText(),
                    Integer.parseInt(quantityField.getText()),
                    Integer.parseInt(quantityField.getText())
                );
                
                if (bookDAO.addBook(book)) {
                    JOptionPane.showMessageDialog(dialog, "Book added successfully!");
                    loadBooksData(model);
                    dialog.dispose();
                } else {
                    JOptionPane.showMessageDialog(dialog, "Failed to add book!");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Error: " + ex.getMessage());
            }
        });
        
        cancelBtn.addActionListener(e -> dialog.dispose());
        
        panel.add(saveBtn);
        panel.add(cancelBtn);
        
        dialog.add(panel);
        dialog.setVisible(true);
    }
    
    private void showEditBookDialog(JTable table, DefaultTableModel model) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a book to edit!");
            return;
        }
        
        int bookId = (int) model.getValueAt(selectedRow, 0);
        Book book = bookDAO.getBookById(bookId);
        
        if (book == null) {
            JOptionPane.showMessageDialog(this, "Book not found!");
            return;
        }
        
        JDialog dialog = new JDialog(this, "Edit Book", true);
        dialog.setSize(400, 450);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel(new GridLayout(9, 2, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JTextField titleField = new JTextField(book.getTitle());
        JTextField authorField = new JTextField(book.getAuthor());
        JTextField isbnField = new JTextField(book.getIsbn());
        JTextField publisherField = new JTextField(book.getPublisher());
        JTextField yearField = new JTextField(String.valueOf(book.getPublicationYear()));
        JTextField categoryField = new JTextField(book.getCategory());
        JTextField quantityField = new JTextField(String.valueOf(book.getQuantity()));
        
        panel.add(new JLabel("Title:"));
        panel.add(titleField);
        panel.add(new JLabel("Author:"));
        panel.add(authorField);
        panel.add(new JLabel("ISBN:"));
        panel.add(isbnField);
        panel.add(new JLabel("Publisher:"));
        panel.add(publisherField);
        panel.add(new JLabel("Year:"));
        panel.add(yearField);
        panel.add(new JLabel("Category:"));
        panel.add(categoryField);
        panel.add(new JLabel("Quantity:"));
        panel.add(quantityField);
        
        JButton saveBtn = new JButton("Update");
        JButton cancelBtn = new JButton("Cancel");
        
        saveBtn.addActionListener(e -> {
            try {
                book.setTitle(titleField.getText());
                book.setAuthor(authorField.getText());
                book.setIsbn(isbnField.getText());
                book.setPublisher(publisherField.getText());
                book.setPublicationYear(Integer.parseInt(yearField.getText()));
                book.setCategory(categoryField.getText());
                book.setQuantity(Integer.parseInt(quantityField.getText()));
                
                if (bookDAO.updateBook(book)) {
                    JOptionPane.showMessageDialog(dialog, "Book updated successfully!");
                    loadBooksData(model);
                    dialog.dispose();
                } else {
                    JOptionPane.showMessageDialog(dialog, "Failed to update book!");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Error: " + ex.getMessage());
            }
        });
        
        cancelBtn.addActionListener(e -> dialog.dispose());
        
        panel.add(saveBtn);
        panel.add(cancelBtn);
        
        dialog.add(panel);
        dialog.setVisible(true);
    }
    
    private void deleteBook(JTable table, DefaultTableModel model) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a book to delete!");
            return;
        }
        
        int bookId = (int) model.getValueAt(selectedRow, 0);
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to delete this book?", 
            "Confirm Delete", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            if (bookDAO.deleteBook(bookId)) {
                JOptionPane.showMessageDialog(this, "Book deleted successfully!");
                loadBooksData(model);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete book!");
            }
        }
    }
    
    // User operations
    private void showAddUserDialog(DefaultTableModel model) {
        JDialog dialog = new JDialog(this, "Add User", true);
        dialog.setSize(400, 450);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel(new GridLayout(8, 2, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JTextField usernameField = new JTextField();
        JPasswordField passwordField = new JPasswordField();
        JTextField fullNameField = new JTextField();
        JTextField emailField = new JTextField();
        JTextField phoneField = new JTextField();
        JTextField addressField = new JTextField();
        JComboBox<UserType> typeCombo = new JComboBox<>(UserType.values());
        
        panel.add(new JLabel("Username:"));
        panel.add(usernameField);
        panel.add(new JLabel("Password:"));
        panel.add(passwordField);
        panel.add(new JLabel("Full Name:"));
        panel.add(fullNameField);
        panel.add(new JLabel("Email:"));
        panel.add(emailField);
        panel.add(new JLabel("Phone:"));
        panel.add(phoneField);
        panel.add(new JLabel("Address:"));
        panel.add(addressField);
        panel.add(new JLabel("Type:"));
        panel.add(typeCombo);
        
        JButton saveBtn = new JButton("Save");
        JButton cancelBtn = new JButton("Cancel");
        
        saveBtn.addActionListener(e -> {
            try {
                User user = new User(
                    usernameField.getText(),
                    new String(passwordField.getPassword()),
                    fullNameField.getText(),
                    emailField.getText(),
                    phoneField.getText(),
                    addressField.getText(),
                    (UserType) typeCombo.getSelectedItem()
                );
                
                if (userDAO.addUser(user)) {
                    JOptionPane.showMessageDialog(dialog, "User added successfully!");
                    loadUsersData(model);
                    dialog.dispose();
                } else {
                    JOptionPane.showMessageDialog(dialog, "Failed to add user!");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Error: " + ex.getMessage());
            }
        });
        
        cancelBtn.addActionListener(e -> dialog.dispose());
        
        panel.add(saveBtn);
        panel.add(cancelBtn);
        
        dialog.add(panel);
        dialog.setVisible(true);
    }
    
    private void showEditUserDialog(JTable table, DefaultTableModel model) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a user to edit!");
            return;
        }
        
        int userId = (int) model.getValueAt(selectedRow, 0);
        User user = userDAO.getUserById(userId);
        
        if (user == null) {
            JOptionPane.showMessageDialog(this, "User not found!");
            return;
        }
        
        JDialog dialog = new JDialog(this, "Edit User", true);
        dialog.setSize(400, 450);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel(new GridLayout(8, 2, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JTextField usernameField = new JTextField(user.getUsername());
        JPasswordField passwordField = new JPasswordField(user.getPassword());
        JTextField fullNameField = new JTextField(user.getFullName());
        JTextField emailField = new JTextField(user.getEmail());
        JTextField phoneField = new JTextField(user.getPhone());
        JTextField addressField = new JTextField(user.getAddress());
        JComboBox<UserType> typeCombo = new JComboBox<>(UserType.values());
        typeCombo.setSelectedItem(user.getUserType());
        
        panel.add(new JLabel("Username:"));
        panel.add(usernameField);
        panel.add(new JLabel("Password:"));
        panel.add(passwordField);
        panel.add(new JLabel("Full Name:"));
        panel.add(fullNameField);
        panel.add(new JLabel("Email:"));
        panel.add(emailField);
        panel.add(new JLabel("Phone:"));
        panel.add(phoneField);
        panel.add(new JLabel("Address:"));
        panel.add(addressField);
        panel.add(new JLabel("Type:"));
        panel.add(typeCombo);
        
        JButton saveBtn = new JButton("Update");
        JButton cancelBtn = new JButton("Cancel");
        
        saveBtn.addActionListener(e -> {
            try {
                user.setUsername(usernameField.getText());
                user.setPassword(new String(passwordField.getPassword()));
                user.setFullName(fullNameField.getText());
                user.setEmail(emailField.getText());
                user.setPhone(phoneField.getText());
                user.setAddress(addressField.getText());
                user.setUserType((UserType) typeCombo.getSelectedItem());
                
                if (userDAO.updateUser(user)) {
                    JOptionPane.showMessageDialog(dialog, "User updated successfully!");
                    loadUsersData(model);
                    dialog.dispose();
                } else {
                    JOptionPane.showMessageDialog(dialog, "Failed to update user!");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Error: " + ex.getMessage());
            }
        });
        
        cancelBtn.addActionListener(e -> dialog.dispose());
        
        panel.add(saveBtn);
        panel.add(cancelBtn);
        
        dialog.add(panel);
        dialog.setVisible(true);
    }
    
    private void deleteUser(JTable table, DefaultTableModel model) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a user to delete!");
            return;
        }
        
        int userId = (int) model.getValueAt(selectedRow, 0);
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to delete this user?", 
            "Confirm Delete", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            if (userDAO.deleteUser(userId)) {
                JOptionPane.showMessageDialog(this, "User deleted successfully!");
                loadUsersData(model);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete user!");
            }
        }
    }
    
    // Transaction operations
    private void showIssueBookDialog(DefaultTableModel model) {
        JDialog dialog = new JDialog(this, "Issue Book", true);
        dialog.setSize(400, 250);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel(new GridLayout(5, 2, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JTextField bookIdField = new JTextField();
        JTextField userIdField = new JTextField();
        JTextField daysField = new JTextField("14");
        
        panel.add(new JLabel("Book ID:"));
        panel.add(bookIdField);
        panel.add(new JLabel("User ID:"));
        panel.add(userIdField);
        panel.add(new JLabel("Days:"));
        panel.add(daysField);
        
        JButton issueBtn = new JButton("Issue");
        JButton cancelBtn = new JButton("Cancel");
        
        issueBtn.addActionListener(e -> {
            try {
                int bookId = Integer.parseInt(bookIdField.getText());
                int userId = Integer.parseInt(userIdField.getText());
                int days = Integer.parseInt(daysField.getText());
                
                Book book = bookDAO.getBookById(bookId);
                if (book == null || book.getAvailableQuantity() <= 0) {
                    JOptionPane.showMessageDialog(dialog, "Book not available!");
                    return;
                }
                
                LocalDate today = LocalDate.now();
                Date issueDate = Date.valueOf(today);
                Date dueDate = Date.valueOf(today.plusDays(days));
                
                Transaction transaction = new Transaction(
                    bookId, userId, issueDate, dueDate, TransactionStatus.ISSUED
                );
                
                if (transactionDAO.issueBook(transaction)) {
                    bookDAO.updateAvailability(bookId, -1);
                    JOptionPane.showMessageDialog(dialog, "Book issued successfully!");
                    loadTransactionsData(model);
                    dialog.dispose();
                } else {
                    JOptionPane.showMessageDialog(dialog, "Failed to issue book!");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Error: " + ex.getMessage());
            }
        });
        
        cancelBtn.addActionListener(e -> dialog.dispose());
        
        panel.add(issueBtn);
        panel.add(cancelBtn);
        
        dialog.add(panel);
        dialog.setVisible(true);
    }
    
    private void showReturnBookDialog(JTable table, DefaultTableModel model) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a transaction!");
            return;
        }
        
        int transId = (int) model.getValueAt(selectedRow, 0);
        Transaction transaction = transactionDAO.getTransactionById(transId);
        
        if (transaction == null || transaction.getStatus() != TransactionStatus.ISSUED) {
            JOptionPane.showMessageDialog(this, "Invalid transaction!");
            return;
        }
        
        Date returnDate = Date.valueOf(LocalDate.now());
        double fine = transactionDAO.calculateFine(transaction.getDueDate(), returnDate);
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Return book?\nFine: Rs. " + fine, 
            "Confirm Return", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            if (transactionDAO.returnBook(transId, returnDate, fine)) {
                bookDAO.updateAvailability(transaction.getBookId(), 1);
                JOptionPane.showMessageDialog(this, "Book returned successfully!");
                loadTransactionsData(model);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to return book!");
            }
        }
    }
    
    // Login Dialog
    static class LoginDialog extends JDialog {
        private UserDAO userDAO;
        
        public LoginDialog() {
            userDAO = new UserDAO();
            setTitle("Library Management System - Login");
            setSize(350, 200);
            setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
            setLocationRelativeTo(null);
            setModal(true);
            
            JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
            panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            
            JTextField usernameField = new JTextField();
            JPasswordField passwordField = new JPasswordField();
            
            panel.add(new JLabel("Username:"));
            panel.add(usernameField);
            panel.add(new JLabel("Password:"));
            panel.add(passwordField);
            
            JButton loginBtn = new JButton("Login");
            JButton cancelBtn = new JButton("Cancel");
            
            loginBtn.addActionListener(e -> {
                String username = usernameField.getText();
                String password = new String(passwordField.getPassword());
                
                User user = userDAO.authenticateUser(username, password);
                if (user != null) {
                    dispose();
                    new LibraryManagementGUI(user);
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid credentials!");
                }
            });
            
            cancelBtn.addActionListener(e -> {
                dispose();
                System.exit(0);
            });
            
            panel.add(loginBtn);
            panel.add(cancelBtn);
            
            add(panel);
            setVisible(true);
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginDialog());
    }
}
