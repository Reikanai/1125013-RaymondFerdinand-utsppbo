package pbodatabase.models;

import pbodatabase.enums.OperatingSystem;
import pbodatabase.interfaces.CPUReplaceable;
import pbodatabase.interfaces.GPUReplaceable;
import pbodatabase.interfaces.RAMReplaceable;
import pbodatabase.interfaces.StorageReplaceable;

public class Komputer extends Device implements RAMReplaceable, StorageReplaceable, CPUReplaceable, GPUReplaceable {
    private String cpu;
    private String gpu;

    public Komputer(String brand, String model, OperatingSystem operatingSystem, int ramSize, int storageSize,
            String cpu, String gpu) {
        super(brand, model, operatingSystem, ramSize, storageSize);
        this.cpu = cpu;
        this.gpu = gpu;
    }

    public String getCpu() {
        return cpu;
    }

    public String getGpu() {
        return gpu;
    }

    @Override
    public void replaceRAM(int ramSize) {
        System.out.println("RAM diganti : " + ramSize + "GB");
    }

    @Override
    public void replaceStorage(int storageSize) {
        System.out.println("Storage diganti : " + storageSize + "GB");
    }

    @Override
    public void replaceCPU(String cpu) {
        System.out.println("CPU diganti :  " + cpu);
    }

    @Override
    public void replaceGPU(String gpu) {
        System.out.println("GPU diganti : " + gpu);
    }

    @Override
    public String getPrintDetail() {
        return "Komputer [" + super.getPrintDetail() + ", CPU : " + cpu + ", GPU : " + gpu + "]";
    }
}