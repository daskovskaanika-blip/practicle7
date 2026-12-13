package tatata;

import java.util.ArrayList;
import java.util.List;

public class DatabaseStorage {

    private static int maxCapacity = 100;
    public static List<User> users = new ArrayList<>();
    public static List<TimeRecord> workDays = new ArrayList<>();

    public static void initStorage(int initialCapacity) {
        if (initialCapacity <= 0) {
            throw new InvalidCapacityException("некоректна початкова місткість сховища: " + initialCapacity);
        }
        maxCapacity = initialCapacity;
        users = new ArrayList<>(initialCapacity);
        workDays = new ArrayList<>(initialCapacity);
    }

    public static int getMaxCapacity() {
        return maxCapacity;
    }

    public static void addUser(User user) {
        if (user == null) {
            throw new InvalidUserDataException("неможливо додати порожнього користувача (null).");
        }
        users.add(user);
    }

    public static void addWorkDay(TimeRecord workDay) throws MissingTimeRecordException {
        if (workDay == null) {
            throw new MissingTimeRecordException("неможливо додати порожній запис робочого часу (null).");
        }
        workDays.add(workDay);
    }

    public static User getUserByIndex(int index) {
        if (index < 0 || index >= users.size()) {
            throw new InvalidStorageIndexException("невірний індекс користувача: " + index + " (розмір списку: " + users.size() + ")");
        }
        return users.get(index);
    }

    public static TimeRecord getWorkDayByIndex(int index) {
        if (index < 0 || index >= workDays.size()) {
            throw new InvalidStorageIndexException("невірний індекс робочого запису: " + index + " (розмір списку: " + workDays.size() + ")");
        }
        return workDays.get(index);
    }

    public static void showAllStorageData() {
        System.out.println("=== DatabaseStorage ===");
        System.out.println("максимальна місткість: " + maxCapacity);
        System.out.println("кількість користувачів: " + users.size());

        for (User user : users) {
            System.out.println(user);
        }

        System.out.println("кількість робочих записів: " + workDays.size());

        for (TimeRecord record : workDays) {
            System.out.println(record);
        }

        System.out.println("=======================");
    }
}