package pbodatabase.models;

import pbodatabase.enums.OperatingSystem;
import pbodatabase.interfaces.Callable;

public class Handphone extends Device implements Callable {
    public Handphone(String brand, String model, OperatingSystem operatingSystem, int ramSize, int storageSize) {
        super(brand, model, operatingSystem, ramSize, storageSize);
    }

    @Override
    public void makeCall() {
        System.out.println("Handphone : " + brand + " sedang memanggil...");
    }

    @Override
    public String getPrintDetail() {
        return "Handphone [" + super.getPrintDetail() + "]";
    }
}