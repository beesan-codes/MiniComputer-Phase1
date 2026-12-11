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
            System.out.println("Storage is missing. Using Default HDD.");
            this.storage = new HDD("Default HDD", 1);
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

    // Replace CPU
    public boolean replaceCPU(CPU newCPU) {

        if (poweredOn == true || newCPU == null) {
            return false;
        }

        this.cpu = newCPU;
        return true;
    }

    // Replace RAM
    public boolean replaceRAM(RAM newRAM) {

        if (poweredOn == true || newRAM == null) {
            return false;
        }

        this.ram = newRAM;
        return true;
    }

    // Replace Storage
    public boolean replaceStorage(Storage newStorage) {

        if (poweredOn == true || newStorage == null) {
            return false;
        }

        this.storage = newStorage;
        return true;
    }

    // Storage operations
    public boolean readStorage(int numberOfInstructions) {
        return storage.read(numberOfInstructions);
    }

    public boolean writeProgram(Program program) {
        return storage.write(program);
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