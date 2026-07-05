package w9_exception_generic.controller;

import w9_exception_generic.model.AuthException;
import w9_exception_generic.model.SessionServiceExc;
import w9_exception_generic.model.User;

public class SessionControllerExc {
    private SessionServiceExc service;
    private User session = null;

    public SessionControllerExc(SessionServiceExc service) { this.service = service; }

    public String login(String username, String password) throws AuthException {
        if (session != null) throw new AuthException("Sudah login, silahkan logout lebih dahulu");
        session = service.login(username, password);
        return "Login berhasil";
    }

    public User getUserInfo() throws AuthException {
        if (session == null) throw new AuthException("Silahkan login dulu");
        return session;
    }

    public String logout() throws AuthException {
        if (session == null) throw new AuthException("Silahkan login dulu");
        session = null;
        return "Logout berhasil";
    }
}
