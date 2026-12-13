package tatata;

public class RemoteWorkDay extends WorkDay {

    public RemoteWorkDay(int id, int employee_id, String date,
                         String start_time, String end_time,
                         double hours_worked) throws InvalidWorkHoursException {
        super(id, employee_id, date, start_time, end_time, hours_worked);
    }

    @Override
    public void processRecord() {
        System.out.println("дистанційний робочий день: " + getDate());
        System.out.println("відпрацьовано годин: " + hours_worked);
    }
}