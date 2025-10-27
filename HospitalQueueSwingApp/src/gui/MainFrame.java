package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import manager.DatabaseManager;
import manager.PatientManager;

public class MainFrame extends JFrame {
    private JTabbedPane tabbedPane;

    public MainFrame() {
        setTitle("Hospital Queue Management System");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        DatabaseManager dbManager = new DatabaseManager();
        dbManager.connect();
        PatientManager patientManager = new PatientManager(dbManager);

    tabbedPane = new JTabbedPane();

    // Create and add panels
    tabbedPane.addTab("Register Patient", new RegisterPatientPanel(patientManager));
    tabbedPane.addTab("Serve Patient", new ServePatientPanel(patientManager));
    tabbedPane.addTab("Display Queues", new QueueDisplayPanel(dbManager));
    tabbedPane.addTab("Manage Patients", new ManagePatientsPanel(dbManager));

        add(tabbedPane, BorderLayout.CENTER);

        // Create menu bar
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        fileMenu.add(exitItem);
        menuBar.add(fileMenu);
        setJMenuBar(menuBar);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainFrame mainFrame = new MainFrame();
            mainFrame.setVisible(true);
        });
    }
}