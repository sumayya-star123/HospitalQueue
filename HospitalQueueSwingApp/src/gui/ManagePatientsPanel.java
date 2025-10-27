package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import manager.DatabaseManager;
import model.Patient;

public class ManagePatientsPanel extends JPanel {
    private DatabaseManager dbManager;
    private JTable table;
    private DefaultTableModel tableModel;

    public ManagePatientsPanel(DatabaseManager dbManager) {
        this.dbManager = dbManager;
        setLayout(new BorderLayout());
        initialize();
        refresh();
    }

    private void initialize() {
        String[] cols = new String[] {"ID", "Token", "Name", "Department", "Status", "Created At", "Served At"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(tableModel);
        JScrollPane sp = new JScrollPane(table);
        add(sp, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton refreshBtn = new JButton("Refresh");
        JButton deleteBtn = new JButton("Delete Selected");

        refreshBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) { refresh(); }
        });

        deleteBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) { deleteSelected(); }
        });

        bottom.add(refreshBtn);
        bottom.add(deleteBtn);
        add(bottom, BorderLayout.SOUTH);
    }

    public void refresh() {
        tableModel.setRowCount(0);
        List<Patient> all = dbManager.getAllPatients();
        for (Patient p : all) {
            tableModel.addRow(new Object[] {
                p.getId(), p.getToken(), p.getName(), p.getDepartment(), p.getStatus(),
                p.getCreatedAt() != null ? p.getCreatedAt().toString() : "",
                p.getServedAt() != null ? p.getServedAt().toString() : ""
            });
        }
    }

    private void deleteSelected() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a patient to delete.", "No selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int modelRow = table.convertRowIndexToModel(row);
        Object idObj = tableModel.getValueAt(modelRow, 0);
        if (idObj == null) return;
        int id = Integer.parseInt(idObj.toString());
        int confirm = JOptionPane.showConfirmDialog(this, "Delete this patient?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            if (dbManager.deletePatient(id)) {
                JOptionPane.showMessageDialog(this, "Deleted.", "OK", JOptionPane.INFORMATION_MESSAGE);
                refresh();
            } else {
                JOptionPane.showMessageDialog(this, "Delete failed.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
