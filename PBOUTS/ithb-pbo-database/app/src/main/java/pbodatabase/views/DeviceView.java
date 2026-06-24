package pbodatabase.views;

import pbodatabase.controllers.DeviceController;
import pbodatabase.enums.OperatingSystem;
import pbodatabase.models.*;
import java.util.Scanner;

public class DeviceView {
    private DeviceController controller;
    private Scanner scanner;

    public DeviceView(DeviceController controller) {
        this.controller = controller;
        this.scanner = new Scanner(System.in);
    }

    public void displayMenu() {
        int pilihan = -1;
        while (pilihan != 0) {
            System.out.println("\n === Menu ===");
            System.out.println("1.Tabah Device");
            System.out.println("2.Tampilkan Device");
            System.out.println("0.Keluar");
            System.out.print("Pilih menu : ");
            pilihan = scanner.nextInt();
            scanner.nextLine();

            switch (pilihan) {
                case 1:
                    tambahDeviceView();
                    break;
                case 2:
                    tampilkanDeviceView();
                    break;
                case 0:
                    System.out.println("Exit.");
                    break;
                default:
                    System.out.println("Pilihan tdak valid");
            }
        }
    }

    private void tambahDeviceView() {
        System.out.println("\nPilih device untuk ditambah : ");
        System.out.println("1. Handphone\n2. Laptop\n3. Komputer");
        System.out.print("Pilih opsi : ");
        int tipe = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Masukkan Brand : ");
        String brand = scanner.nextLine();
        System.out.print("Masukkan Model : ");
        String model = scanner.nextLine();

        System.out.print("Pilih OS : (1.Android, 2.iOS, 3.Windows, 4.Linux, 5.Mac) : ");
        int osPilihan = scanner.nextInt();
        OperatingSystem os = switch (osPilihan) {
            case 1 -> OperatingSystem.ANDROID;
            case 2 -> OperatingSystem.IOS;
            case 3 -> OperatingSystem.WINDOWS;
            case 4 -> OperatingSystem.LINUX;
            case 5 -> OperatingSystem.MAC;
            default -> OperatingSystem.WINDOWS;
        };

        System.out.print("Masukkan Ukuran RAM (GB) : ");
        int ram = scanner.nextInt();
        System.out.print("Masukkan Ukran Storage (GB) : ");
        int storage = scanner.nextInt();
        scanner.nextLine();

        if (tipe == 1) {
            controller.addDevice(new Handphone(brand, model, os, ram, storage));
        } else if (tipe == 2) {
            controller.addDevice(new Laptop(brand, model, os, ram, storage));
        } else if (tipe == 3) {
            System.out.print("Masukkan tipe CPU : ");
            String cpu = scanner.nextLine();
            System.out.print("Masukkan tipe GPU : ");
            String gpu = scanner.nextLine();
            controller.addDevice(new Komputer(brand, model, os, ram, storage, cpu, gpu));
        }
        System.out.println("Device sukses ditambahkan.");
    }

    private void tampilkanDeviceView() {
        System.out.println("\n=== Daftar Device ===");
        if (controller.getAllDevices().isEmpty()) {
            System.out.println("kosong, blm ada device.");
        } else {
            for (Device d : controller.getAllDevices()) {
                System.out.println(d.getPrintDetail());
            }
        }
    }
}