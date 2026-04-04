package LeaveManagementSystem;

import java.util.ArrayList;
import java.util.List;

public class LeaveManagementSystem {

    private List<Employee> employees;
    private List<HOD> hods;
    private List<LeaveRequest> leaveRequests;

    public LeaveManagementSystem() {
        employees = new ArrayList<>();
        hods = new ArrayList<>();
        leaveRequests = new ArrayList<>();

        // Default Employees
        employees.add(new Employee(101, "Ravi", "CSE", "1234"));
        employees.add(new Employee(102, "Sita", "ECE", "1234"));
        employees.add(new Employee(103, "Kiran", "IT", "1234"));

        // Default HOD
        hods.add(new HOD(1, "HOD", "CSE", "1234"));
    }

    // ================= EMPLOYEE METHODS =================
    public List<Employee> getAllEmployees() {
        return employees;
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public boolean employeeIdExists(int id) {
        for (Employee emp : employees) {
            if (emp.getId() == id) {
                return true;
            }
        }
        return false;
    }

    public Employee findEmployeeById(int id) {
        for (Employee emp : employees) {
            if (emp.getId() == id) {
                return emp;
            }
        }
        return null;
    }

    public Employee findEmployeeByIdAndPassword(int id, String password) {
        for (Employee emp : employees) {
            if (emp.getId() == id && emp.getPassword().equals(password)) {
                return emp;
            }
        }
        return null;
    }

    public void updateEmployee(int id, String name, String dept, String pass) {
        Employee emp = findEmployeeById(id);
        if (emp != null) {
            emp.setName(name);
            emp.setDepartment(dept);
            emp.setPassword(pass);
        }
    }

    public void deleteEmployee(int id) {
        Employee emp = findEmployeeById(id);
        if (emp != null) {
            employees.remove(emp);
        }
    }

    // ================= HOD METHODS =================
    public void addHOD(HOD hod) {
        hods.add(hod);
    }

    public List<HOD> getAllHODs() {
        return hods;
    }

    public HOD findHODByIdAndPassword(int id, String password) {
        for (HOD hod : hods) {
            if (hod.getId() == id && hod.getPassword().equals(password)) {
                return hod;
            }
        }
        return null;
    }

    // ================= LEAVE REQUEST METHODS =================
    public int getNextLeaveRequestId() {
        return leaveRequests.size() + 1;
    }

    public void addLeaveRequest(LeaveRequest request) {
        leaveRequests.add(request);
    }

    public List<LeaveRequest> getAllLeaveRequests() {
        return leaveRequests;
    }

    public List<LeaveRequest> getLeaveRequestsForEmployee(int employeeId) {
        List<LeaveRequest> result = new ArrayList<>();
        for (LeaveRequest req : leaveRequests) {
            if (req.getEmployeeId() == employeeId) {
                result.add(req);
            }
        }
        return result;
    }

    public boolean approveLeaveRequest(int requestId) {
        for (LeaveRequest req : leaveRequests) {
            if (req.getRequestId() == requestId) {

                if (!req.getStatus().equalsIgnoreCase("Pending")) {
                    return false;
                }

                Employee emp = findEmployeeById(req.getEmployeeId());
                if (emp == null) {
                    return false;
                }

                int days = req.getNumberOfDays();
                String type = req.getLeaveType().trim().toLowerCase();

                if (type.equals("casual leave") || type.equals("cl")) {
                    if (emp.getCasualLeaveBalance() >= days) {
                        emp.setCasualLeaveBalance(emp.getCasualLeaveBalance() - days);
                        req.setStatus("Approved");
                        return true;
                    } else {
                        req.setStatus("Rejected - Insufficient Balance");
                        return false;
                    }
                } else if (type.equals("sick leave") || type.equals("sl")) {
                    if (emp.getSickLeaveBalance() >= days) {
                        emp.setSickLeaveBalance(emp.getSickLeaveBalance() - days);
                        req.setStatus("Approved");
                        return true;
                    } else {
                        req.setStatus("Rejected - Insufficient Balance");
                        return false;
                    }
                } else if (type.equals("earned leave") || type.equals("el")) {
                    if (emp.getEarnedLeaveBalance() >= days) {
                        emp.setEarnedLeaveBalance(emp.getEarnedLeaveBalance() - days);
                        req.setStatus("Approved");
                        return true;
                    } else {
                        req.setStatus("Rejected - Insufficient Balance");
                        return false;
                    }
                } else {
                    req.setStatus("Approved");
                    return true;
                }
            }
        }
        return false;
    }

    public void rejectLeaveRequest(int requestId) {
        for (LeaveRequest req : leaveRequests) {
            if (req.getRequestId() == requestId) {
                req.setStatus("Rejected");
                return;
            }
        }
    }

    // ================= PUBLIC HOLIDAYS =================
    public String getPublicHolidaysText() {
        return "========= PUBLIC HOLIDAYS CALENDAR =========\n\n"
                + "1. January 1   - New Year's Day\n"
                + "2. January 14  - Bhogi\n"
                + "3. January 15  - Sankranti / Pongal\n"
                + "4. January 16  - Kanuma\n"
                + "5. January 26  - Republic Day\n\n"
                + "6. February 26 - Maha Shivaratri\n\n"
                + "7. March 14    - Holi\n"
                + "8. March 31    - Ramzan / Eid-ul-Fitr\n\n"
                + "9. April 6     - Sri Rama Navami\n"
                + "10. April 14   - Dr. B.R. Ambedkar Jayanti\n"
                + "11. April 18   - Good Friday\n\n"
                + "12. May 1      - Labour Day\n"
                + "13. June 7     - Bakrid / Eid al-Adha\n\n"
                + "14. August 15  - Independence Day\n"
                + "15. August 16  - Krishna Janmashtami\n"
                + "16. August 27  - Vinayaka Chavithi\n\n"
                + "17. October 2  - Gandhi Jayanti\n"
                + "18. October 19 - Dussehra / Vijaya Dashami\n\n"
                + "19. November 8 - Diwali / Deepavali\n\n"
                + "20. December 25 - Christmas\n\n"
                + "Note:\n"
                + "- Sundays and 2nd Saturdays are regular holidays.\n"
                + "- Public holidays are not counted as leave.\n";
    }

    // ================= LEAVE POLICY =================
    public String getOrganizationLeavePolicy() {
        return "========= LEAVE MANAGEMENT SYSTEM POLICY =========\n\n"
                + "1. Casual Leave (CL)  : 12 Days per year\n"
                + "2. Sick Leave (SL)    : 10 Days per year\n"
                + "3. Earned Leave (EL)  : 15 Days per year\n"
                + "4. Total Leave        : 37 Days per year\n\n"
                + "5. Leave requires HOD approval.\n"
                + "6. Leave balance reduces only after approval.\n"
                + "7. If leave balance is insufficient, request cannot be approved.\n"
                + "8. Rejected requests do not affect leave balance.\n"
                + "9. Public holidays are not counted as leave.\n"
                + "10. Employees should apply leave with valid reason and dates.\n";
    }

    public String getLeaveBalanceText(Employee employee) {
        if (employee == null) {
            return "Employee not found.";
        }

        return "========= LEAVE BALANCE =========\n\n"
                + "Employee Name : " + employee.getName() + "\n"
                + "Employee ID   : " + employee.getId() + "\n\n"
                + "Casual Leave  : " + employee.getCasualLeaveBalance() + "\n"
                + "Sick Leave    : " + employee.getSickLeaveBalance() + "\n"
                + "Earned Leave  : " + employee.getEarnedLeaveBalance() + "\n"
                + "Total Leaves  : " + employee.getTotalLeaveBalance() + "\n";
    }
}