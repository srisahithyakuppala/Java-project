package LeaveManagementSystem;

import javax.swing.*;

public class EmployeeRegistrationGUI extends JFrame {

    private LeaveManagementSystem system;

    public EmployeeRegistrationGUI(LeaveManagementSystem system) {
        this.system = system;

        setTitle("Employee Registration");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setLayout(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JLabel idLabel = new JLabel("ID:");
        idLabel.setBounds(50, 40, 80, 25);
        add(idLabel);

        JTextField idField = new JTextField();
        idField.setBounds(150, 40, 180, 25);
        add(idField);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(50, 80, 80, 25);
        add(nameLabel);

        JTextField nameField = new JTextField();
        nameField.setBounds(150, 80, 180, 25);
        add(nameField);

        JLabel deptLabel = new JLabel("Department:");
        deptLabel.setBounds(50, 120, 80, 25);
        add(deptLabel);

        JTextField deptField = new JTextField();
        deptField.setBounds(150, 120, 180, 25);
        add(deptField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 160, 80, 25);
        add(passLabel);

        JPasswordField passField = new JPasswordField();
        passField.setBounds(150, 160, 180, 25);
        add(passField);

        JButton registerBtn = new JButton("Register");
        registerBtn.setBounds(130, 210, 120, 30);
        add(registerBtn);

        registerBtn.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText().trim());
                String name = nameField.getText().trim();
                String dept = deptField.getText().trim();
                String pass = new String(passField.getPassword());

                if (name.isEmpty() || dept.isEmpty() || pass.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "All fields are required.");
                    return;
                }

                Employee emp = new Employee(id, name, dept, pass);
                system.addEmployee(emp);

                JOptionPane.showMessageDialog(this, "Employee registered successfully!");
                dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid ID. Please enter a number.");
            }
        });

        setVisible(true);
    }
}
