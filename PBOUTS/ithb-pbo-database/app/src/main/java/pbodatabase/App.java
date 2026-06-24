package pbodatabase;

import pbodatabase.controllers.DeviceController;
import pbodatabase.views.DeviceView;

public class App {
    public static void main(String[] args) {

        DeviceController controller = new DeviceController();
        DeviceView view = new DeviceView(controller);
        
        view.displayMenu();
    }
}