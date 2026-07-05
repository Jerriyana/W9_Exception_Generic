package w9_exception_generic.view;

import w9_exception_generic.controller.SessionController;
import w9_exception_generic.model.Result;
import w9_exception_generic.model.User;
import java.util.Scanner;

public class SessionView {
    private SessionController controller;

    public SessionView(SessionController controller) { this.controller = controller; }

    public void render() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n[GENERIC] 1.Login | 2.Info | 3.Logout | 4.Exit");
            System.out.print("Pilih: ");
            String input = sc.nextLine();

            switch (input) {
                case "1":
                    System.out.print("User: "); String u = sc.nextLine();
                    System.out.print("Pass: "); String p = sc.nextLine();
                    Result<String> rLogin = controller.login(u, p);
                    System.out.println(rLogin.isStatus() ? "[OK] " + rLogin.getData() : "[ERR] " + rLogin.getErrorMessage());
                    break;
                case "2":
                    Result<User> rInfo = controller.getUserInfo();
                    System.out.println(rInfo.isStatus() ? "[INFO] " + rInfo.getData() : "[ERR] " + rInfo.getErrorMessage());
                    break;
                case "3":
                    Result<String> rLogout = controller.logout();
                    System.out.println(rLogout.isStatus() ? "[OK] " + rLogout.getData() : "[ERR] " + rLogout.getErrorMessage());
                    break;
                case "4": return;
            }
        }
    }
}