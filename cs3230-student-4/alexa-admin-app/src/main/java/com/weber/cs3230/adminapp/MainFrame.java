package com.weber.cs3230.adminapp;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    public MainFrame() {
        setTitle("AlexaAdminUtility");
        setPreferredSize(new Dimension(500, 500));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        add(AlexaAdminApp.createMainPanel());
        pack();
        setLocationRelativeTo(null);
    }
}
