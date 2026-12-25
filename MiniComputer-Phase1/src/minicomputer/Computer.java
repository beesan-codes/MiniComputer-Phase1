package minicomputer;

import java.util.ArrayList;
import java.util.List;

public class Computer {

    private String name;
    private CPU cpu;
    private RAM ram;
    private Storage storage;
    private boolean poweredOn;
    private List<Connectable> peripherals;

    // Constructor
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
        this.peripherals = new ArrayList<>();
    }

    // ==================== Getters ====================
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

    // معرفة حالة تشغيل الكمبيوتر
    public boolean isPoweredOn() {
        return poweredOn;
    }

    // ==================== Power Operations ====================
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

    // ==================== Hardware Upgrades ====================
    // استبدال البروسيسور
    public boolean replaceCPU(CPU newCPU) {

        if (poweredOn == true || newCPU == null) {
            return false;
        }

        this.cpu = newCPU;
        return true;
    }

    // استبدال الرام
    public boolean replaceRAM(RAM newRAM) {

        if (poweredOn == true || newRAM == null) {
            return false;
        }

        this.ram = newRAM;
        return true;
    }

    // استبدال وحدة التخزين
    public boolean replaceStorage(Storage newStorage) {

        if (poweredOn == true || newStorage == null) {
            return false;
        }

        this.storage = newStorage;
        return true;
    }

    // ==================== Storage Operations ====================
    public boolean readStorage(int numberOfInstructions) {
        return storage.read(numberOfInstructions);
    }

    public boolean writeProgram(Program program) {
        return storage.write(program);
    }

// ==================== Program Execution ====================
    public void runProgram(String programName) throws ComputerException {

        if (!poweredOn) {
            throw new ComputerPoweredOffException(
                    "Cannot execute program. Computer is turned off."
            );
        }

        if (programName == null || programName.trim().isEmpty()) {
            throw new ComputerException("Invalid program name.");
        }

        boolean programLoaded = false;

        try {

            // 1. Read the program from Storage
            Program program = storage.readProgram(programName.trim());

            if (program == null) {
                throw new ComputerException(
                        "Program not found or could not be read from Storage."
                );
            }

            System.out.println("\nLoading program: " + program.getName());

            // 2. Load the program into RAM
            ram.loadProgram(program);
            programLoaded = true;

            System.out.println("Program loaded successfully into RAM.");

            // 3. Execute the program using CPU
            System.out.println("\nStarting CPU execution...");
            cpu.executeProgram(ram);

        } finally {

            // 4. Clean RAM and reset CPU registers
            if (programLoaded) {
                ram.unloadProgram();
            }

            cpu.resetRegisters();
        }
    }

    // ==================== Peripheral Devices ====================
    // توصيل جهاز طرفي
    public boolean connectPeripheral(Connectable device) {

        if (device == null) {
            return false;
        }

        if (peripherals.contains(device) || device.isConnected()) {
            return false;
        }

        if (device.connect()) {
            peripherals.add(device);
            return true;
        }

        return false;
    }

    // فصل جهاز طرفي
    public boolean disconnectPeripheral(Connectable device) {

        if (device == null || !peripherals.contains(device)) {
            return false;
        }

        if (device.disconnect()) {
            peripherals.remove(device);
            return true;
        }

        return false;
    }

    // فصل جهاز طرفي باستخدام اسمه
    public boolean disconnectPeripheralByName(String deviceName) {

        if (deviceName == null || deviceName.trim().isEmpty()) {
            return false;
        }

        for (int i = 0; i < peripherals.size(); i++) {

            Connectable device = peripherals.get(i);

            if (device.getDeviceName().equalsIgnoreCase(deviceName.trim())) {

                device.disconnect();
                peripherals.remove(i);
                return true;
            }
        }

        return false;
    }

    // عرض جميع الأجهزة الطرفية المتصلة
    public void displayConnectedDevices() {

        System.out.println("\n--- CONNECTED PERIPHERALS ---");

        if (peripherals.isEmpty()) {
            System.out.println("No peripheral devices connected.");
            return;
        }

        for (int i = 0; i < peripherals.size(); i++) {

            Connectable device = peripherals.get(i);

            System.out.println((i + 1) + ". " + device.getDeviceName()
                    + " [" + device.getClass().getSimpleName()
                    + "] - Connected: " + device.isConnected());
        }
    }

    // ==================== Display Operations ====================
    // عرض حالة تشغيل الكمبيوتر
    public void displayPowerStatus() {

        if (poweredOn == true) {
            System.out.println("Power Status: ON");
        } else {
            System.out.println("Power Status: OFF");
        }
    }

    // عرض مواصفات الكمبيوتر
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

        displayConnectedDevices();
    }
}
