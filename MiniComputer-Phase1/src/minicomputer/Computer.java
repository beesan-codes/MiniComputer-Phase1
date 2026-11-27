package minicomputer;

public class Computer {

    private String name;
    private CPU cpu;
    private RAM ram;
    private Storage storage;
    private boolean poweredOn;

    public Computer(String name, CPU cpu, RAM ram, Storage storage) {

        if (name == null || name.equals("")) {
            System.out.println("Invalid computer name. Using MyPC.");
            this.name = "MyPC";
        } else {
            this.name = name;
        }

        if (cpu == null) {
            System.out.println("CPU is missing. Using Default CPU.");
            this.cpu = new CPU("Default CPU", 1, 1.0);
        } else {
            this.cpu = cpu;
        }

        if (ram == null) {
            System.out.println("RAM is missing. Using 1 MB RAM.");
            this.ram = new RAM(1);
        } else {
            this.ram = ram;
        }

        if (storage == null) {
            System.out.println("Storage is missing. Using 1 GB Storage.");
            this.storage = new Storage("Default Storage", 1);
        } else {
            this.storage = storage;
        }

        this.poweredOn = false;
    }

    public String getName() {
        return name;
    }

    public CPU getCPU() {
        return cpu;
    }

    public RAM getRAM() {
        return ram;
    }

    public Storage getStorage() {
        return storage;
    }

    public boolean powerOn() {

        if (poweredOn == true) {
            return false;
        }

        poweredOn = true;
        return true;
    }

    public boolean shutDown() {

        if (poweredOn == false) {
            return false;
        }

        poweredOn = false;
        return true;
    }

    public void displayPowerStatus() {

        if (poweredOn == true) {
            System.out.println("Power Status: ON");
        } else {
            System.out.println("Power Status: OFF");
        }
    }

    public void displaySpecs() {

        System.out.println("===== COMPUTER SPECIFICATIONS =====");
        System.out.println("Computer Name: " + name);

        displayPowerStatus();

        System.out.println("\n--- CPU ---");
        cpu.displaySpecs();

        System.out.println("\n--- RAM ---");
        ram.displayInfo();

        System.out.println("\n--- STORAGE ---");
        storage.displaySpecs();
    }
}