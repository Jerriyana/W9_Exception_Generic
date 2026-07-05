package w9_exception_generic.model;

import java.util.ArrayList;
import java.util.List;

public class SessionService {
    private List<User> db = new ArrayList<>();

    public SessionService() {
        db.add(new User("Andi", "andi@mail.com", "andi123", "pass1"));
        db.add(new User("Budi", "budi@mail.com", "budi123", "pass2"));
    }

    public Result<User> login(String username, String password) {
        for (User u : db) {
            if (u.getUsername().equals(username) && u.getPassword().equals(password)) {
                return Result.success(u);
            }
        }
        return Result.error("User tidak ditemukan");
    }
}
