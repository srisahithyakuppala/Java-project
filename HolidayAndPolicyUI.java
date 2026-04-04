package LeaveManagementSystem;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class HolidayAndPolicyUI extends JFrame {

    private HolidayAndPolicyUI(String title, String content) {
        setTitle(title);
        setSize(750, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // HEADER
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(34, 139, 34));
        headerPanel.setBorder(new EmptyBorder(15, 20, 15, 20));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);

        headerPanel.add(titleLabel, BorderLayout.WEST);

        // CONTENT
        JTextArea textArea = new JTextArea(content);
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 16));
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setMargin(new Insets(20, 20, 20, 20));
        textArea.setBackground(new Color(248, 255, 248));
        textArea.setForeground(Color.BLACK);

        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setBorder(new EmptyBorder(15, 15, 15, 15));

        // FOOTER - ONLY BACK BUTTON
        JPanel footerPanel = new JPanel();
        footerPanel.setBackground(new Color(245, 255, 245));
        footerPanel.setBorder(new EmptyBorder(10, 10, 15, 10));

        JButton backBtn = new JButton("⬅ Back");
        backBtn.setFont(new Font("Arial", Font.BOLD, 15));
        backBtn.setBackground(new Color(46, 125, 50));
        backBtn.setForeground(Color.WHITE);
        backBtn.setFocusPainted(false);
        backBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backBtn.setPreferredSize(new Dimension(140, 40));

        backBtn.addActionListener(e -> dispose());

        footerPanel.add(backBtn);

        add(headerPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(footerPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    public static void showPublicHolidays(JFrame parent, LeaveManagementSystem system) {
        new HolidayAndPolicyUI("Public Holidays Calendar", system.getPublicHolidaysText());
    }

    public static void showLeavePolicy(JFrame parent, LeaveManagementSystem system) {
        new HolidayAndPolicyUI("Leave Management System Policy", system.getOrganizationLeavePolicy());
    }
}