package tatata;

public class Admin extends User {

    private String fullName;
    private String login;
    private String role;

    public Admin(int id, String fullName, String login, String role) {
        super(id);

        if (fullName == null || fullName.isBlank() || login == null || login.isBlank()) {
            throw new InvalidUserDataException("Ім'я або логін адміністратора не можуть бути порожніми.");
        }
        if (role == null || role.isBlank()) {
            throw new InvalidUserDataException("Роль адміністратора не може бути порожньою.");
        }

        this.fullName = fullName;
        this.login = login;
        this.role = role;
    }

    @Override
    public void showInfo() {
        System.out.println("aдміністратор: " + fullName);
        System.out.println("логін: " + login);
        System.out.println("роль: " + role);
    }

    @Override
    public String getFullName() {
        return fullName;
    }

    @Override
    public String getRole() {
        return role;
    }

    @Override
    public void setContactInfo(String email, String phone) throws InvalidContactDataException {
        throw new InvalidContactDataException("Контакти адміністратора не змінюються.");
    }

    @Override
    public String getContactInfo() {
        return "контактні дані відсутні";
    }

    public void viewEmployeeInfo(User employee) {
        if (employee == null) {
            throw new InvalidUserDataException("неможливо переглянути дані порожнього користувача (null).");
        }
        System.out.println("адміністратор переглядає працівника:");
        employee.showInfo();
    }

    public void viewTimeRecord(TimeRecord record) throws MissingTimeRecordException {
        if (record == null) {
            throw new MissingTimeRecordException("запис робочого часу відсутній (null).");
        }
        System.out.println("адміністратор переглядає запис:");
        record.processRecord();
    }

    @Override
    public String toString() {
        return "Admin{id=" + id +
                ", name='" + fullName +
                "', role='" + role + "'}";
    }
}