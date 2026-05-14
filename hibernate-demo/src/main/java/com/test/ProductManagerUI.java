package com.test;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.io.File;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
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

public class ProductManagerUI extends JFrame {
    private SessionFactory factory;
    private JTextField productNameField, manufacturerField, idField, costField;
    private JTextArea displayArea;
    private JButton createBtn, readBtn, readAllBtn, updateBtn, deleteBtn, clearBtn;
    
    private Color primaryColor = new Color(41, 128, 185);
    private Color successColor = new Color(39, 174, 96);
    private Color dangerColor = new Color(231, 76, 60);
    private Color lightGray = new Color(240, 240, 240);

    public ProductManagerUI(SessionFactory factory) {
        this.factory = factory;
        initializeUI();
    }

    private void initializeUI() {
        setTitle("🛍️ Product Manager");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 750);
        setLocationRelativeTo(null);
        setResizable(false);

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        mainPanel.setBackground(Color.WHITE);

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(primaryColor);
        headerPanel.setPreferredSize(new Dimension(0, 60));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));

        JLabel logoLabel = createHeaderLogoLabel();
        headerPanel.add(logoLabel, BorderLayout.WEST);

        JLabel titleLabel = new JLabel("🛍️ Product Management System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setHorizontalAlignment(JLabel.CENTER);
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new BorderLayout(15, 15));
        centerPanel.setBackground(Color.WHITE);

        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 12, 12));
        inputPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(primaryColor, 2), 
            "Product Information", 0, 0, 
            new Font("Arial", Font.BOLD, 12), primaryColor));
        inputPanel.setBackground(lightGray);
        inputPanel.setPreferredSize(new Dimension(350, 200));

        JLabel idLabel = new JLabel("Product ID:");
        idLabel.setFont(new Font("Arial", Font.BOLD, 11));
        inputPanel.add(idLabel);
        idField = new JTextField();
        idField.setFont(new Font("Arial", Font.PLAIN, 12));
        idField.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        inputPanel.add(idField);

        JLabel productNameLabel = new JLabel("Product Name:");
        productNameLabel.setFont(new Font("Arial", Font.BOLD, 11));
        inputPanel.add(productNameLabel);
        productNameField = new JTextField();
        productNameField.setFont(new Font("Arial", Font.PLAIN, 12));
        productNameField.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        inputPanel.add(productNameField);

        JLabel manufacturerLabel = new JLabel("Manufacturer:");
        manufacturerLabel.setFont(new Font("Arial", Font.BOLD, 11));
        inputPanel.add(manufacturerLabel);
        manufacturerField = new JTextField();
        manufacturerField.setFont(new Font("Arial", Font.PLAIN, 12));
        manufacturerField.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        inputPanel.add(manufacturerField);

        JLabel costLabel = new JLabel("Cost:");
        costLabel.setFont(new Font("Arial", Font.BOLD, 11));
        inputPanel.add(costLabel);
        costField = new JTextField();
        costField.setFont(new Font("Arial", Font.PLAIN, 12));
        costField.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        inputPanel.add(costField);

        centerPanel.add(inputPanel, BorderLayout.WEST);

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

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 15));
        buttonPanel.setBackground(lightGray);
        buttonPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(primaryColor, 2), 
            "Operations", 0, 0, 
            new Font("Arial", Font.BOLD, 12), primaryColor));

        createBtn = createStyledButton("➕ Create", successColor);
        createBtn.addActionListener(e -> createProduct());
        buttonPanel.add(createBtn);

        readBtn = createStyledButton("🔍 Read by ID", primaryColor);
        readBtn.addActionListener(e -> readProduct());
        buttonPanel.add(readBtn);

        readAllBtn = createStyledButton("📋 Read All", primaryColor);
        readAllBtn.addActionListener(e -> readAllProducts());
        buttonPanel.add(readAllBtn);

        updateBtn = createStyledButton("✏️ Update", new Color(241, 196, 15));
        updateBtn.addActionListener(e -> updateProduct());
        buttonPanel.add(updateBtn);

        deleteBtn = createStyledButton("🗑️ Delete", dangerColor);
        deleteBtn.addActionListener(e -> deleteProduct());
        buttonPanel.add(deleteBtn);

        clearBtn = createStyledButton("🔄 Clear", new Color(149, 165, 166));
        clearBtn.addActionListener(e -> clearFields());
        buttonPanel.add(clearBtn);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);

        String welcomeMsg = "╔════════════════════════════════════════════════════════════╗\n" +
                            "║     Welcome to Product Manager!                            ║\n" +
                            "╚════════════════════════════════════════════════════════════╝\n\n" +
                            "🛍️ INSTRUCTIONS:\n" +
                            "  ➕ Create   - Add new product (enter Name, Manufacturer, Cost)\n" +
                            "  🔍 Read    - Fetch specific product (enter ID)\n" +
                            "  📋 Read All - Display all products\n" +
                            "  ✏️ Update  - Modify product (enter ID, new Name, Manufacturer, Cost)\n" +
                            "  🗑️ Delete  - Remove product (enter ID)\n" +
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

    private JLabel createHeaderLogoLabel() {
        String logoPath = "assets/images/logo.png";
        File logoFile = new File(logoPath);

        if (logoFile.exists()) {
            ImageIcon icon = new ImageIcon(logoPath);
            Image scaled = icon.getImage().getScaledInstance(44, 44, Image.SCALE_SMOOTH);
            JLabel logoLabel = new JLabel(new ImageIcon(scaled));
            logoLabel.setPreferredSize(new Dimension(48, 48));
            return logoLabel;
        }

        JLabel fallbackLabel = new JLabel("VNR");
        fallbackLabel.setForeground(Color.WHITE);
        fallbackLabel.setFont(new Font("Arial", Font.BOLD, 16));
        return fallbackLabel;
    }

    private Color darkenColor(Color c) {
        return new Color(Math.max(c.getRed() - 30, 0), 
                         Math.max(c.getGreen() - 30, 0), 
                         Math.max(c.getBlue() - 30, 0));
    }

    private void createProduct() {
        if (productNameField.getText().isEmpty() || manufacturerField.getText().isEmpty() || costField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Product Name, Manufacturer, and Cost", "⚠️ Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            double cost = Double.parseDouble(costField.getText());
            Session session = factory.openSession();
            session.beginTransaction();

            Product product = new Product();
            product.setProductName(productNameField.getText());
            product.setManufacturer(manufacturerField.getText());
            product.setCost(cost);
            session.persist(product);

            session.getTransaction().commit();
            session.close();

            displayArea.setText("✅ Product created successfully!\n\n" +
                    "ID: " + product.getId() + "\n" +
                    "Product Name: " + product.getProductName() + "\n" +
                    "Manufacturer: " + product.getManufacturer() + "\n" +
                    "Cost: $" + String.format("%.2f", product.getCost()) + "\n\n" +
                    "Check H2 Console to see the data!");
            clearFields();
        } catch (NumberFormatException e) {
            displayArea.setText("❌ Invalid cost format. Please enter a number.");
        } catch (Exception e) {
            displayArea.setText("❌ Error creating product:\n" + e.getMessage());
        }
    }

    private void readProduct() {
        if (idField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Product ID", "⚠️ Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            int id = Integer.parseInt(idField.getText());
            Session session = factory.openSession();
            session.beginTransaction();

            Product product = session.get(Product.class, id);
            if (product != null) {
                displayArea.setText("✅ Product Found!\n\n" +
                        "ID: " + product.getId() + "\n" +
                        "Product Name: " + product.getProductName() + "\n" +
                        "Manufacturer: " + product.getManufacturer() + "\n" +
                        "Cost: $" + String.format("%.2f", product.getCost()));
            } else {
                displayArea.setText("❌ Product not found with ID: " + id);
            }

            session.getTransaction().commit();
            session.close();
        } catch (NumberFormatException e) {
            displayArea.setText("❌ Invalid ID format. Please enter a number.");
        } catch (Exception e) {
            displayArea.setText("❌ Error reading product:\n" + e.getMessage());
        }
    }

    private void readAllProducts() {
        try {
            Session session = factory.openSession();
            session.beginTransaction();

            List<Product> products = session.createQuery("from Product", Product.class).getResultList();

            if (products.isEmpty()) {
                displayArea.setText("❌ No products found in the database.");
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append("✅ Total Products: ").append(products.size()).append("\n\n");
                sb.append("╔════════════════════════════════════════════════╗\n");
                for (Product product : products) {
                    sb.append("ID: ").append(product.getId()).append("\n");
                    sb.append("Product Name: ").append(product.getProductName()).append("\n");
                    sb.append("Manufacturer: ").append(product.getManufacturer()).append("\n");
                    sb.append("Cost: $").append(String.format("%.2f", product.getCost())).append("\n");
                    sb.append("────────────────────────────────────────────────\n");
                }
                sb.append("╚════════════════════════════════════════════════╝");
                displayArea.setText(sb.toString());
            }

            session.getTransaction().commit();
            session.close();
        } catch (Exception e) {
            displayArea.setText("❌ Error reading all products:\n" + e.getMessage());
        }
    }

    private void updateProduct() {
        if (idField.getText().isEmpty() || productNameField.getText().isEmpty() || manufacturerField.getText().isEmpty() || costField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter ID, Product Name, Manufacturer, and Cost", "⚠️ Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            int id = Integer.parseInt(idField.getText());
            double cost = Double.parseDouble(costField.getText());
            Session session = factory.openSession();
            session.beginTransaction();

            Product product = session.get(Product.class, id);
            if (product != null) {
                String oldName = product.getProductName();
                String oldManufacturer = product.getManufacturer();
                double oldCost = product.getCost();

                product.setProductName(productNameField.getText());
                product.setManufacturer(manufacturerField.getText());
                product.setCost(cost);
                session.merge(product);

                session.getTransaction().commit();
                displayArea.setText("✅ Product updated successfully!\n\n" +
                        "ID: " + product.getId() + "\n\n" +
                        "Old Name: " + oldName + "\n" +
                        "New Name: " + product.getProductName() + "\n\n" +
                        "Old Manufacturer: " + oldManufacturer + "\n" +
                        "New Manufacturer: " + product.getManufacturer() + "\n\n" +
                        "Old Cost: $" + String.format("%.2f", oldCost) + "\n" +
                        "New Cost: $" + String.format("%.2f", product.getCost()) + "\n\n" +
                        "Check H2 Console to see the changes!");
                clearFields();
            } else {
                displayArea.setText("❌ Product not found with ID: " + id);
            }

            session.close();
        } catch (NumberFormatException e) {
            displayArea.setText("❌ Invalid format. Please enter correct ID and Cost (numbers).");
        } catch (Exception e) {
            displayArea.setText("❌ Error updating product:\n" + e.getMessage());
        }
    }

    private void deleteProduct() {
        if (idField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Product ID", "⚠️ Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            int id = Integer.parseInt(idField.getText());
            Session session = factory.openSession();
            session.beginTransaction();

            Product product = session.get(Product.class, id);
            if (product != null) {
                String deletedName = product.getProductName();
                double deletedCost = product.getCost();
                session.remove(product);
                session.getTransaction().commit();

                displayArea.setText("✅ Product deleted successfully!\n\n" +
                        "Deleted Product:\n" +
                        "ID: " + id + "\n" +
                        "Product Name: " + deletedName + "\n" +
                        "Cost: $" + String.format("%.2f", deletedCost) + "\n\n" +
                        "Check H2 Console to see the database updated!");
                clearFields();
            } else {
                displayArea.setText("❌ Product not found with ID: " + id);
            }

            session.close();
        } catch (NumberFormatException e) {
            displayArea.setText("❌ Invalid ID format. Please enter a number.");
        } catch (Exception e) {
            displayArea.setText("❌ Error deleting product:\n" + e.getMessage());
        }
    }

    private void clearFields() {
        idField.setText("");
        productNameField.setText("");
        manufacturerField.setText("");
        costField.setText("");
    }
}
