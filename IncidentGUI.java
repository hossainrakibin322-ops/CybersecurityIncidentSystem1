package cybersecurity;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class IncidentGUI extends JFrame {
    private final IncidentManager manager;
    private final Admin admin;
    private final Analyst analyst;

    private JTable incidentTable;
    private DefaultTableModel tableModel;
    private JTextArea reportArea;

    // Input fields
    private JComboBox<String> typeBox;
    private JTextField titleField;
    private JTextField systemsField;
    private JTextField detailsField;
    private JTextField recordsField;

    public IncidentGUI() {
        manager = new IncidentManager();
        admin = new Admin("Rakib");
        analyst = new Analyst("Rafi");

        setTitle("Cybersecurity Incident Management System");
        setSize(950, 620);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // 1. Top Header Panel
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(30, 41, 59));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(12, 15, 12, 15));

        JLabel titleLabel = new JLabel("CYBERSECURITY INCIDENT MANAGEMENT SYSTEM");
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 16));

        JLabel userLabel = new JLabel("Logged in: " + admin.getName() + " (Admin) | Analyst: " + analyst.getName());
        userLabel.setForeground(new Color(148, 163, 184));
        userLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));

        headerPanel.add(titleLabel, BorderLayout.WEST);
        headerPanel.add(userLabel, BorderLayout.EAST);
        add(headerPanel, BorderLayout.NORTH);

        // 2. Left Panel: Create New Incident Form
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBorder(BorderFactory.createTitledBorder("Create New Incident"));
        formPanel.setPreferredSize(new Dimension(280, 0));

        typeBox = new JComboBox<>(new String[]{"Malware", "Phishing", "Data Breach"});
        titleField = new JTextField();
        systemsField = new JTextField("1");
        detailsField = new JTextField();
        recordsField = new JTextField("0");

        formPanel.add(createLabeledField("Incident Type:", typeBox));
        formPanel.add(createLabeledField("Incident Title:", titleField));
        formPanel.add(createLabeledField("Affected Systems:", systemsField));
        formPanel.add(createLabeledField("Short Details:", detailsField));
        formPanel.add(createLabeledField("Records Affected:", recordsField));

        JButton createBtn = new JButton("Create Incident");
        createBtn.setBackground(new Color(37, 99, 235));
        createBtn.setForeground(Color.WHITE);
        createBtn.setFocusPainted(false);
        createBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        createBtn.addActionListener(e -> handleCreateIncident());

        formPanel.add(Box.createVerticalStrut(10));
        formPanel.add(createBtn);
        formPanel.add(Box.createVerticalGlue());

        add(formPanel, BorderLayout.WEST);

        // 3. Center Panel: Incident Table + Report Viewer
        JSplitPane centerSplit = new JSplitPane(JSplitPane.VERTICAL_SPLIT);
        centerSplit.setResizeWeight(0.55);

        String[] columns = {"ID", "Category", "Title", "Systems", "Severity", "Status", "Assigned To"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        incidentTable = new JTable(tableModel);
        incidentTable.setRowHeight(24);
        incidentTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane tableScroll = new JScrollPane(incidentTable);
        tableScroll.setBorder(BorderFactory.createTitledBorder("All Recorded Incidents"));

        reportArea = new JTextArea();
        reportArea.setEditable(false);
        reportArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        JScrollPane reportScroll = new JScrollPane(reportArea);
        reportScroll.setBorder(BorderFactory.createTitledBorder("Incident Report & History"));

        centerSplit.setTopComponent(tableScroll);
        centerSplit.setBottomComponent(reportScroll);
        add(centerSplit, BorderLayout.CENTER);

        // 4. Bottom Panel: Action Buttons
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 10));
        actionPanel.setBorder(BorderFactory.createEtchedBorder());

        JButton assignBtn = new JButton("Assign to Analyst (" + analyst.getName() + ")");
        JButton statusBtn = new JButton("Update Status");
        JButton reportBtn = new JButton("Generate Report");
        JButton deleteBtn = new JButton("Delete Incident");
        deleteBtn.setForeground(Color.RED);

        assignBtn.addActionListener(e -> handleAssignIncident());
        statusBtn.addActionListener(e -> handleUpdateStatus());
        reportBtn.addActionListener(e -> handleShowReport());
        deleteBtn.addActionListener(e -> handleDeleteIncident());

        actionPanel.add(assignBtn);
        actionPanel.add(statusBtn);
        actionPanel.add(reportBtn);
        actionPanel.add(deleteBtn);

        add(actionPanel, BorderLayout.SOUTH);
    }

    private JPanel createLabeledField(String labelText, JComponent field) {
        JPanel panel = new JPanel(new BorderLayout(5, 3));
        panel.setBorder(BorderFactory.createEmptyBorder(5, 8, 5, 8));
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 55));
        panel.add(new JLabel(labelText), BorderLayout.NORTH);
        panel.add(field, BorderLayout.CENTER);
        return panel;
    }

    private void handleCreateIncident() {
        try {
            String type = (String) typeBox.getSelectedItem();
            String title = titleField.getText();
            int systems = Integer.parseInt(systemsField.getText().trim());
            String details = detailsField.getText();
            int records = Integer.parseInt(recordsField.getText().trim());

            SecurityIncident incident = new SecurityIncident(type, title, systems, details, records);
            manager.addIncident(incident, admin);

            // Clear fields & refresh table
            titleField.setText("");
            systemsField.setText("1");
            detailsField.setText("");
            recordsField.setText("0");

            refreshTable(incident);
            JOptionPane.showMessageDialog(this, "Incident created! ID: " + incident.getId());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Affected Systems and Records must be valid numbers.", "Input Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private Integer getSelectedIncidentId() {
        int selectedRow = incidentTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select an incident from the table first.");
            return null;
        }
        return (Integer) tableModel.getValueAt(selectedRow, 0);
    }

    private void handleAssignIncident() {
        Integer id = getSelectedIncidentId();
        if (id == null) return;

        try {
            manager.assignIncident(id, analyst.getName(), admin);
            updateRowData(id);
            JOptionPane.showMessageDialog(this, "Incident #" + id + " assigned to " + analyst.getName());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleUpdateStatus() {
        Integer id = getSelectedIncidentId();
        if (id == null) return;

        String[] statuses = {Incident.OPEN, Incident.INVESTIGATING, Incident.CLOSED};
        String chosen = (String) JOptionPane.showInputDialog(
                this, "Select new status:", "Update Status",
                JOptionPane.QUESTION_MESSAGE, null, statuses, statuses[1]);

        if (chosen != null) {
            try {
                manager.changeStatus(id, chosen, analyst);
                updateRowData(id);
                handleShowReport();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void handleShowReport() {
        Integer id = getSelectedIncidentId();
        if (id == null) return;

        Incident inc = manager.findIncident(id);
        if (inc != null) {
            reportArea.setText(inc.generateReport());
        }
    }

    private void handleDeleteIncident() {
        Integer id = getSelectedIncidentId();
        if (id == null) return;

        int confirm = JOptionPane.showConfirmDialog(this, "Delete incident #" + id + "?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                manager.deleteIncident(id, admin);
                int row = incidentTable.getSelectedRow();
                tableModel.removeRow(row);
                reportArea.setText("");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void refreshTable(Incident inc) {
        tableModel.addRow(new Object[]{
                inc.getId(),
                inc.getCategory(),
                inc.getTitle(),
                inc.getAffectedSystems(),
                inc.getSeverityScore() + "/10",
                inc.getStatus(),
                inc.getAssignedTo()
        });
    }

    private void updateRowData(int id) {
        Incident inc = manager.findIncident(id);
        if (inc == null) return;

        for (int i = 0; i < tableModel.getRowCount(); i++) {
            if ((int) tableModel.getValueAt(i, 0) == id) {
                tableModel.setValueAt(inc.getStatus(), i, 5);
                tableModel.setValueAt(inc.getAssignedTo(), i, 6);
                break;
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new IncidentGUI().setVisible(true);
        });
    }
}
