package com.weber.cs3230.adminapp;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class AlexaAdminApp {
    private static final String USERNAME = "admin";
    private static final String PASSWORD = "password";
    private static final List<Intent> intents = new ArrayList<>();
    private static final long lastClickTime = System.currentTimeMillis();

    public static void main(String[] args) {
        SwingUtilities.invokeLater(AlexaAdminApp::showLoginDialog);
    }

    private static void showLoginDialog() {
        JDialog loginDialog = new JDialog();
        loginDialog.setTitle("Login");
        loginDialog.setModal(true);
        loginDialog.setPreferredSize(new Dimension(200, 100));

        JPanel panel = new JPanel(new GridLayout(3, 2));
        JTextField usernameField = new JTextField();
        JPasswordField passwordField = new JPasswordField();
        panel.add(new JLabel("Username:"));
        panel.add(usernameField);
        panel.add(new JLabel("Password:"));
        panel.add(passwordField);

        JButton loginButton = new JButton("Login");
        loginButton.addActionListener(e -> {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());

            if (USERNAME.equals(username) && PASSWORD.equals(password)) {
                loginDialog.dispose();
                showMainFrame();
                startLockoutThread();
            } else {
                JOptionPane.showMessageDialog(loginDialog, "Invalid credentials", "Error", JOptionPane.WARNING_MESSAGE);
            }
        });

        passwordField.addActionListener(e -> loginButton.doClick());

        panel.add(loginButton);
        loginDialog.add(panel);
        loginDialog.pack();
        loginDialog.setVisible(true);
    }

    private static void startLockoutThread() {
        Thread lockoutThread = new Thread(() -> {
            while (true) {
                try {
                    Thread.sleep(30_000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                if (System.currentTimeMillis() - lastClickTime >= 10 * 60 * 1000) {
                    SwingUtilities.invokeLater(() -> {
                        JOptionPane.showMessageDialog(null, "You need to sign in again.", "Warning", JOptionPane.WARNING_MESSAGE);
                        showLoginDialog();
                    });
                    break;
                }
            }
        });
        lockoutThread.start();
    }

    private static void showMainFrame() {
        JFrame mainFrame = new JFrame("Alexa Admin Utility");
        mainFrame.setPreferredSize(new Dimension(600, 500));
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        AlexaAdminUI adminUI = new AlexaAdminUI(intents);
        mainFrame.add(adminUI.createMainPanel());
        mainFrame.pack();
        mainFrame.setVisible(true);
    }
}
