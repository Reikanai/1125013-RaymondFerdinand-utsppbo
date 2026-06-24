package pbodatabase.controllers;

import pbodatabase.models.*;
import java.util.ArrayList;

public class DeviceController {
    private ArrayList<Device> daftarDevice;

    public DeviceController() {
        daftarDevice = new ArrayList<>();
    }

    public void addDevice(Device device) {
        daftarDevice.add(device);
    }

    public ArrayList<Device> getAllDevices() {
        return daftarDevice;
    }
}