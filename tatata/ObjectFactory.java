package tatata;

public class ObjectFactory {

    public static User createEmployee(int id, String firstName,
                                      String lastName, String position) {
        User employee = new Employee(id, firstName, lastName, position);
        DatabaseStorage.addUser(employee);
        return employee;
    }

    public static User createAdmin(int id, String fullName,
                                   String login, String role) {
        User admin = new Admin(id, fullName, login, role);
        DatabaseStorage.addUser(admin);
        return admin;
    }

    public static TimeRecord createWorkDay(int id, int employeeId,
                                           String date, String startTime,
                                           String endTime, double hoursWorked) throws InvalidWorkHoursException, MissingTimeRecordException {
        TimeRecord workDay = new WorkDay(
                id, employeeId, date, startTime, endTime, hoursWorked
        );
        DatabaseStorage.addWorkDay(workDay);
        return workDay;
    }

    public static TimeRecord createRemoteWorkDay(int id, int employeeId,
                                                 String date, String startTime,
                                                 String endTime, double hoursWorked) throws InvalidWorkHoursException, MissingTimeRecordException {
        TimeRecord workDay = new RemoteWorkDay(
                id, employeeId, date, startTime, endTime, hoursWorked
        );
        DatabaseStorage.addWorkDay(workDay);
        return workDay;
    }
}