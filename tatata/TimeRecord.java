package tatata;

public abstract class TimeRecord {

    private int id;
    private int employee_id;
    private String date;
    private double hours;
    private String status;

    public TimeRecord(int id, int employee_id, String date,
                      double hours, String status) throws InvalidWorkHoursException {
        if (hours <= 0 || hours > 24) {
            throw new InvalidWorkHoursException("некоректна кількість годин: " + hours + " (допустимо від 0 до 24).");
        }

        this.id = id;
        this.employee_id = employee_id;
        this.date = date;
        this.hours = hours;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public int getEmployeeId() {
        return employee_id;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public double getHours() {
        return hours;
    }

    public void setHours(double hours) throws InvalidWorkHoursException {
        if (hours <= 0 || hours > 24) {
            throw new InvalidWorkHoursException("некоректна кількість годин: " + hours);
        }
        this.hours = hours;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public abstract void startWork();

    public abstract void endWork();

    public abstract void processRecord();

    public static void systemInfo() {
        System.out.println("TimeRecord: облік робочого часу.");
    }

    @Override
    public String toString() {
        return "TimeRecord{id=" + id +
                ", employee_id=" + employee_id +
                ", date='" + date +
                "', hours=" + hours +
                ", status='" + status + "'}";
    }
}