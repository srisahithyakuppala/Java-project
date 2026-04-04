package LeaveManagementSystem;

public class HOD {
    private int id;
    private String name;
    private String department;
    private String password;

    // Old/required constructor
    public HOD(int id, String name, String password) {
        this.id = id;
        this.name = name;
        this.department = "General";
        this.password = password;
    }

    // Compatibility constructor for old GUI
    public HOD(int id, String name, String department, String password) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.password = password;
    }

    public int getId() {
        return id;
    }

    public String getUsername() {
        return String.valueOf(id);
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public String getPassword() {
        return password;
    }
}