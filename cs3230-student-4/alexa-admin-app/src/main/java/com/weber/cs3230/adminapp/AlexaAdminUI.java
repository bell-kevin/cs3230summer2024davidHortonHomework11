package com.weber.cs3230.adminapp;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class AlexaAdminUI {
    private JTable table;
    private DefaultTableModel model;
    private List<Intent> intents;

    public AlexaAdminUI(List<Intent> intents) {
        this.intents = intents;
        this.model = new DefaultTableModel(getTableData(), new String[]{"Intent Name", "Answers", "Date Added"});
        this.table = new JTable(model);
    }

    public JComponent createMainPanel() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(new JLabel("Kevin's Alexa Admin Utility"), BorderLayout.NORTH);
        mainPanel.add(createTablePanel(), BorderLayout.CENTER);
        mainPanel.add(createButtonPanel(), BorderLayout.SOUTH);
        return mainPanel;
    }

    private JComponent createTablePanel() {
        JScrollPane scrollPane = new JScrollPane(table);
        table.setFillsViewportHeight(true);
        return scrollPane;
    }

    private JComponent createButtonPanel() {
        JPanel buttonPanel = new JPanel();
        JButton addButton = new JButton("Add Row");
        addButton.addActionListener(e -> addRow());
        buttonPanel.add(addButton);

        JButton deleteButton = new JButton("Delete Selected Row");
        deleteButton.addActionListener(e -> deleteRow());
        buttonPanel.add(deleteButton);

        JButton editButton = new JButton("Edit Selected Intent");
        editButton.addActionListener(e -> editRow());
        buttonPanel.add(editButton);

        JButton editAnswerButton = new JButton("Edit Selected Answer");
        editAnswerButton.addActionListener(e -> editAnswers());
        buttonPanel.add(editAnswerButton);

        return buttonPanel;
    }

    private void addRow() {
        String intentName = JOptionPane.showInputDialog("Enter Intent Name");
        String answer = JOptionPane.showInputDialog("Enter Answer");
        if (intentName != null && answer != null) {
            intents.add(new Intent(intentName, answer, getCurrentDate()));
            model.setDataVector(getTableData(), new String[]{"Intent Name", "Answers", "Date Added"});
        }
    }

    private void deleteRow() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow != -1) {
            intents.remove(selectedRow);
            model.setDataVector(getTableData(), new String[]{"Intent Name", "Date Added"});
        }
    }

    private void editRow() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow != -1) {
            String intentName = JOptionPane.showInputDialog("Enter New Intent Name");
            if (intentName != null) {
                intents.get(selectedRow).setName(intentName);
                model.setDataVector(getTableData(), new String[]{"Intent Name", "Answers", "Date Added"});
            }
        }
    }

    private void editAnswers() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow != -1) {
            String newAnswer = JOptionPane.showInputDialog("Enter New Answer");
            if (newAnswer != null) {
                intents.get(selectedRow).setAnswer(newAnswer);
                model.setDataVector(getTableData(), new String[]{"Intent Name", "Answers", "Date Added"});
            }
        }
    }

    private Object[][] getTableData() {
        Object[][] data = new Object[intents.size()][3];
        for (int i = 0; i < intents.size(); i++) {
            data[i][0] = intents.get(i).getName();
            data[i][1] = intents.get(i).getAnswer();
            data[i][2] = intents.get(i).getDateAdded();
        }
        return data;
    }

    private String getCurrentDate() {
        SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/yyyy");
        Date date = new Date();
        return formatter.format(date);
    }
}
