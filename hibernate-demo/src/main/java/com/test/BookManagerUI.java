package com.test;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.UIManager;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

public class BookManagerUI extends JFrame {
    private SessionFactory factory;
    private JTextField titleField, authorField, idField;
    private JTextArea displayArea;
    private JButton createBtn, readBtn, readAllBtn, updateBtn, deleteBtn, clearBtn;
    
    private Color primaryColor = new Color(41, 128, 185);
    private Color successColor = new Color(39, 174, 96);
    private Color dangerColor = new Color(231, 76, 60);
    private Color lightGray = new Color(240, 240, 240);

    public BookManagerUI(SessionFactory factory) {
        this.factory = factory;
        initializeUI();
    }

    private void initializeUI() {
        setTitle("📚 Hibernate Book Manager");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(950, 700);
        setLocationRelativeTo(null);
        setResizable(false);

        // Set Look and Feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Main Panel
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        mainPanel.setBackground(Color.WHITE);

        // Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(primaryColor);
        headerPanel.setPreferredSize(new Dimension(0, 60));
        JLabel titleLabel = new JLabel("📚 Book Management System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Center Panel - Input & Display
        JPanel centerPanel = new JPanel(new BorderLayout(15, 15));
        centerPanel.setBackground(Color.WHITE);

        // Input Panel
        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 12, 12));
        inputPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(primaryColor, 2), 
            "Book Information", 0, 0, 
            new Font("Arial", Font.BOLD, 12), primaryColor));
        inputPanel.setBackground(lightGray);
        inputPanel.setPreferredSize(new Dimension(350, 150));

        JLabel idLabel = new JLabel("Book ID:");
        idLabel.setFont(new Font("Arial", Font.BOLD, 11));
        inputPanel.add(idLabel);
        idField = new JTextField();
        idField.setFont(new Font("Arial", Font.PLAIN, 12));
        idField.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        inputPanel.add(idField);

        JLabel titleLabel2 = new JLabel("Title:");
        titleLabel2.setFont(new Font("Arial", Font.BOLD, 11));
        inputPanel.add(titleLabel2);
        titleField = new JTextField();
        titleField.setFont(new Font("Arial", Font.PLAIN, 12));
        titleField.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        inputPanel.add(titleField);

        JLabel authorLabel = new JLabel("Author:");
        authorLabel.setFont(new Font("Arial", Font.BOLD, 11));
        inputPanel.add(authorLabel);
        authorField = new JTextField();
        authorField.setFont(new Font("Arial", Font.PLAIN, 12));
        authorField.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        inputPanel.add(authorField);

        centerPanel.add(inputPanel, BorderLayout.WEST);

        // Display Area
        JPanel displayPanel = new JPanel(new BorderLayout());
        displayPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(primaryColor, 2), 
            "Database Output", 0, 0, 
            new Font("Arial", Font.BOLD, 12), primaryColor));
        displayPanel.setBackground(lightGray);
        
        displayArea = new JTextArea();
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Consolas", Font.PLAIN, 11));
        displayArea.setLineWrap(true);
        displayArea.setWrapStyleWord(true);
        displayArea.setBackground(new Color(255, 255, 255));
        displayArea.setForeground(new Color(50, 50, 50));
        displayArea.setMargin(new java.awt.Insets(10, 10, 10, 10));
        
        JScrollPane scrollPane = new JScrollPane(displayArea);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        displayPanel.add(scrollPane, BorderLayout.CENTER);

        centerPanel.add(displayPanel, BorderLayout.CENTER);
        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // Bottom Panel - Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 15));
        buttonPanel.setBackground(lightGray);
        buttonPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(primaryColor, 2), 
            "Operations", 0, 0, 
            new Font("Arial", Font.BOLD, 12), primaryColor));

        createBtn = createStyledButton("➕ Create", successColor);
        createBtn.addActionListener(e -> createBook());
        buttonPanel.add(createBtn);

        readBtn = createStyledButton("🔍 Read by ID", primaryColor);
        readBtn.addActionListener(e -> readBook());
        buttonPanel.add(readBtn);

        readAllBtn = createStyledButton("📋 Read All", primaryColor);
        readAllBtn.addActionListener(e -> readAllBooks());
        buttonPanel.add(readAllBtn);

        updateBtn = createStyledButton("✏️ Update", new Color(241, 196, 15));
        updateBtn.addActionListener(e -> updateBook());
        buttonPanel.add(updateBtn);

        deleteBtn = createStyledButton("🗑️ Delete", dangerColor);
        deleteBtn.addActionListener(e -> deleteBook());
        buttonPanel.add(deleteBtn);

        clearBtn = createStyledButton("🔄 Clear", new Color(149, 165, 166));
        clearBtn.addActionListener(e -> clearFields());
        buttonPanel.add(clearBtn);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);

        // Welcome message
        String welcomeMsg = "╔═══════════════════════════════════════════════════════════╗\n" +
                            "║     Welcome to Hibernate Book Manager!                     ║\n" +
                            "╚═══════════════════════════════════════════════════════════╝\n\n" +
                            "📚 INSTRUCTIONS:\n" +
                            "  ➕ Create   - Add new book (enter Title & Author)\n" +
                            "  🔍 Read    - Fetch specific book (enter ID)\n" +
                            "  📋 Read All - Display all books\n" +
                            "  ✏️ Update  - Modify book (enter ID, new Title, Author)\n" +
                            "  🗑️ Delete  - Remove book (enter ID)\n" +
                            "  🔄 Clear   - Clear input fields\n\n" +
                            "💾 Database: H2 (In-Memory)\n" +
                            "🌐 H2 Console: http://localhost:8082\n" +
                            "   URL: jdbc:h2:mem:librarydb | User: sa | Password: (empty)\n";
        displayArea.setText(welcomeMsg);
    }

    private JButton createStyledButton(String text, Color bgColor) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.BOLD, 11));
        btn.setForeground(Color.WHITE);
        btn.setBackground(bgColor);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(120, 35));
        btn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(darkenColor(bgColor));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(bgColor);
            }
        });
        return btn;
    }

    private Color darkenColor(Color c) {
        return new Color(Math.max(c.getRed() - 30, 0), 
                         Math.max(c.getGreen() - 30, 0), 
                         Math.max(c.getBlue() - 30, 0));
    }

    private void createBook() {
        if (titleField.getText().isEmpty() || authorField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Title and Author", "⚠️ Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            Session session = factory.openSession();
            session.beginTransaction();

            Book book = new Book();
            book.setTitle(titleField.getText());
            book.setAuthor(authorField.getText());
            session.persist(book);

            session.getTransaction().commit();
            session.close();

            displayArea.setText("✅ Book created successfully!\n\n" +
                    "ID: " + book.getId() + "\n" +
                    "Title: " + book.getTitle() + "\n" +
                    "Author: " + book.getAuthor() + "\n\n" +
                    "Check H2 Console to see the data!");
            clearFields();
        } catch (Exception e) {
            displayArea.setText("❌ Error creating book:\n" + e.getMessage());
        }
    }

    private void readBook() {
        if (idField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Book ID", "⚠️ Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            int id = Integer.parseInt(idField.getText());
            Session session = factory.openSession();
            session.beginTransaction();

            Book book = session.get(Book.class, id);
            if (book != null) {
                displayArea.setText("✅ Book Found!\n\n" +
                        "ID: " + book.getId() + "\n" +
                        "Title: " + book.getTitle() + "\n" +
                        "Author: " + book.getAuthor());
            } else {
                displayArea.setText("❌ Book not found with ID: " + id);
            }

            session.getTransaction().commit();
            session.close();
        } catch (NumberFormatException e) {
            displayArea.setText("❌ Invalid ID format. Please enter a number.");
        } catch (Exception e) {
            displayArea.setText("❌ Error reading book:\n" + e.getMessage());
        }
    }

    private void readAllBooks() {
        try {
            Session session = factory.openSession();
            session.beginTransaction();

            List<Book> books = session.createQuery("from Book", Book.class).getResultList();

            if (books.isEmpty()) {
                displayArea.setText("❌ No books found in the database.");
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append("✅ Total Books: ").append(books.size()).append("\n\n");
                sb.append("╔══════════════════════════════════════════╗\n");
                for (Book book : books) {
                    sb.append("ID: ").append(book.getId()).append("\n");
                    sb.append("Title: ").append(book.getTitle()).append("\n");
                    sb.append("Author: ").append(book.getAuthor()).append("\n");
                    sb.append("─────────────────────────────────────────\n");
                }
                sb.append("╚══════════════════════════════════════════╝");
                displayArea.setText(sb.toString());
            }

            session.getTransaction().commit();
            session.close();
        } catch (Exception e) {
            displayArea.setText("❌ Error reading all books:\n" + e.getMessage());
        }
    }

    private void updateBook() {
        if (idField.getText().isEmpty() || titleField.getText().isEmpty() || authorField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter ID, Title, and Author", "⚠️ Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            int id = Integer.parseInt(idField.getText());
            Session session = factory.openSession();
            session.beginTransaction();

            Book book = session.get(Book.class, id);
            if (book != null) {
                String oldTitle = book.getTitle();
                String oldAuthor = book.getAuthor();

                book.setTitle(titleField.getText());
                book.setAuthor(authorField.getText());
                session.merge(book);

                session.getTransaction().commit();
                displayArea.setText("✅ Book updated successfully!\n\n" +
                        "ID: " + book.getId() + "\n\n" +
                        "Old Title: " + oldTitle + "\n" +
                        "New Title: " + book.getTitle() + "\n\n" +
                        "Old Author: " + oldAuthor + "\n" +
                        "New Author: " + book.getAuthor() + "\n\n" +
                        "Check H2 Console to see the changes!");
                clearFields();
            } else {
                displayArea.setText("❌ Book not found with ID: " + id);
            }

            session.close();
        } catch (NumberFormatException e) {
            displayArea.setText("❌ Invalid ID format. Please enter a number.");
        } catch (Exception e) {
            displayArea.setText("❌ Error updating book:\n" + e.getMessage());
        }
    }

    private void deleteBook() {
        if (idField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Book ID", "⚠️ Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            int id = Integer.parseInt(idField.getText());
            Session session = factory.openSession();
            session.beginTransaction();

            Book book = session.get(Book.class, id);
            if (book != null) {
                String deletedTitle = book.getTitle();
                session.remove(book);
                session.getTransaction().commit();

                displayArea.setText("✅ Book deleted successfully!\n\n" +
                        "Deleted Book:\n" +
                        "ID: " + id + "\n" +
                        "Title: " + deletedTitle + "\n\n" +
                        "Check H2 Console to see the database updated!");
                clearFields();
            } else {
                displayArea.setText("❌ Book not found with ID: " + id);
            }

            session.close();
        } catch (NumberFormatException e) {
            displayArea.setText("❌ Invalid ID format. Please enter a number.");
        } catch (Exception e) {
            displayArea.setText("❌ Error deleting book:\n" + e.getMessage());
        }
    }

    private void clearFields() {
        idField.setText("");
        titleField.setText("");
        authorField.setText("");
    }
}
