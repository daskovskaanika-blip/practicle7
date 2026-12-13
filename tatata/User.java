package tatata;

public abstract class User {

    protected int id;

    public User(int id) {
        if (id <= 0) {
            throw new InvalidUserDataException("ID користувача має бути додатним: " + id);
        }
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public abstract void showInfo();

    public abstract String getFullName();

    public abstract String getRole();

    public abstract void setContactInfo(String email, String phone) throws InvalidContactDataException;

    public abstract String getContactInfo();
}