package w9_exception_generic.model;

import java.util.ArrayList;
import java.util.List;

public class SessionServiceExc {
    private List<User> db = new ArrayList<>();

    public SessionServiceExc() {
        db.add(new User("Andi", "andi@mail.com", "andi123", "pass1"));
        db.add(new User("Budi", "budi@mail.com", "budi123", "pass2"));
    }

    public User login(String username, String password) throws AuthException {
        for (User u : db) {
            if (u.getUsername().equals(username) && u.getPassword().equals(password)) return u;
        }
        throw new AuthException("User tidak ditemukan");
    }
}
