package LeaveManagementSystem;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class EmployeeDashboardGUI extends JFrame {

    private LeaveManagementSystem system;
    private Employee employee;

    public EmployeeDashboardGUI(LeaveManagementSystem system, Employee employee) {
        this.system = system;
        this.employee = employee;
        initializeUI();
    }

    public EmployeeDashboardGUI(LeaveManagementSystem system, Employee employee, JFrame previousFrame) {
        this.system = system;
        this.employee = employee;
        if (previousFrame != null) {
            previousFrame.dispose();
        }
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Employee Dashboard");
        setSize(750, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // HEADER
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(34, 139, 34));
        headerPanel.setBorder(new EmptyBorder(15, 20, 15, 20));

        JButton backBtn = new JButton("⬅ Back");
        backBtn.setFont(new Font("Arial", Font.BOLD, 14));
        backBtn.setBackground(Color.WHITE);
        backBtn.setForeground(new Color(34, 139, 34));
        backBtn.setFocusPainted(false);
        backBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backBtn.setPreferredSize(new Dimension(110, 35));

        backBtn.addActionListener(e -> {
            dispose();
            new ModernLoginUI(system);
        });

        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setOpaque(false);

        JLabel titleLabel = new JLabel("Employee Dashboard");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel welcomeLabel = new JLabel("Welcome, " + employee.getName() + " (ID: " + employee.getId() + ")");
        welcomeLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        welcomeLabel.setForeground(Color.WHITE);
        welcomeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        titlePanel.add(titleLabel);
        titlePanel.add(Box.createVerticalStrut(5));
        titlePanel.add(welcomeLabel);

        JPanel rightPanel = new JPanel();
        rightPanel.setOpaque(false);
        rightPanel.setPreferredSize(new Dimension(110, 35));

        headerPanel.add(backBtn, BorderLayout.WEST);
        headerPanel.add(titlePanel, BorderLayout.CENTER);
        headerPanel.add(rightPanel, BorderLayout.EAST);

        add(headerPanel, BorderLayout.NORTH);

        // MAIN PANEL
        JPanel mainPanel = new JPanel(new GridLayout(6, 1, 15, 15));
        mainPanel.setBorder(new EmptyBorder(30, 80, 30, 80));
        mainPanel.setBackground(new Color(245, 255, 245));

        JButton applyLeaveBtn = createButton("Apply Leave", new Color(46, 125, 50));
        JButton leaveBalanceBtn = createButton("Leave Balance", new Color(46, 125, 50));
        JButton leaveStatusBtn = createButton("Leave Status", new Color(46, 125, 50));
        JButton holidayBtn = createButton("Public Holidays Calendar", new Color(46, 125, 50));
        JButton policyBtn = createButton("Leave Policy", new Color(46, 125, 50));
        JButton logoutBtn = createButton("Logout", new Color(220, 53, 69));

        mainPanel.add(applyLeaveBtn);
        mainPanel.add(leaveBalanceBtn);
        mainPanel.add(leaveStatusBtn);
        mainPanel.add(holidayBtn);
        mainPanel.add(policyBtn);
        mainPanel.add(logoutBtn);

        add(mainPanel, BorderLayout.CENTER);

        // ACTIONS
        applyLeaveBtn.addActionListener(e -> new LeaveRequestGUI(system, employee));
        leaveBalanceBtn.addActionListener(e -> showLeaveBalanceDialog());
        leaveStatusBtn.addActionListener(e -> new LeaveStatusForm(system, employee));
        holidayBtn.addActionListener(e -> HolidayAndPolicyUI.showPublicHolidays(this, system));
        policyBtn.addActionListener(e -> HolidayAndPolicyUI.showLeavePolicy(this, system));

        logoutBtn.addActionListener(e -> {
            dispose();
            new ModernLoginUI(system);
        });

        setVisible(true);
    }

    private JButton createButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

    private void showLeaveBalanceDialog() {
        String message = "========= LEAVE BALANCE =========\n\n"
                + "Employee Name : " + employee.getName() + "\n"
                + "Employee ID   : " + employee.getId() + "\n\n"
                + "Casual Leave  : " + employee.getCasualLeaveBalance() + "\n"
                + "Sick Leave    : " + employee.getSickLeaveBalance() + "\n"
                + "Earned Leave  : " + employee.getEarnedLeaveBalance() + "\n"
                + "Total Leaves  : " + employee.getTotalLeaveBalance();

        JTextArea textArea = new JTextArea(message);
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 15));
        textArea.setMargin(new Insets(15, 15, 15, 15));
        textArea.setBackground(new Color(248, 255, 248));

        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(420, 260));

        JOptionPane.showMessageDialog(
                this,
                scrollPane,
                "Leave Balance",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}