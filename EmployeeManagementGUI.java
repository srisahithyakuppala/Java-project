package LeaveManagementSystem;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class EmployeeManagementGUI extends JFrame {

    private LeaveManagementSystem system;
    private JFrame previousFrame;
    private JTable employeeTable;
    private DefaultTableModel tableModel;

    public EmployeeManagementGUI(LeaveManagementSystem system, JFrame previousFrame) {
        this.system = system;
        this.previousFrame = previousFrame;

        setTitle("Employee Management");
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // ===== TOP PANEL =====
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(0, 102, 204));
        topPanel.setBorder(new EmptyBorder(15, 20, 15, 20));

        JButton backBtn = new JButton("← Back");
        styleBackButton(backBtn);
        topPanel.add(backBtn, BorderLayout.WEST);

        JLabel title = new JLabel("Employee Management");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        topPanel.add(title, BorderLayout.CENTER);

        add(topPanel, BorderLayout.NORTH);

        // ===== CENTER: Table =====
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        String[] columns = {"ID", "Name", "Department", "Password"};
        tableModel = new DefaultTableModel(columns, 0);
        employeeTable = new JTable(tableModel);
        employeeTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        employeeTable.setRowHeight(25);

        JScrollPane scrollPane = new JScrollPane(employeeTable);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);

        // ===== BOTTOM: Buttons =====
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
        bottomPanel.setBackground(new Color(240, 240, 240));

        JButton addBtn = new JButton("Add Employee");
        JButton updateBtn = new JButton("Update Employee");
        JButton deleteBtn = new JButton("Delete Employee");
        JButton refreshBtn = new JButton("Refresh");

        stylePrimaryButton(addBtn);
        stylePrimaryButton(updateBtn);
        styleDeleteButton(deleteBtn);
        styleSecondaryButton(refreshBtn);

        bottomPanel.add(addBtn);
        bottomPanel.add(updateBtn);
        bottomPanel.add(deleteBtn);
        bottomPanel.add(refreshBtn);

        add(bottomPanel, BorderLayout.SOUTH);

        loadEmployeeData();

        // ===== ACTIONS =====
        backBtn.addActionListener(e -> {
            this.dispose();
            if (previousFrame != null) {
                previousFrame.setVisible(true);
            }
        });

        addBtn.addActionListener(e -> openAddEmployeeDialog());
        updateBtn.addActionListener(e -> openUpdateEmployeeDialog());
        deleteBtn.addActionListener(e -> deleteSelectedEmployee());
        refreshBtn.addActionListener(e -> loadEmployeeData());

        setVisible(true);
    }

    private void loadEmployeeData() {
        tableModel.setRowCount(0);
        for (Employee emp : system.getAllEmployees()) {
            Object[] row = {emp.getId(), emp.getName(), emp.getDepartment(), emp.getPassword()};
            tableModel.addRow(row);
        }
    }

    private void openAddEmployeeDialog() {
        JDialog dialog = new JDialog(this, "Add New Employee", true);
        dialog.setSize(500, 450);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridBagLayout());
        formPanel.setBorder(new EmptyBorder(30, 40, 30, 40));

        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(12, 0, 12, 0);
        gc.fill = GridBagConstraints.HORIZONTAL;
        gc.gridx = 0;
        gc.gridy = 0;

        JLabel idLabel = new JLabel("Employee ID:");
        idLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        formPanel.add(idLabel, gc);

        gc.gridy++;
        JTextField idField = new JTextField();
        idField.setPreferredSize(new Dimension(300, 32));
        formPanel.add(idField, gc);

        gc.gridy++;
        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        formPanel.add(nameLabel, gc);

        gc.gridy++;
        JTextField nameField = new JTextField();
        nameField.setPreferredSize(new Dimension(300, 32));
        formPanel.add(nameField, gc);

        gc.gridy++;
        JLabel deptLabel = new JLabel("Department:");
        deptLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        formPanel.add(deptLabel, gc);

        gc.gridy++;
        JTextField deptField = new JTextField();
        deptField.setPreferredSize(new Dimension(300, 32));
        formPanel.add(deptField, gc);

        gc.gridy++;
        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        formPanel.add(passLabel, gc);

        gc.gridy++;
        JPasswordField passField = new JPasswordField();
        passField.setPreferredSize(new Dimension(300, 32));
        formPanel.add(passField, gc);

        dialog.add(formPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        JButton saveBtn = new JButton("Save");
        JButton cancelBtn = new JButton("Cancel");

        stylePrimaryButton(saveBtn);
        styleSecondaryButton(cancelBtn);

        saveBtn.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText().trim());
                String name = nameField.getText().trim();
                String dept = deptField.getText().trim();
                String pass = new String(passField.getPassword());

                if (name.isEmpty() || dept.isEmpty() || pass.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "All fields are required");
                    return;
                }

                if (system.employeeIdExists(id)) {
                    JOptionPane.showMessageDialog(dialog, "Employee ID already exists");
                    return;
                }

                system.addEmployee(new Employee(id, name, dept, pass));
                JOptionPane.showMessageDialog(dialog, "Employee added successfully");
                loadEmployeeData();
                dialog.dispose();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Employee ID must be a number");
            }
        });

        cancelBtn.addActionListener(e -> dialog.dispose());

        buttonPanel.add(saveBtn);
        buttonPanel.add(cancelBtn);
        dialog.add(buttonPanel, BorderLayout.SOUTH);

        dialog.setVisible(true);
    }

    private void openUpdateEmployeeDialog() {
        int selectedRow = employeeTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select an employee to update");
            return;
        }

        int id = (int) tableModel.getValueAt(selectedRow, 0);
        Employee emp = system.findEmployeeById(id);

        if (emp == null) {
            JOptionPane.showMessageDialog(this, "Employee not found");
            return;
        }

        JDialog dialog = new JDialog(this, "Update Employee", true);
        dialog.setSize(500, 450);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridBagLayout());
        formPanel.setBorder(new EmptyBorder(30, 40, 30, 40));

        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(12, 0, 12, 0);
        gc.fill = GridBagConstraints.HORIZONTAL;
        gc.gridx = 0;
        gc.gridy = 0;

        JLabel idLabel = new JLabel("Employee ID:");
        idLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        formPanel.add(idLabel, gc);

        gc.gridy++;
        JTextField idField = new JTextField(String.valueOf(id));
        idField.setEditable(false);
        idField.setPreferredSize(new Dimension(300, 32));
        formPanel.add(idField, gc);

        gc.gridy++;
        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        formPanel.add(nameLabel, gc);

        gc.gridy++;
        JTextField nameField = new JTextField(emp.getName());
        nameField.setPreferredSize(new Dimension(300, 32));
        formPanel.add(nameField, gc);

        gc.gridy++;
        JLabel deptLabel = new JLabel("Department:");
        deptLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        formPanel.add(deptLabel, gc);

        gc.gridy++;
        JTextField deptField = new JTextField(emp.getDepartment());
        deptField.setPreferredSize(new Dimension(300, 32));
        formPanel.add(deptField, gc);

        gc.gridy++;
        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        formPanel.add(passLabel, gc);

        gc.gridy++;
        JPasswordField passField = new JPasswordField(emp.getPassword());
        passField.setPreferredSize(new Dimension(300, 32));
        formPanel.add(passField, gc);

        dialog.add(formPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        JButton updateBtn = new JButton("Update");
        JButton cancelBtn = new JButton("Cancel");

        stylePrimaryButton(updateBtn);
        styleSecondaryButton(cancelBtn);

        updateBtn.addActionListener(e -> {
            String name = nameField.getText().trim();
            String dept = deptField.getText().trim();
            String pass = new String(passField.getPassword());

            if (name.isEmpty() || dept.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "All fields are required");
                return;
            }

            system.updateEmployee(id, name, dept, pass);
            JOptionPane.showMessageDialog(dialog, "Employee updated successfully");
            loadEmployeeData();
            dialog.dispose();
        });

        cancelBtn.addActionListener(e -> dialog.dispose());

        buttonPanel.add(updateBtn);
        buttonPanel.add(cancelBtn);
        dialog.add(buttonPanel, BorderLayout.SOUTH);

        dialog.setVisible(true);
    }

    private void deleteSelectedEmployee() {
        int selectedRow = employeeTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select an employee to delete");
            return;
        }

        int id = (int) tableModel.getValueAt(selectedRow, 0);
        String name = (String) tableModel.getValueAt(selectedRow, 1);

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete " + name + " (ID: " + id + ")?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            system.deleteEmployee(id);
            JOptionPane.showMessageDialog(this, "Employee deleted successfully");
            loadEmployeeData();
        }
    }

    private void stylePrimaryButton(JButton btn) {
        btn.setBackground(new Color(0, 102, 204));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setPreferredSize(new Dimension(140, 35));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void styleSecondaryButton(JButton btn) {
        btn.setBackground(new Color(240, 240, 240));
        btn.setForeground(new Color(0, 102, 204));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createLineBorder(new Color(0, 102, 204), 1));
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setPreferredSize(new Dimension(140, 35));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void styleDeleteButton(JButton btn) {
        btn.setBackground(new Color(220, 50, 50));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setPreferredSize(new Dimension(140, 35));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void styleBackButton(JButton btn) {
        btn.setBackground(new Color(245, 245, 245));
        btn.setForeground(Color.BLACK);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}
