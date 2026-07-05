package w9_exception_generic;
import w9_exception_generic.model.SessionService;
import w9_exception_generic.controller.SessionController;
import w9_exception_generic.view.SessionView;

import w9_exception_generic.model.SessionServiceExc;
import w9_exception_generic.controller.SessionControllerExc;
import w9_exception_generic.view.SessionViewExc;

public class App {
    public static void main(String[] args) {
        
        // ==========================================
        // VERSI 1: GENERIC 
        // ==========================================
        
        // SessionService service = new SessionService();
        // SessionController controller = new SessionController(service);
        // SessionView view = new SessionView(controller);
        // view.render();
        

        // ==========================================
        // VERSI 2: EXCEPTION 
        // ==========================================
        
        SessionServiceExc serviceExc = new SessionServiceExc();
        SessionControllerExc controllerExc = new SessionControllerExc(serviceExc);
        SessionViewExc viewExc = new SessionViewExc(controllerExc);
        viewExc.render();
        
    }
}
