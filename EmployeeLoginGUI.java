package LeaveManagementSystem;

import javax.swing.*;
import java.awt.*;

public class EmployeeLoginGUI extends JFrame {

    private LeaveManagementSystem system;

    private JTextField userField;
    private JPasswordField passField;

    public EmployeeLoginGUI(LeaveManagementSystem system) {
        this.system = system;

        setTitle("Employee Login");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(4, 1, 5, 5));

        JPanel userPanel = new JPanel(new FlowLayout());
        userPanel.add(new JLabel("Employee ID:"));
        userField = new JTextField(15);
        userPanel.add(userField);

        JPanel passPanel = new JPanel(new FlowLayout());
        passPanel.add(new JLabel("Password:"));
        passField = new JPasswordField(15);
        passPanel.add(passField);

        JButton loginBtn = new JButton("Login");
        JButton cancelBtn = new JButton("Cancel");

        JPanel btnPanel = new JPanel();
        btnPanel.add(loginBtn);
        btnPanel.add(cancelBtn);

        add(userPanel);
        add(passPanel);
        add(new JLabel(" ", SwingConstants.CENTER));
        add(btnPanel);

        // LOGIN ACTION
        loginBtn.addActionListener(e -> {
            String idText = userField.getText().trim();
            String pass = new String(passField.getPassword());

            try {
                int empId = Integer.parseInt(idText);
                Employee emp = system.findEmployeeByIdAndPassword(empId, pass);
                if (emp != null) {
                    // open Employee dashboard, previousFrame = this
                    new EmployeeDashboardGUI(system, emp, this);
                    this.setVisible(false);
                } else {
                    JOptionPane.showMessageDialog(this,
                            "Invalid employee credentials");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Employee ID must be a number");
            }
        });

        cancelBtn.addActionListener(e -> dispose());

        setVisible(true);
    }
}
