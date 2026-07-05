package w9_exception_generic.controller;

import w9_exception_generic.model.Result;
import w9_exception_generic.model.SessionService;
import w9_exception_generic.model.User;

public class SessionController {
    private SessionService service;
    private User session = null;

    public SessionController(SessionService service) { this.service = service; }

    public Result<String> login(String username, String password) {
        if (session != null) return Result.error("Sudah login, silahkan logout lebih dahulu");
        
        Result<User> res = service.login(username, password);
        if (res.isStatus()) {
            session = res.getData();
            return Result.success("Login berhasil");
        }
        return Result.error(res.getErrorMessage());
    }

    public Result<User> getUserInfo() {
        if (session == null) return Result.error("Silahkan login dulu");
        return Result.success(session);
    }

    public Result<String> logout() {
        if (session == null) return Result.error("Silahkan login dulu");
        session = null;
        return Result.success("Logout berhasil");
    }
}
