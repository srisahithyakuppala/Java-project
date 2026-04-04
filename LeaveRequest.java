package LeaveManagementSystem;

import java.time.LocalDate;

public class LeaveRequest {
    private int requestId;
    private int employeeId;
    private String leaveType;
    private LocalDate fromDate;
    private LocalDate toDate;
    private String reason;
    private String status;

    public LeaveRequest(int requestId, int employeeId, String leaveType,
                        LocalDate fromDate, LocalDate toDate,
                        String reason, String status) {
        this.requestId = requestId;
        this.employeeId = employeeId;
        this.leaveType = leaveType;
        this.fromDate = fromDate;
        this.toDate = toDate;
        this.reason = reason;
        this.status = status;
    }

    // ===== NEW METHODS =====
    public int getRequestId() {
        return requestId;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getLeaveType() {
        return leaveType;
    }

    public LocalDate getFromDate() {
        return fromDate;
    }

    public LocalDate getToDate() {
        return toDate;
    }

    public String getReason() {
        return reason;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getNumberOfDays() {
        if (fromDate == null || toDate == null) {
            return 1;
        }
        int days = (int) (toDate.toEpochDay() - fromDate.toEpochDay()) + 1;
        return Math.max(days, 1);
    }

    // ===== OLD COMPATIBILITY METHODS =====
    public int getId() {
        return requestId;
    }

    public String getType() {
        return leaveType;
    }

    public LocalDate getFrom() {
        return fromDate;
    }

    public LocalDate getTo() {
        return toDate;
    }

    @Override
    public String toString() {
        return "Request ID: " + requestId
                + ", Employee ID: " + employeeId
                + ", Type: " + leaveType
                + ", From: " + fromDate
                + ", To: " + toDate
                + ", Reason: " + reason
                + ", Status: " + status;
    }
}