package ui;

import controller.StudentController;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import model.InvalidStudentException;
import model.PostgraduateStudent;
import model.Student;
import model.UndergraduateStudent;

public class StudentFrame extends JFrame {

    private final StudentController controller;

    private JComboBox<String> typeComboBox;
    private JTextField idField;
    private JTextField nameField;
    private JTextField baseFeeField;
    private JLabel detailLabel;
    private JTextField detailField;

    private JButton addButton;
    private JButton updateButton;
    private JButton calculateFeeButton;
    private JButton deleteButton;
    private JButton clearButton;

    private JLabel statusLabel;
    private DefaultTableModel tableModel;
    private JTable studentTable;

    public StudentFrame(StudentController controller) {
        super("Student Management System");
        this.controller = controller;

        setLayout(new BorderLayout(10, 10));

        add(buildHeaderPanel(), BorderLayout.NORTH);
        add(buildFormWrapper(), BorderLayout.WEST);

        String[] columns = {"ID", "Name", "Type", "Detail", "Base Fee"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        studentTable = new JTable(tableModel);
        studentTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(studentTable), BorderLayout.CENTER);

        add(buildBottomPanel(), BorderLayout.SOUTH);

        attachListeners();
        refreshTable();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(850, 480);
        setLocationRelativeTo(null);
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (Student s : controller.getStudents()) {
            String type = (s instanceof UndergraduateStudent) ? "Undergraduate" : "Postgraduate";
            Object[] row = {
                    s.getStudentId(),
                    s.getName(),
                    type,
                    s.getAdditionalDetails(),
                    String.format("%.2f", s.getBaseFee())
            };
            tableModel.addRow(row);
        }
    }

    private JPanel buildHeaderPanel() {
        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        JLabel titleLabel = new JLabel("Student Management System");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        headerPanel.add(titleLabel);
        return headerPanel;
    }

    private JPanel buildFormWrapper() {
        JPanel wrapper = new JPanel(new BorderLayout(5, 10));
        wrapper.setBorder(BorderFactory.createTitledBorder("Student Details"));

        JPanel fieldsPanel = new JPanel(new GridLayout(5, 2, 8, 8));

        fieldsPanel.add(new JLabel("Type:"));
        typeComboBox = new JComboBox<>(new String[]{"Undergraduate", "Postgraduate"});
        fieldsPanel.add(typeComboBox);

        fieldsPanel.add(new JLabel("Student ID:"));
        idField = new JTextField(12);
        fieldsPanel.add(idField);

        fieldsPanel.add(new JLabel("Full Name:"));
        nameField = new JTextField(12);
        fieldsPanel.add(nameField);

        fieldsPanel.add(new JLabel("Base Fee:"));
        baseFeeField = new JTextField(12);
        fieldsPanel.add(baseFeeField);

        detailLabel = new JLabel("Credits (1-24):");
        fieldsPanel.add(detailLabel);
        detailField = new JTextField(12);
        fieldsPanel.add(detailField);

        JPanel buttonsPanel = new JPanel(new GridLayout(1, 2, 8, 0));
        addButton = new JButton("Add");
        updateButton = new JButton("Update");
        buttonsPanel.add(addButton);
        buttonsPanel.add(updateButton);

        wrapper.add(fieldsPanel, BorderLayout.NORTH);
        wrapper.add(buttonsPanel, BorderLayout.CENTER);

        JPanel outerPanel = new JPanel(new BorderLayout());
        outerPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 0));
        outerPanel.add(wrapper, BorderLayout.NORTH);
        return outerPanel;
    }

    private JPanel buildBottomPanel() {
        JPanel bottomPanel = new JPanel(new BorderLayout(10, 5));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(5, 15, 10, 15));

        statusLabel = new JLabel("Ready");
        bottomPanel.add(statusLabel, BorderLayout.WEST);

        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        calculateFeeButton = new JButton("Calculate Fee");
        deleteButton = new JButton("Delete");
        clearButton = new JButton("Clear");

        actionPanel.add(calculateFeeButton);
        actionPanel.add(deleteButton);
        actionPanel.add(clearButton);

        bottomPanel.add(actionPanel, BorderLayout.EAST);
        return bottomPanel;
    }

    private void attachListeners() {
        typeComboBox.addActionListener(e -> updateDetailLabel());
        addButton.addActionListener(e -> onAddStudent());
        updateButton.addActionListener(e -> onUpdateStudent());
        calculateFeeButton.addActionListener(e -> onCalculateFee());
        deleteButton.addActionListener(e -> onDeleteStudent());
        //clearButton.addActionListener(e -> onClearForm());

        /*studentTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedRowIntoForm();
            }
        });*/
    }

    private void updateDetailLabel() {
        String selectedType = (String) typeComboBox.getSelectedItem();
        if ("Postgraduate".equals(selectedType)) {
            detailLabel.setText("Research Fee:");
        } else {
            detailLabel.setText("Credits (1-24):");
        }
    }

    private void onAddStudent() {
        try {
            String type = (String) typeComboBox.getSelectedItem();
            String id = idField.getText();
            String name = nameField.getText();
            String baseFeeText = baseFeeField.getText();
            String detailText = detailField.getText();

            controller.addStudent(type, id, name, baseFeeText, detailText);
            refreshTable();
            clearInputs();
            statusLabel.setText("Student added successfully.");
            JOptionPane.showMessageDialog(this, "Student added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (InvalidStudentException ex) {
            showErrorDialog(ex.getMessage());
        }
    }

    private void clearInputs() {
        typeComboBox.setSelectedIndex(0);
        typeComboBox.setEnabled(true);
        idField.setText("");
        idField.setEditable(true);
        nameField.setText("");
        baseFeeField.setText("");
        detailField.setText("");
        studentTable.clearSelection();
    }

    private void onUpdateStudent() {
        try {
            String id = idField.getText();
            String name = nameField.getText();
            String baseFeeText = baseFeeField.getText();
            String detailText = detailField.getText();

            controller.updateStudent(id, name, baseFeeText, detailText);
            refreshTable();
            clearInputs();
            statusLabel.setText("Student updated successfully.");
            JOptionPane.showMessageDialog(this, "Student updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (InvalidStudentException ex) {
            showErrorDialog(ex.getMessage());
        }
    }

    private void showErrorDialog(String message) {
        statusLabel.setText("Error: " + message);
        JOptionPane.showMessageDialog(this, message, "Input Error", JOptionPane.ERROR_MESSAGE);
    }

    private void onCalculateFee() {
        String selectedId = getSelectedStudentId();
        if (selectedId == null) {
            showErrorDialog("Please select a student from the table first.");
            return;
        }
        try {
            double totalFee = controller.getStudentTotalFee(selectedId);
            String message = String.format("Total Semester Fee for %s: $%.2f", selectedId, totalFee);
            statusLabel.setText(message);
            JOptionPane.showMessageDialog(this, message, "Total Semester Fee", JOptionPane.INFORMATION_MESSAGE);
        } catch (InvalidStudentException ex) {
            showErrorDialog(ex.getMessage());
        }
    }

    private String getSelectedStudentId() {
        int selectedRow = studentTable.getSelectedRow();
        if (selectedRow == -1) {
            return null;
        }
        return (String) tableModel.getValueAt(selectedRow, 0);
    }

    private void onDeleteStudent() {
        String selectedId = getSelectedStudentId();
        if (selectedId == null) {
            showErrorDialog("Please select a student from the table first.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete student " + selectedId + "?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                controller.deleteStudent(selectedId);
                refreshTable();
                clearInputs();
                statusLabel.setText("Student deleted successfully.");
            } catch (InvalidStudentException ex) {
                showErrorDialog(ex.getMessage());
            }
        }
    }
}
