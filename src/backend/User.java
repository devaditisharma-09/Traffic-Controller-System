package backend;

public class User {
    private int id;
    private String full_Name;
    private String email;
    private String password;
    private String phone;

    public User() {}
    public User(String fullName, String email, String password, String phone, String role) {
        this.full_Name = fullName;
        this.email = email;
        this.password = password;
        this.phone = phone;
    }

}
