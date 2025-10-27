package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import model.Patient;
import manager.DatabaseManager;

public class QueueDisplayPanel extends JPanel {
    private DatabaseManager dbManager;
    private JTable table;
    private DefaultTableModel tableModel;

    public QueueDisplayPanel(DatabaseManager dbManager) {
        this.dbManager = dbManager;
        setLayout(new BorderLayout());
        initializeComponents();
        refreshTable();
    }

    private void initializeComponents() {
        String[] cols = new String[] {"Department", "Token", "Name", "Status", "Created At"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        JButton refreshBtn = new JButton("Refresh");
        refreshBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                refreshTable();
            }
        });
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.add(refreshBtn);
        add(bottom, BorderLayout.SOUTH);
    }

    public void refreshTable() {
        tableModel.setRowCount(0);
        List<String> departments = dbManager.getDepartments();
        for (String dept : departments) {
            List<Patient> queue = dbManager.getWaitingPatients(dept);
            if (queue.isEmpty()) {
                // show empty row for department
                tableModel.addRow(new Object[] {dept, "", "", "", ""});
            } else {
                for (Patient p : queue) {
                    tableModel.addRow(new Object[] {
                        dept,
                        p.getToken(),
                        p.getName(),
                        p.getStatus(),
                        p.getCreatedAt() != null ? p.getCreatedAt().toString() : ""
                    });
                }
            }
        }
    }
}