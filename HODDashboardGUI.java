package LeaveManagementSystem;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HODDashboardGUI extends JFrame {

    private LeaveManagementSystem system;
    private HOD hod;
    private JTable leaveTable;
    private DefaultTableModel tableModel;

    public HODDashboardGUI(LeaveManagementSystem system, HOD hod) {
        this.system = system;
        this.hod = hod;
        initializeUI();
    }

    public HODDashboardGUI(LeaveManagementSystem system, HOD hod, JFrame previousFrame) {
        this.system = system;
        this.hod = hod;
        if (previousFrame != null) {
            previousFrame.dispose();
        }
        initializeUI();
    }

    public HODDashboardGUI(LeaveManagementSystem system, JFrame previousFrame) {
        this.system = system;
        this.hod = null;
        if (previousFrame != null) {
            previousFrame.dispose();
        }
        initializeUI();
    }

    private void initializeUI() {
        setTitle("HOD Dashboard");
        setSize(1150, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        Color darkGreen = new Color(34, 139, 34);
        Color greenBtn = new Color(46, 125, 50);
        Color lightBg = new Color(245, 255, 245);
        Color redLogout = new Color(220, 53, 69);

        // HEADER
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(darkGreen);
        headerPanel.setBorder(new EmptyBorder(15, 20, 15, 20));

        JButton backBtn = new JButton("← Back");
        backBtn.setFont(new Font("Arial", Font.BOLD, 14));
        backBtn.setBackground(Color.WHITE);
        backBtn.setForeground(darkGreen);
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

        JLabel titleLabel = new JLabel("HOD Dashboard");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        String hodName = (hod != null) ? hod.getName() : "HOD";
        String hodId = (hod != null) ? String.valueOf(hod.getId()) : "N/A";

        JLabel welcomeLabel = new JLabel("Welcome, " + hodName + " (ID: " + hodId + ")");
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

        // TABLE
        String[] columns = {
                "Request ID", "Employee ID", "Employee Name",
                "Leave Type", "From Date", "To Date",
                "Reason", "Status"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        leaveTable = new JTable(tableModel);
        leaveTable.setRowHeight(25);
        leaveTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        leaveTable.setFont(new Font("Arial", Font.PLAIN, 12));

        JScrollPane scrollPane = new JScrollPane(leaveTable);
        scrollPane.setBorder(new EmptyBorder(15, 15, 15, 15));
        add(scrollPane, BorderLayout.CENTER);

        // BUTTON PANEL
        JPanel buttonPanel = new JPanel(new GridLayout(1, 5, 15, 10));
        buttonPanel.setBorder(new EmptyBorder(10, 15, 15, 15));
        buttonPanel.setBackground(lightBg);

        JButton approveBtn = createButton("Approve Leave", greenBtn);
        JButton rejectBtn = createButton("Reject Leave", greenBtn);
        JButton manageEmpBtn = createButton("Manage Employees", greenBtn);
        JButton summaryBtn = createButton("Leave Summary", greenBtn);
        JButton logoutBtn = createButton("Logout", redLogout); // only red

        buttonPanel.add(approveBtn);
        buttonPanel.add(rejectBtn);
        buttonPanel.add(manageEmpBtn);
        buttonPanel.add(summaryBtn);
        buttonPanel.add(logoutBtn);

        add(buttonPanel, BorderLayout.SOUTH);

        // ACTIONS
        approveBtn.addActionListener(e -> {
            int selectedRow = leaveTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please select a leave request.");
                return;
            }

            int requestId = Integer.parseInt(tableModel.getValueAt(selectedRow, 0).toString());
            boolean approved = system.approveLeaveRequest(requestId);

            if (approved) {
                JOptionPane.showMessageDialog(this, "Leave request approved successfully.");
                loadLeaveRequests();
            } else {
                JOptionPane.showMessageDialog(this, "Unable to approve leave request.");
            }
        });

        rejectBtn.addActionListener(e -> {
            int selectedRow = leaveTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please select a leave request.");
                return;
            }

            int requestId = Integer.parseInt(tableModel.getValueAt(selectedRow, 0).toString());
            system.rejectLeaveRequest(requestId);
            JOptionPane.showMessageDialog(this, "Leave request rejected successfully.");
            loadLeaveRequests();
        });

        manageEmpBtn.addActionListener(e -> {
            try {
                new EmployeeManagementGUI(system, this);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Employee Management GUI not available.");
            }
        });

        summaryBtn.addActionListener(e -> showLeaveSummary());

        logoutBtn.addActionListener(e -> {
            dispose();
            new ModernLoginUI(system);
        });

        loadLeaveRequests();
        setVisible(true);
    }

    private JButton createButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

    private void loadLeaveRequests() {
        tableModel.setRowCount(0);

        List<LeaveRequest> requests = system.getAllLeaveRequests();

        for (LeaveRequest req : requests) {
            Employee emp = system.findEmployeeById(req.getEmployeeId());
            String empName = (emp != null) ? emp.getName() : "Unknown";

            tableModel.addRow(new Object[]{
                    req.getId(),
                    req.getEmployeeId(),
                    empName,
                    req.getType(),
                    req.getFrom(),
                    req.getTo(),
                    req.getReason(),
                    req.getStatus()
            });
        }
    }

    private void showLeaveSummary() {
        List<LeaveRequest> requests = system.getAllLeaveRequests();

        if (requests == null || requests.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No leave requests found.");
            return;
        }

        Map<Integer, int[]> summaryMap = new HashMap<Integer, int[]>();

        for (LeaveRequest req : requests) {
            int empId = req.getEmployeeId();

            if (!summaryMap.containsKey(empId)) {
                summaryMap.put(empId, new int[]{0, 0, 0, 0});
            }

            int[] counts = summaryMap.get(empId);
            counts[0]++;

            String status = req.getStatus();
            if (status != null) {
                if (status.equalsIgnoreCase("Approved")) {
                    counts[1]++;
                } else if (status.equalsIgnoreCase("Rejected")) {
                    counts[2]++;
                } else {
                    counts[3]++;
                }
            } else {
                counts[3]++;
            }
        }

        String[] columns = {"Employee ID", "Employee Name", "Total", "Approved", "Rejected", "Pending"};
        DefaultTableModel summaryModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (Map.Entry<Integer, int[]> entry : summaryMap.entrySet()) {
            int empId = entry.getKey();
            int[] counts = entry.getValue();

            Employee emp = system.findEmployeeById(empId);
            String empName = (emp != null) ? emp.getName() : "Unknown";

            summaryModel.addRow(new Object[]{
                    empId,
                    empName,
                    counts[0],
                    counts[1],
                    counts[2],
                    counts[3]
            });
        }

        JTable summaryTable = new JTable(summaryModel);
        summaryTable.setRowHeight(25);
        summaryTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        summaryTable.setFont(new Font("Arial", Font.PLAIN, 12));

        JScrollPane scrollPane = new JScrollPane(summaryTable);
        scrollPane.setPreferredSize(new Dimension(700, 300));

        JOptionPane.showMessageDialog(
                this,
                scrollPane,
                "Employee Leave Summary",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}