package pbodatabase.models;

import pbodatabase.enums.OperatingSystem;
import pbodatabase.interfaces.Powerable;
import pbodatabase.interfaces.Updatable;

public abstract class Device implements Powerable, Updatable {
    protected String brand;
    protected String model;
    protected OperatingSystem operatingSystem;
    protected int ramSize;
    protected int storageSize;

    public Device(String brand, String model, OperatingSystem operatingSystem, int ramSize, int storageSize) {
        this.brand = brand;
        this.model = model;
        this.operatingSystem = operatingSystem;
        this.ramSize = ramSize;
        this.storageSize = storageSize;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public OperatingSystem getOperatingSystem() {
        return operatingSystem;
    }

    public int getRamSize() {
        return ramSize;
    }

    public int getStorageSize() {
        return storageSize;
    }

    @Override
    public void turnOn() {
        System.out.println(brand + " " + model + " Nyala.");
    }

    @Override
    public void turnOff() {
        System.out.println(brand + " " + model + " Mati.");
    }

    @Override
    public void update() {
        System.out.println(brand + " " + model + " sedang update : " + operatingSystem + "....");
    }

    public String getPrintDetail() {
        return "Brand : " + brand + ", Model : " + model + ", OS : " + operatingSystem +
                ", RAM : " + ramSize + "Storage : " + storageSize + "GB";
    }
}