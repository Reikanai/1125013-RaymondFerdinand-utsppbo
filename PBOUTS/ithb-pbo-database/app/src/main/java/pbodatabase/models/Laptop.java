package pbodatabase.models;

import pbodatabase.enums.OperatingSystem;
import pbodatabase.interfaces.RAMReplaceable;
import pbodatabase.interfaces.StorageReplaceable;

public class Laptop extends Device implements RAMReplaceable, StorageReplaceable {
    public Laptop(String brand, String model, OperatingSystem operatingSystem, int ramSize, int storageSize) {
        super(brand, model, operatingSystem, ramSize, storageSize);
    }

    @Override
    public void replaceRAM(int ramSize) {
        System.out.println("RAM Laptop " + brand + " diganti jadi : " + ramSize + "GB");
    }

    @Override
    public void replaceStorage(int storageSize) {
        System.out.println("Storage Laptop " + brand + " diganti jadi :  " + storageSize + "GB");
    }

    @Override
    public String getPrintDetail() {
        return "Laptop [" + super.getPrintDetail() + "]";
    }
}