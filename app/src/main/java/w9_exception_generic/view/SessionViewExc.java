package w9_exception_generic.view;

import w9_exception_generic.controller.SessionControllerExc;
import w9_exception_generic.model.AuthException;
import java.util.Scanner;

public class SessionViewExc {
    private SessionControllerExc controller;

    public SessionViewExc(SessionControllerExc controller) { this.controller = controller; }

    public void render() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n[EXCEPTION] 1.Login | 2.Info | 3.Logout | 4.Exit");
            System.out.print("Pilih: ");
            String input = sc.nextLine();

            try {
                switch (input) {
                    case "1":
                        System.out.print("User: "); String u = sc.nextLine();
                        System.out.print("Pass: "); String p = sc.nextLine();
                        System.out.println("[OK] " + controller.login(u, p));
                        break;
                    case "2":
                        System.out.println("[INFO] " + controller.getUserInfo());
                        break;
                    case "3":
                        System.out.println("[OK] " + controller.logout());
                        break;
                    case "4": return;
                }
            } catch (AuthException e) {
                System.out.println("[ERR] " + e.getMessage());
            }
        }
    }
}
