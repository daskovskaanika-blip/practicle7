package tatata;

public class WorkDay extends TimeRecord {

    protected String start_time;
    protected String end_time;
    protected double hours_worked;

    public WorkDay(int id, int employee_id, String date,
                   String start_time, String end_time, double hours_worked) throws InvalidWorkHoursException {
        super(id, employee_id, date, hours_worked, "Active");

        this.start_time = start_time;
        this.end_time = end_time;
        this.hours_worked = hours_worked;
    }

    @Override
    public void startWork() {
        System.out.println("початок роботи о " + start_time);
    }

    @Override
    public void endWork() {
        System.out.println("кінець роботи о " + end_time);
    }

    @Override
    public void processRecord() {
        System.out.println("звичайний робочий день: " + getDate());
        System.out.println("відпрацьовано годин: " + hours_worked);
    }

    @Override
    public String toString() {
        return "WorkDay{id=" + getId() +
                ", date='" + getDate() +
                "', start='" + start_time +
                "', end='" + end_time +
                "', hours=" + hours_worked + "}";
    }
}