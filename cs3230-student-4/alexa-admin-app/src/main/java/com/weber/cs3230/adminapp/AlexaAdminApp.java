package com.weber.cs3230.adminapp;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class AlexaAdminApp {
    private static final String USERNAME = "k";
    private static final String PASSWORD = "k";
    private static final List<Intent> intents = new ArrayList<>();
    private static JTable table;
    private static DefaultTableModel model;
    //private static final AtomicLong lastClickTime = new AtomicLong(System.currentTimeMillis());
    private static volatile long lastClickTime = System.currentTimeMillis();

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginDialog().setVisible(true));
    }

    private static void startLockoutThread() {
        new Thread(() -> {
            while (true) {
                try {
                    Thread.sleep(30_000);
                } catch (InterruptedException e){
                    e.printStackTrace();
                }
                if (System.currentTimeMillis() - lastClickTime >= 10 * 60 * 1000) {
                    SwingUtilities.invokeLater(() -> {
                        JOptionPane.showMessageDialog(null, "You need to sign in again.");
                        new LoginDialog().setVisible(true);
                    });
                    break;
                }
            }
        }).start();
    }

    static JComponent createMainPanel() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(new JLabel("Kevin's Alexa Admin Utility"), BorderLayout.NORTH);
        mainPanel.add(createTablePanel(), BorderLayout.CENTER);
        mainPanel.add(createButtonPanel(), BorderLayout.SOUTH);
        return mainPanel;
    }

    private static JComponent createTablePanel() {
        String[] columnNames = {"Intent Name", "Date Added"};
        model = new DefaultTableModel(getTableData(), columnNames);
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        table.setFillsViewportHeight(true);
        return scrollPane;
    }

    private static JButton createButton(String label, Runnable action) {
        JButton button = new JButton(label);
        button.addActionListener(e -> {
            lastClickTime = System.currentTimeMillis();
            action.run();
        });
        return button;
    }

    private static JComponent createButtonPanel() {
        JPanel buttonPanel = new JPanel();
        JButton addButton = createButton("Add Row", AlexaAdminApp::addRow);
        buttonPanel.add(addButton);
        JButton deleteButton = createButton("Delete Row", AlexaAdminApp::deleteRow);
        buttonPanel.add(deleteButton);
        JButton editIntentButton = createButton("Edit Intent", AlexaAdminApp::editIntent);
        buttonPanel.add(editIntentButton);
        JButton editAnswersButton = createButton("Edit Answers", AlexaAdminApp::editAnswers);
        buttonPanel.add(editAnswersButton);
        return buttonPanel;
    }

    public static JButton createLoginButton(JDialog loginDialog, JTextField usernameField, JPasswordField passwordField) {
        JButton loginButton = new JButton("Login");
        loginButton.addActionListener(e -> {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());
            if (USERNAME.equals(username) && PASSWORD.equals(password)) {
                loginDialog.dispose();
                new MainFrame().setVisible(true);
                startLockoutThread();
            } else {
                JOptionPane.showMessageDialog(loginDialog, "Invalid credentials", "Error", JOptionPane.WARNING_MESSAGE);
            }
        });
        passwordField.addActionListener(e -> loginButton.doClick());
        return loginButton;
    }

    private static JButton createEditButton() {
        JButton editButton = new JButton("Edit");
        return editButton;
    }

    private static void addRow() {
        String intentName = JOptionPane.showInputDialog("Enter Intent Name");
        if (intentName != null) {
            String currentDate = java.time.LocalDate.now().format(java.time.format.DateTimeFormatter.ofPattern("MM/dd/yyyy"));
            intents.add(new Intent(intentName, currentDate));
            model.setDataVector(getTableData(), new String[]{
                    "Intent Name", "Date Added"
            });
        }
    }

    private static void deleteRow() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow != -1) {
            intents.remove(selectedRow);
            model.setDataVector(getTableData(), new String[]{
                    "Intent Name", "Date Added"
            });
        }
    }

    private static void editIntent() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow != -1) {
            String newIntentName = JOptionPane.showInputDialog("Enter New Intent Name");
            if (newIntentName != null) {
                intents.get(selectedRow).setName(newIntentName);
                model.setDataVector(getTableData(), new String[]{
                        "Intent Name", "Date Added"
                });
            }
        }
    }

    private static void editAnswers() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow != -1) {
            Intent intent = intents.get(selectedRow);
            JDialog answerDialog = new JDialog();
            answerDialog.setTitle("Edit Answers");
            answerDialog.setModal(true);
            answerDialog.setPreferredSize(new Dimension(300, 400));
            DefaultListModel<String> listModel = new DefaultListModel<>();
            for (String answer : intent.getAnswers()) {
                listModel.addElement(answer);
            }
            JList<String> answerList = new JList<>(listModel);
            answerDialog.add(new JScrollPane(answerList), BorderLayout.CENTER);
            JPanel buttonPanel = new JPanel();
            JButton addButton = new JButton("Add");
            addButton.addActionListener(e -> {
                String newAnswer = JOptionPane.showInputDialog("Enter New Answer");
                if (newAnswer != null) {
                    listModel.addElement(newAnswer);
                    intent.getAnswers().add(newAnswer);
                }
            });
            buttonPanel.add(addButton);
            JButton deleteButton = new JButton("Delete");
            deleteButton.addActionListener(e -> {
                int selectedAnswerIndex = answerList.getSelectedIndex();
                if (selectedAnswerIndex != -1) {
                    listModel.remove(selectedAnswerIndex);
                    intent.getAnswers().remove(selectedAnswerIndex);
                }
            });
            buttonPanel.add(deleteButton);
            JButton editButton = createEditButton();
            buttonPanel.add(editButton);
            editButton.addActionListener(e -> {
                int selectedAnswerIndex = answerList.getSelectedIndex();
                if (selectedAnswerIndex != -1) {
                    String newAnswer = JOptionPane.showInputDialog("Enter New Answer", intent.getAnswers().get(selectedAnswerIndex));
                    if (newAnswer != null) {
                        listModel.set(selectedAnswerIndex, newAnswer);
                        intent.getAnswers().set(selectedAnswerIndex, newAnswer);
                    }
                }
            });
            buttonPanel.add(editButton);
            answerDialog.add(buttonPanel, BorderLayout.SOUTH);
            answerDialog.pack();
            answerDialog.setLocationRelativeTo(null);
            answerDialog.setVisible(true);
        }
    }

    private static Object[][] getTableData() {
        Object[][] data = new Object[intents.size()][2];
        for (int i = 0; i < intents.size(); i++) {
            data[i][0] = intents.get(i).getName();
            data[i][1] = intents.get(i).getDateAdded();
        }
        return data;
    }
}