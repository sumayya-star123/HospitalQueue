package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import manager.PatientManager;
import manager.DatabaseManager;

public class RegisterPatientPanel extends JPanel {
    private JTextField nameField;
    private JComboBox<String> departmentComboBox;
    private JButton registerButton;
    private PatientManager patientManager;
    private DatabaseManager dbManager;

    public RegisterPatientPanel(PatientManager patientManager) {
        this.patientManager = patientManager;
        this.dbManager = patientManager.getDbManager(); // Add a getter in PatientManager
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel nameLabel = new JLabel("Patient Name:");
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(nameLabel, gbc);

        nameField = new JTextField(20);
        gbc.gridx = 1;
        add(nameField, gbc);

        JLabel departmentLabel = new JLabel("Select Department:");
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(departmentLabel, gbc);

        departmentComboBox = new JComboBox<>();
        gbc.gridx = 1;
        add(departmentComboBox, gbc);

        registerButton = new JButton("Register Patient");
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        add(registerButton, gbc);

        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                registerPatient();
            }
        });

        loadDepartments();
    }

    private void loadDepartments() {
        List<String> departments = dbManager.getDepartments();
        for (String dept : departments) {
            departmentComboBox.addItem(dept);
        }
    }

    private void registerPatient() {
        String name = nameField.getText().trim();
        String department = (String) departmentComboBox.getSelectedItem();

        if (name.isEmpty() || department == null) {
            JOptionPane.showMessageDialog(this, "Please enter a valid name and select a department.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String token = dbManager.generateToken(department);
        if (dbManager.insertPatient(token, name, department)) {
            JOptionPane.showMessageDialog(this, "✅ Registered! Token: " + token, "Success", JOptionPane.INFORMATION_MESSAGE);
            nameField.setText("");
        } else {
            JOptionPane.showMessageDialog(this, "❌ Registration failed!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}