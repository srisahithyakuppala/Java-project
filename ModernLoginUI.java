package LeaveManagementSystem;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.geom.*;

public class ModernLoginUI extends JFrame {

    private LeaveManagementSystem system;

    private JTextField idField;
    private JPasswordField passField;
    private JRadioButton empRadio;
    private JRadioButton hodRadio;

    public ModernLoginUI(LeaveManagementSystem system) {
        this.system = system;

        setTitle("Leave Management System - Login");
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setResizable(false);

        // ===== TOP BLUE HEADER =====
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(0, 102, 204));
        headerPanel.setPreferredSize(new Dimension(1000, 80));
        headerPanel.setLayout(new BorderLayout());
        
        JLabel headerTitle = new JLabel("LEAVE MANAGEMENT SYSTEM");
        headerTitle.setForeground(Color.WHITE);
        headerTitle.setFont(new Font("Segoe UI", Font.BOLD, 32));
        headerTitle.setHorizontalAlignment(SwingConstants.CENTER);
        headerPanel.add(headerTitle, BorderLayout.CENTER);
        
        add(headerPanel, BorderLayout.NORTH);

        // ===== MAIN CONTENT: split into left (illustration) and right (form) =====
        JPanel mainPanel = new JPanel(new GridLayout(1, 2, 0, 0));
        add(mainPanel, BorderLayout.CENTER);

        // ===== LEFT PANEL: Custom illustration =====
        JPanel leftPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                drawIllustration(g2d, getWidth(), getHeight());
            }
        };

        leftPanel.setBackground(new Color(240, 248, 255));
        mainPanel.add(leftPanel);

        // ===== RIGHT PANEL: Login Form =====
        JPanel rightPanel = new JPanel();
        rightPanel.setBackground(Color.WHITE);
        rightPanel.setLayout(new BorderLayout());
        rightPanel.setBorder(new EmptyBorder(60, 80, 60, 80));
        mainPanel.add(rightPanel);

        // title on right
        JLabel loginTitle = new JLabel("Login to Your Account");
        loginTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        loginTitle.setHorizontalAlignment(SwingConstants.LEFT);
        rightPanel.add(loginTitle, BorderLayout.NORTH);

        // center form
        JPanel formPanel = new JPanel();
        formPanel.setOpaque(false);
        formPanel.setLayout(new GridBagLayout());
        rightPanel.add(formPanel, BorderLayout.CENTER);

        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(12, 0, 12, 0);
        gc.fill = GridBagConstraints.HORIZONTAL;
        gc.gridx = 0;
        gc.gridy = 0;

        // ID label + field
        JLabel idLabel = new JLabel("User ID");
        idLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        formPanel.add(idLabel, gc);

        gc.gridy++;
        idField = new JTextField();
        idField.setPreferredSize(new Dimension(260, 38));
        idField.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));
        idField.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        formPanel.add(idField, gc);

        // password
        gc.gridy++;
        JLabel passLabel = new JLabel("Password");
        passLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        formPanel.add(passLabel, gc);

        gc.gridy++;
        passField = new JPasswordField();
        passField.setPreferredSize(new Dimension(260, 38));
        passField.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));
        passField.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        formPanel.add(passField, gc);

        // radio buttons (Employee / HOD)
        gc.gridy++;
        JPanel rolePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 0));
        rolePanel.setOpaque(false);
        empRadio = new JRadioButton("Employee", true);
        hodRadio = new JRadioButton("HOD");
        empRadio.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        hodRadio.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        ButtonGroup group = new ButtonGroup();
        group.add(empRadio);
        group.add(hodRadio);
        rolePanel.add(empRadio);
        rolePanel.add(hodRadio);
        formPanel.add(rolePanel, gc);

        // login button
        gc.gridy++;
        JButton loginBtn = new JButton("Login");
        loginBtn.setPreferredSize(new Dimension(260, 42));
        stylePrimaryButton(loginBtn);
        formPanel.add(loginBtn, gc);

        // single Register button
        gc.gridy++;
        JButton registerBtn = new JButton("Register");
        registerBtn.setPreferredSize(new Dimension(260, 42));
        styleSecondaryButton(registerBtn);
        formPanel.add(registerBtn, gc);

        // footer text
        JLabel footer = new JLabel("Don't have an account? Click Register");
        footer.setHorizontalAlignment(SwingConstants.CENTER);
        footer.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        footer.setForeground(new Color(128, 128, 128));
        rightPanel.add(footer, BorderLayout.SOUTH);

        // ========= ACTIONS =========

        // LOGIN ACTION
        loginBtn.addActionListener(e -> {
            String idText = idField.getText().trim();
            String pass = new String(passField.getPassword());

            if (idText.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter ID and password");
                return;
            }

            try {
                int id = Integer.parseInt(idText);

                if (empRadio.isSelected()) {
                    Employee emp = system.findEmployeeByIdAndPassword(id, pass);
                    if (emp != null) {
                        new EmployeeDashboardGUI(system, emp, this);
                        this.setVisible(false);
                    } else {
                        JOptionPane.showMessageDialog(this,
                                "Invalid employee credentials");
                    }
                } else {    // HOD selected
                    HOD hod = system.findHODByIdAndPassword(id, pass);
                    if (hod != null) {
                        new HODDashboardGUI(system, this);
                        this.setVisible(false);
                    } else {
                        JOptionPane.showMessageDialog(this,
                                "Invalid HOD credentials");
                    }
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "User ID must be a number");
            }
        });

        // Register button: choose Employee or HOD
        registerBtn.addActionListener(e -> {
            String[] options = {"Employee", "HOD", "Cancel"};
            int choice = JOptionPane.showOptionDialog(
                    this,
                    "Register as:",
                    "Select Role",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    options,
                    options[0]
            );

            if (choice == 0) {           // Employee
                new EmployeeRegistrationGUI(system);
            } else if (choice == 1) {    // HOD
                new HODRegistrationGUI(system);
            }
        });

        setVisible(true);
    }

    // ===== CUSTOM ILLUSTRATION DRAWING =====
    
    private void drawIllustration(Graphics2D g2d, int width, int height) {
        // Draw desk
        g2d.setColor(new Color(120, 100, 80));
        int deskX = 80;
        int deskY = 200;
        int deskW = 200;
        int deskH = 15;
        g2d.fillRect(deskX, deskY, deskW, deskH);

        // Draw desk legs
        int legW = 12;
        int legH = 120;
        g2d.fillRect(deskX + 20, deskY + deskH, legW, legH);
        g2d.fillRect(deskX + deskW - 32, deskY + deskH, legW, legH);

        // Draw monitor
        g2d.setColor(new Color(80, 80, 80));
        int monX = 110;
        int monY = 80;
        int monW = 80;
        int monH = 90;
        g2d.fillRect(monX, monY, monW, monH);

        // Monitor screen (blue)
        g2d.setColor(new Color(0, 102, 204));
        g2d.fillRect(monX + 8, monY + 8, monW - 16, monH - 30);

        // Monitor stand
        g2d.setColor(new Color(80, 80, 80));
        g2d.fillRect(monX + 30, monY + monH - 20, monW - 60, 20);

        // Draw keyboard
        g2d.setColor(new Color(100, 100, 100));
        g2d.fillRect(deskX + 20, deskY - 20, 160, 15);

        // Draw person (sitting at desk)
        // Head
        g2d.setColor(new Color(255, 200, 160));
        g2d.fillOval(280, 60, 45, 50);

        // Hair
        g2d.setColor(new Color(50, 30, 10));
        g2d.fillOval(280, 50, 45, 30);

        // Body (blue shirt)
        g2d.setColor(new Color(0, 102, 204));
        g2d.fillRect(270, 120, 70, 60);

        // Arms
        g2d.setColor(new Color(255, 200, 160));
        g2d.fillRect(250, 125, 20, 50);
        g2d.fillRect(340, 125, 20, 50);

        // Hands
        g2d.fillOval(248, 170, 18, 20);
        g2d.fillOval(340, 170, 18, 20);

        // Pants
        g2d.setColor(new Color(40, 40, 60));
        g2d.fillRect(280, 180, 25, 60);
        g2d.fillRect(310, 180, 25, 60);

        // Shoes
        g2d.setColor(Color.BLACK);
        g2d.fillRect(280, 240, 25, 15);
        g2d.fillRect(310, 240, 25, 15);

        // Draw briefcase in hand
        g2d.setColor(new Color(139, 69, 19));
        g2d.fillRect(240, 165, 25, 30);
        g2d.setColor(new Color(210, 180, 140));
        g2d.fillRect(240, 165, 25, 5);

        // Draw decorative elements (checkmarks / plus signs)
        g2d.setColor(new Color(0, 150, 100));
        g2d.setFont(new Font("Arial", Font.BOLD, 40));
        g2d.drawString("✓", 50, 80);
        g2d.drawString("✓", 380, 150);

        // Draw calendar icon
        g2d.setColor(new Color(200, 50, 50));
        g2d.fillRect(350, 250, 60, 60);
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 28));
        g2d.drawString("📅", 360, 300);

        // Draw motivational text
        g2d.setColor(new Color(0, 102, 204));
        g2d.setFont(new Font("Segoe UI", Font.BOLD, 16));
        g2d.drawString("Manage Your Leaves", 80, 380);
        g2d.drawString("Effortlessly", 80, 410);

        g2d.setColor(new Color(100, 100, 100));
        g2d.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        g2d.drawString("Quick, Easy & Efficient", 80, 440);
    }

    // ===== STYLING HELPERS =====

    private void stylePrimaryButton(JButton btn) {
        btn.setBackground(new Color(0, 102, 204));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void styleSecondaryButton(JButton btn) {
        btn.setBackground(new Color(240, 240, 240));
        btn.setForeground(new Color(0, 102, 204));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createLineBorder(new Color(0, 102, 204), 2));
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}
