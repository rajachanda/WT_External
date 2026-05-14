package com.test;

import javax.swing.SwingUtilities;

import org.h2.tools.Server;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class App {
    public static void main(String[] args) {
        // Suppress deprecation warnings
        System.setProperty("sun.reflect.noInflation", "true");

        var cfgUrl = App.class.getClassLoader().getResource("hibernate.cfg.xml");
        if (cfgUrl == null) {
            throw new IllegalStateException("hibernate.cfg.xml not found on classpath");
        }

        SessionFactory factory = new Configuration()
            .configure(cfgUrl)
            .buildSessionFactory();

        // Start H2 Console Server
        try {
            Server server = Server.createWebServer("-webPort", "8082");
            server.start();
            System.out.println("✓ H2 Console started at http://localhost:8082");
            System.out.println("✓ JDBC URL: jdbc:h2:mem:librarydb");
            System.out.println("✓ Username: sa");
            System.out.println("✓ Password: (leave empty)");
        } catch (Exception e) {
            System.err.println("Warning: Could not start H2 Console: " + e.getMessage());
        }

        // Launch GUI on Event Dispatch Thread
        SwingUtilities.invokeLater(() -> new ProductManagerUI(factory));
    }
}