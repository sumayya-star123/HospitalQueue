package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import manager.PatientManager;
import manager.DatabaseManager;
import model.Patient;

public class ServePatientPanel extends JPanel {
    private PatientManager patientManager;
    private DatabaseManager dbManager;

    public ServePatientPanel(PatientManager patientManager) {
        this.patientManager = patientManager;
        this.dbManager = patientManager.getDbManager();
        setLayout(new BorderLayout());

        // Department selection
        departmentComboBox = new JComboBox<>();
        loadDepartments();
        add(departmentComboBox, BorderLayout.NORTH);

        // Patient display area
        patientDisplayArea = new JTextArea(10, 30);
        patientDisplayArea.setEditable(false);
        add(new JScrollPane(patientDisplayArea), BorderLayout.CENTER);

        // Serve button
        serveButton = new JButton("Serve Next Patient");
        serveButton.addActionListener(new ServeButtonListener());
        add(serveButton, BorderLayout.SOUTH);
    }

    private JComboBox<String> departmentComboBox;
    private JTextArea patientDisplayArea;
    private JButton serveButton;

    private void loadDepartments() {
        List<String> departments = dbManager.getDepartments();
        for (String dept : departments) {
            departmentComboBox.addItem(dept);
        }
    }

    private class ServeButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String selectedDepartment = (String) departmentComboBox.getSelectedItem();
            serveNextPatient(selectedDepartment);
        }
    }

    private void serveNextPatient(String selectedDepartment) {
        Patient nextPatient = dbManager.getNextWaitingPatient(selectedDepartment);
        if (nextPatient != null) {
            dbManager.updatePatientToServed(nextPatient.getId());
            patientDisplayArea.setText("Now Serving: " + nextPatient);
        } else {
            patientDisplayArea.setText("No patients waiting in " + selectedDepartment + ".");
        }
    }
}