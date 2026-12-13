package tatata;

public class Main {

    public static void main(String[] args) {

        TimeRecord.systemInfo();
        System.out.println();

        DatabaseStorage.initStorage(10);

        User employee = ObjectFactory.createEmployee(
                1, "вероніка", "дашковська", "програміст"
        );

        try {
            employee.setContactInfo("veronika@company.com", "+380501234567");
        } catch (InvalidContactDataException e) {
            System.out.println("помилка контактів: " + e.getMessage());
        }

        User admin = ObjectFactory.createAdmin(
                1, "головний Адмін", "admin", "SUPER_ADMIN"
        );

        TimeRecord workDay = null;
        TimeRecord remoteDay = null;

        try {
            workDay = ObjectFactory.createWorkDay(
                    1, 1, "29.09.26", "09:00", "18:00", 8.0
            );
            remoteDay = ObjectFactory.createRemoteWorkDay(
                    2, 1, "30.09.26", "10:00", "18:00", 7.0
            );
        } catch (InvalidWorkHoursException | MissingTimeRecordException e) {
            System.out.println("помилка створення запису часу: " + e.getMessage());
        }

        System.out.println("=== інформація про працівника ===");
        employee.showInfo();
        System.out.println("контакти: " + employee.getContactInfo());
        System.out.println();

        System.out.println("=== інформація про адміністратора ===");
        admin.showInfo();
        System.out.println();

        System.out.println("=== робочий час ===");
        if (workDay != null) {
            workDay.startWork();
            workDay.endWork();
        }
        System.out.println();

        if (remoteDay != null) {
            remoteDay.startWork();
            remoteDay.endWork();
        }
        System.out.println();

        System.out.println("=== перегляд записів адміністратором ===");
        Admin administrator = (Admin) admin;
        administrator.viewEmployeeInfo(employee);

        try {
            administrator.viewTimeRecord(workDay);
            administrator.viewTimeRecord(remoteDay);
        } catch (MissingTimeRecordException e) {
            System.out.println("Помилка перегляду запису: " + e.getMessage());
        }

        System.out.println();
        DatabaseStorage.showAllStorageData();

        System.out.println("\n=== демонстрація обробки власних виключень ===");

        try {
            DatabaseStorage.initStorage(-5);
        } catch (InvalidCapacityException e) {
            System.out.println("перехоплено InvalidCapacityException: " + e.getMessage());
        }

        try {
            DatabaseStorage.getUserByIndex(99);
        } catch (InvalidStorageIndexException e) {
            System.out.println("перехоплено InvalidStorageIndexException: " + e.getMessage());
        }

        try {
            ObjectFactory.createEmployee(0, "", "Дашковська", "програміст");
        } catch (InvalidUserDataException e) {
            System.out.println("перехоплено InvalidUserDataException: " + e.getMessage());
        }

        try {
            ObjectFactory.createWorkDay(3, 1, "01.10.26", "09:00", "23:00", 30.0);
        } catch (InvalidWorkHoursException | MissingTimeRecordException e) {
            System.out.println("перехоплено виключення годин/запису: " + e.getMessage());
        }

        try {
            admin.setContactInfo("admin@company.com", "+380500000000");
        } catch (InvalidContactDataException e) {
            System.out.println("перехоплено InvalidContactDataException: " + e.getMessage());
        }

        try {
            administrator.viewTimeRecord(null);
        } catch (MissingTimeRecordException e) {
            System.out.println("перехоплено MissingTimeRecordException: " + e.getMessage());
        }
    }
}