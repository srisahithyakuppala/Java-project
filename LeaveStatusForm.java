package LeaveManagementSystem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class LeaveStatusForm extends JFrame {

    private LeaveManagementSystem system;
    private Employee employee;
    private JTable table;

    public LeaveStatusForm(LeaveManagementSystem system, Employee employee) {

        this.system = system;
        this.employee = employee;

        setTitle("Leave Status - " + employee.getName());
        setSize(900, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        String[] columns = {"Req ID", "Type", "From", "To", "No. of Days", "Reason", "Status"};
        table = new JTable(new DefaultTableModel(columns, 0));
        add(new JScrollPane(table));

        loadData();

        setVisible(true);
    }

    private void loadData() {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0);

        List<LeaveRequest> list = system.getLeaveRequestsForEmployee(employee.getId());

        if (list == null || list.isEmpty()) {
            model.addRow(new Object[]{"", "", "", "", "", "No Data", ""});
            return;
        }

        for (LeaveRequest r : list) {
            model.addRow(new Object[]{
                    r.getId(),
                    r.getType(),
                    r.getFrom(),
                    r.getTo(),
                    r.getNumberOfDays(),
                    r.getReason(),
                    r.getStatus()
            });
        }
    }
}