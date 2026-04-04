package LeaveManagementSystem;

import javax.swing.*;
import java.awt.*;

public class HODLoginGUI extends JFrame {

    private LeaveManagementSystem system;

    private JTextField userField;
    private JPasswordField passField;

    public HODLoginGUI(LeaveManagementSystem system) {
        this.system = system;

        setTitle("HOD Login");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(4, 1, 5, 5));

        JPanel userPanel = new JPanel(new FlowLayout());
        userPanel.add(new JLabel("HOD ID:"));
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
                int hodId = Integer.parseInt(idText);
                HOD hod = system.findHODByIdAndPassword(hodId, pass);
                if (hod != null) {
                    // open HOD dashboard, previousFrame = this
                    new HODDashboardGUI(system, this);
                    this.setVisible(false);
                } else {
                    JOptionPane.showMessageDialog(this,
                            "Invalid HOD credentials");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "HOD ID must be a number");
            }
        });

        cancelBtn.addActionListener(e -> dispose());

        setVisible(true);
    }
}
