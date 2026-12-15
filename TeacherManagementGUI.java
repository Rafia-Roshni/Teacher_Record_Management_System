package ui;

import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.Teacher;
import service.TeacherService;

public class TeacherManagementGUI extends JFrame {
    private static final long serialVersionUID = 1L;

    private final TeacherService teacherService;
    private JTextField txtId, txtName, txtDepartment, txtDesignation, txtSalary, txtSearch;
    private DefaultTableModel tableModel;
    private JTable teacherTable;

    public TeacherManagementGUI() {
        teacherService = new TeacherService();
        initComponents();
        refreshTable(teacherService.getAllTeachers());
    }

    private void initComponents() {
        setTitle("Teacher Record Management System");
        setSize(820, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Top Title
        JLabel lblTitle = new JLabel("TEACHER RECORD MANAGEMENT SYSTEM", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10));
        add(lblTitle, BorderLayout.NORTH);

        // Left Form Panel
        JPanel formPanel = new JPanel(new GridLayout(6, 2, 8, 8));
        formPanel.setBorder(BorderFactory.createTitledBorder("Teacher Details"));
        formPanel.setPreferredSize(new Dimension(280, 0));

        txtId = new JTextField();
        txtName = new JTextField();
        txtDepartment = new JTextField();
        txtDesignation = new JTextField();
        txtSalary = new JTextField();

        formPanel.add(new JLabel("Teacher ID:"));
        formPanel.add(txtId);
        formPanel.add(new JLabel("Full Name:"));
        formPanel.add(txtName);
        formPanel.add(new JLabel("Department:"));
        formPanel.add(txtDepartment);
        formPanel.add(new JLabel("Designation:"));
        formPanel.add(txtDesignation);
        formPanel.add(new JLabel("Salary:"));
        formPanel.add(txtSalary);

        JButton btnClear = new JButton("Clear Fields");
        btnClear.addActionListener(e -> clearFields());
        formPanel.add(new JLabel());
        formPanel.add(btnClear);

        add(formPanel, BorderLayout.WEST);

        // Center Table Panel
        String[] columns = {"ID", "Name", "Department", "Designation", "Salary"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        teacherTable = new JTable(tableModel);
        teacherTable.getSelectionModel().addListSelectionListener(e -> {
            int row = teacherTable.getSelectedRow();
            if (row >= 0) {
                txtId.setText(tableModel.getValueAt(row, 0).toString());
                txtName.setText(tableModel.getValueAt(row, 1).toString());
                txtDepartment.setText(tableModel.getValueAt(row, 2).toString());
                txtDesignation.setText(tableModel.getValueAt(row, 3).toString());
                txtSalary.setText(tableModel.getValueAt(row, 4).toString());
            }
        });
        add(new JScrollPane(teacherTable), BorderLayout.CENTER);

        // Bottom Action & Search Panel
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        JButton btnAdd = new JButton("Add Teacher");
        JButton btnUpdate = new JButton("Update Teacher");
        JButton btnDelete = new JButton("Delete Teacher");
        JButton btnViewAll = new JButton("View All");
        txtSearch = new JTextField(8);
        JButton btnSearch = new JButton("Search by ID");

        btnAdd.addActionListener(e -> addTeacherAction());
        btnUpdate.addActionListener(e -> updateTeacherAction());
        btnDelete.addActionListener(e -> deleteTeacherAction());
        btnViewAll.addActionListener(e -> refreshTable(teacherService.getAllTeachers()));
        btnSearch.addActionListener(e -> searchTeacherAction());

        bottomPanel.add(btnAdd);
        bottomPanel.add(btnUpdate);
        bottomPanel.add(btnDelete);
        bottomPanel.add(btnViewAll);
        bottomPanel.add(new JLabel("ID:"));
        bottomPanel.add(txtSearch);
        bottomPanel.add(btnSearch);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void addTeacherAction() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            String name = txtName.getText().trim();
            String dept = txtDepartment.getText().trim();
            String desig = txtDesignation.getText().trim();
            double salary = Double.parseDouble(txtSalary.getText().trim());

            if (name.isEmpty() || dept.isEmpty() || desig.isEmpty()) {
                JOptionPane.showMessageDialog(this, "All fields are required!");
                return;
            }

            Teacher teacher = new Teacher(id, name, dept, desig, salary);
            if (teacherService.addTeacher(teacher)) {
                JOptionPane.showMessageDialog(this, "Teacher record added successfully!");
                clearFields();
                refreshTable(teacherService.getAllTeachers());
            } else {
                JOptionPane.showMessageDialog(this, "Teacher ID already exists!");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numeric values for ID and Salary.");
        }
    }

    private void updateTeacherAction() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            String dept = txtDepartment.getText().trim();
            String desig = txtDesignation.getText().trim();
            double salary = Double.parseDouble(txtSalary.getText().trim());

            if (teacherService.updateTeacher(id, dept, desig, salary)) {
                JOptionPane.showMessageDialog(this, "Record updated successfully!");
                clearFields();
                refreshTable(teacherService.getAllTeachers());
            } else {
                JOptionPane.showMessageDialog(this, "Teacher with ID " + id + " not found.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numeric values for ID and Salary.");
        }
    }

    private void deleteTeacherAction() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            if (teacherService.deleteTeacher(id)) {
                JOptionPane.showMessageDialog(this, "Teacher record deleted successfully!");
                clearFields();
                refreshTable(teacherService.getAllTeachers());
            } else {
                JOptionPane.showMessageDialog(this, "Teacher with ID " + id + " not found.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid Teacher ID to delete.");
        }
    }

    private void searchTeacherAction() {
        try {
            int id = Integer.parseInt(txtSearch.getText().trim());
            Teacher found = teacherService.searchTeacherById(id);
            if (found != null) {
                tableModel.setRowCount(0);
                tableModel.addRow(new Object[]{
                    found.getId(), found.getName(), found.getDepartment(),
                    found.getDesignation(), String.format("%.2f", found.getSalary())
                });
            } else {
                JOptionPane.showMessageDialog(this, "Teacher with ID " + id + " not found.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid numeric ID to search.");
        }
    }

    private void refreshTable(List<Teacher> list) {
        tableModel.setRowCount(0);
        for (Teacher t : list) {
            tableModel.addRow(new Object[]{
                t.getId(), t.getName(), t.getDepartment(),
                t.getDesignation(), String.format("%.2f", t.getSalary())
            });
        }
    }

    private void clearFields() {
        txtId.setText("");
        txtName.setText("");
        txtDepartment.setText("");
        txtDesignation.setText("");
        txtSalary.setText("");
    }
}
