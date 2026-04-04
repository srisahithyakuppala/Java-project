package LeaveManagementSystem;

public class Employee {
    private int id;
    private String name;
    private String department;
    private String password;

    private int casualLeaveBalance;
    private int sickLeaveBalance;
    private int earnedLeaveBalance;

    public Employee(int id, String name, String department, String password) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.password = password;

        this.casualLeaveBalance = 12;
        this.sickLeaveBalance = 10;
        this.earnedLeaveBalance = 15;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEmployeeId() {
        return String.valueOf(id);
    }

    public String getUsername() {
        return String.valueOf(id);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getCasualLeaveBalance() {
        return casualLeaveBalance;
    }

    public void setCasualLeaveBalance(int casualLeaveBalance) {
        this.casualLeaveBalance = casualLeaveBalance;
    }

    public int getSickLeaveBalance() {
        return sickLeaveBalance;
    }

    public void setSickLeaveBalance(int sickLeaveBalance) {
        this.sickLeaveBalance = sickLeaveBalance;
    }

    public int getEarnedLeaveBalance() {
        return earnedLeaveBalance;
    }

    public void setEarnedLeaveBalance(int earnedLeaveBalance) {
        this.earnedLeaveBalance = earnedLeaveBalance;
    }

    public int getTotalLeaveBalance() {
        return casualLeaveBalance + sickLeaveBalance + earnedLeaveBalance;
    }

    @Override
    public String toString() {
        return "ID: " + id
                + ", Name: " + name
                + ", Dept: " + department
                + ", CL: " + casualLeaveBalance
                + ", SL: " + sickLeaveBalance
                + ", EL: " + earnedLeaveBalance;
    }
}