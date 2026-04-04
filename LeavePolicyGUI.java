package LeaveManagementSystem;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class LeavePolicyGUI extends JFrame {

    public LeavePolicyGUI() {
        setTitle("Leave Policy");
        setSize(700, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // ===== HEADER =====
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(0, 102, 204));
        headerPanel.setBorder(new EmptyBorder(15, 20, 15, 20));

        JLabel titleLabel = new JLabel("📘 Organization Leave Policy");
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        headerPanel.add(titleLabel, BorderLayout.CENTER);
        add(headerPanel, BorderLayout.NORTH);

        // ===== CONTENT =====
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(new Color(245, 248, 255));
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        addPolicyCard(mainPanel, "1. Casual Leave (CL)", "12 days per year are allowed for casual/personal work.");
        addPolicyCard(mainPanel, "2. Sick Leave (SL)", "8 days per year are allowed for health-related issues.");
        addPolicyCard(mainPanel, "3. Earned Leave (EL)", "15 days per year are allowed and can be used for planned leave.");
        addPolicyCard(mainPanel, "4. Leave Application Rule", "Employee must apply leave before the leave start date.");
        addPolicyCard(mainPanel, "5. Approval Rule", "All leave requests require HOD approval.");
        addPolicyCard(mainPanel, "6. Leave Balance Deduction", "Leave balance is deducted only after approval.");
        addPolicyCard(mainPanel, "7. Insufficient Balance", "Leave request cannot be approved if balance is not enough.");
        addPolicyCard(mainPanel, "8. Public Holidays", "Public holidays are shown separately and can be customized by the organization.");

        JScrollPane scrollPane = new JScrollPane(mainPanel);
        scrollPane.setBorder(null);
        add(scrollPane, BorderLayout.CENTER);

        // ===== FOOTER =====
        JPanel footerPanel = new JPanel();
        footerPanel.setBackground(Color.WHITE);
        footerPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        JButton closeBtn = new JButton("Close");
        closeBtn.setBackground(new Color(220, 53, 69));
        closeBtn.setForeground(Color.WHITE);
        closeBtn.setFocusPainted(false);
        closeBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        closeBtn.setPreferredSize(new Dimension(120, 35));
        closeBtn.addActionListener(e -> dispose());

        footerPanel.add(closeBtn);
        add(footerPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void addPolicyCard(JPanel parent, String title, String description) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(new CompoundBorder(
                new LineBorder(new Color(180, 200, 240), 1, true),
                new EmptyBorder(15, 15, 15, 15)
        ));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 95));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 17));
        titleLabel.setForeground(new Color(0, 102, 204));

        JLabel descLabel = new JLabel("<html><div style='width:500px;'>" + description + "</div></html>");
        descLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        descLabel.setForeground(new Color(70, 70, 70));

        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setBackground(Color.WHITE);

        textPanel.add(titleLabel);
        textPanel.add(Box.createVerticalStrut(6));
        textPanel.add(descLabel);

        card.add(textPanel, BorderLayout.CENTER);

        parent.add(card);
        parent.add(Box.createVerticalStrut(12));
    }
}