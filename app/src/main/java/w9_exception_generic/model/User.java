package w9_exception_generic.model;

public class User {
    private String nama, email, username, password;

    public User(String nama, String email, String username, String password) {
        this.nama = nama; this.email = email;
        this.username = username; this.password = password;
    }

    public String getNama() { return nama; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }

    @Override
    public String toString() { return "User{nama='" + nama + "', email='" + email + "'}"; }
}