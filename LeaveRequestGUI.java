package LeaveManagementSystem;

import javax.swing.*;
import java.time.LocalDate;

public class LeaveRequestGUI extends JFrame {

    private LeaveManagementSystem system;
    private Employee employee;

    public LeaveRequestGUI(LeaveManagementSystem system, Employee employee) {
        this.system = system;
        this.employee = employee;

        setTitle("Apply Leave");
        setSize(430, 340);
        setLocationRelativeTo(null);
        setLayout(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JLabel typeLabel = new JLabel("Type (Casual/Sick/Earned):");
        typeLabel.setBounds(30, 30, 170, 25);
        add(typeLabel);

        JTextField typeField = new JTextField();
        typeField.setBounds(220, 30, 150, 25);
        add(typeField);

        JLabel fromLabel = new JLabel("From (yyyy-mm-dd):");
        fromLabel.setBounds(30, 70, 150, 25);
        add(fromLabel);

        JTextField fromField = new JTextField();
        fromField.setBounds(220, 70, 150, 25);
        add(fromField);

        JLabel toLabel = new JLabel("To (yyyy-mm-dd):");
        toLabel.setBounds(30, 110, 150, 25);
        add(toLabel);

        JTextField toField = new JTextField();
        toField.setBounds(220, 110, 150, 25);
        add(toField);

        JLabel reasonLabel = new JLabel("Reason:");
        reasonLabel.setBounds(30, 150, 100, 25);
        add(reasonLabel);

        JTextField reasonField = new JTextField();
        reasonField.setBounds(220, 150, 150, 25);
        add(reasonField);

        JButton submitBtn = new JButton("Submit");
        submitBtn.setBounds(140, 220, 120, 30);
        add(submitBtn);

        submitBtn.addActionListener(e -> {
            try {
                String type = typeField.getText().trim();
                LocalDate from = LocalDate.parse(fromField.getText().trim());
                LocalDate to = LocalDate.parse(toField.getText().trim());
                String reason = reasonField.getText().trim();

                if (type.isEmpty() || reason.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Type and Reason are required.");
                    return;
                }

                if (!(type.equalsIgnoreCase("Casual")
                        || type.equalsIgnoreCase("Sick")
                        || type.equalsIgnoreCase("Earned"))) {
                    JOptionPane.showMessageDialog(this, "Leave type must be Casual, Sick, or Earned.");
                    return;
                }

                if (to.isBefore(from)) {
                    JOptionPane.showMessageDialog(this, "To date cannot be before From date.");
                    return;
                }

                int newId = system.getNextLeaveRequestId();

                LeaveRequest req = new LeaveRequest(
                        newId,
                        employee.getId(),
                        type,
                        from,
                        to,
                        reason,
                        "Pending"
                );

                system.addLeaveRequest(req);

                JOptionPane.showMessageDialog(this,
                        "Leave request submitted!\\nDays: " + req.getNumberOfDays() + "\\nStatus: Pending");

                dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid input: " + ex.getMessage());
            }
        });

        setVisible(true);
    }
}