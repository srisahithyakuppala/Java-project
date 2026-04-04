package LeaveManagementSystem;

import javax.swing.SwingUtilities;

public class MainApp {
    public static void main(String[] args) {
        LeaveManagementSystem system = new LeaveManagementSystem();

        SwingUtilities.invokeLater(() -> {
            new ModernLoginUI(system);   // or EmployeeLoginGUI / HODLoginGUI
        });
    }
}
