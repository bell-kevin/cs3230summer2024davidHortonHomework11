package com.weber.cs3230.adminapp;

import javax.swing.*;
import java.awt.*;

public class LoginDialog extends JDialog {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;

    public LoginDialog() {
        setTitle("Login");
        setModal(true);
        setPreferredSize(new Dimension(200, 100));
        JPanel panel = new JPanel(new GridLayout(3, 2));
        usernameField = new JTextField();
        passwordField = new JPasswordField();
        panel.add(new JLabel("Username:"));
        panel.add(usernameField);
        panel.add(new JLabel("Password:"));
        panel.add(passwordField);
        loginButton = AlexaAdminApp.createLoginButton(this, usernameField, passwordField);
        panel.add(loginButton);
        add(panel);
        pack();
        setLocationRelativeTo(null);
    }
}
