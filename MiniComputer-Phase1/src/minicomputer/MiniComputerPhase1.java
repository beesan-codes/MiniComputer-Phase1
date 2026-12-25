package minicomputer;

import java.util.InputMismatchException;
import java.util.Scanner;

public class MiniComputerPhase1 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Computer computer = null;

        int choice = 1;

        while (choice != 0) {
            try {

                System.out.println("\n========== MAIN MENU ==========");
                System.out.println("1. Create Computer");
                System.out.println("2. Power ON");
                System.out.println("3. Shut Down");
                System.out.println("4. Show Computer Specifications");
                System.out.println("5. Show Power Status");
                System.out.println("6. Show CPU Information");
                System.out.println("7. Reset CPU Registers");
                System.out.println("8. Show RAM Information");
                System.out.println("9. Allocate RAM");
                System.out.println("10. Release RAM");
                System.out.println("11. Show Storage Information");
                System.out.println("12. Write Program");
                System.out.println("13. Remove Instructions");
                System.out.println("14. Replace CPU");
                System.out.println("15. Replace RAM");
                System.out.println("16. Replace Storage");
                System.out.println("17. Connect Keyboard");
                System.out.println("18. Connect Monitor");
                System.out.println("19. Connect Printer");
                System.out.println("20. Disconnect Peripheral");
                System.out.println("21. Show Connected Devices");
                System.out.println("22. Read Instructions");
                System.out.println("23. Run Program");
                System.out.println("0. Exit");

                System.out.print("Enter your choice: ");
                choice = input.nextInt();
                input.nextLine();

                if (choice == 0) {
                    System.out.println("Goodbye!");
                    break;
                }

                if (choice < 0 || choice > 23) {
                    System.out.println("Invalid choice.");
                    continue;
                }

                if (choice == 1) {

                    System.out.print("Computer Name: ");
                    String name = input.nextLine();

                    System.out.print("CPU Model: ");
                    String cpuModel = input.nextLine();

                    System.out.print("Number of Cores: ");
                    int cores = input.nextInt();

                    System.out.print("Clock Speed (GHz): ");
                    double speed = input.nextDouble();

                    System.out.print("RAM Capacity (MB): ");
                    int ramSize = input.nextInt();

                    System.out.println("1. HDD");
                    System.out.println("2. SSD");
                    System.out.print("Storage Type: ");
                    int storageType = input.nextInt();
                    input.nextLine();

                    System.out.print("Storage Name: ");
                    String storageName = input.nextLine();

                    System.out.print("Storage Capacity (Instructions): ");
                    int storageSize = input.nextInt();

                    if (name.trim().isEmpty()
                            || cpuModel.trim().isEmpty()
                            || storageName.trim().isEmpty()
                            || cores <= 0
                            || speed <= 0
                            || ramSize <= 0
                            || storageSize <= 0) {

                        System.out.println("Invalid specifications.");
                        continue;
                    }

                    CPU cpu = new CPU(cpuModel, cores, speed);
                    RAM ram = new RAM(ramSize);

                    Storage storage;

                    if (storageType == 1) {
                        storage = new HDD(storageName, storageSize);
                    } else if (storageType == 2) {
                        storage = new SSD(storageName, storageSize);
                    } else {
                        System.out.println("Invalid storage type.");
                        continue;
                    }

                    computer = new Computer(name, cpu, ram, storage);

                    System.out.println("Computer created successfully!");

                    continue;
                }

                if (computer == null) {
                    System.out.println("Please create a computer first.");
                    continue;
                }

                switch (choice) {

                    case 2:

                        if (computer.powerOn()) {
                            System.out.println("Computer powered ON.");
                        } else {
                            System.out.println("Computer is already ON.");
                        }

                        break;

                    case 3:

                        if (computer.shutDown()) {
                            System.out.println("Computer shut down.");
                        } else {
                            System.out.println("Computer is already OFF.");
                        }

                        break;

                    case 4:

                        computer.displaySpecs();
                        break;

                    case 5:

                        computer.displayPowerStatus();
                        break;

                    case 6:

                        computer.getCPU().displaySpecs();
                        break;

                    case 7:

                        computer.getCPU().resetRegisters();
                        System.out.println("CPU registers reset.");
                        break;

                    case 8:

                        computer.getRAM().displayInfo();
                        break;

                    case 9:

                        System.out.print("RAM to allocate (MB): ");
                        int allocate = input.nextInt();

                        if (computer.getRAM().allocateMemory(allocate)) {
                            System.out.println("RAM allocated successfully.");
                        } else {
                            System.out.println("Invalid RAM allocation.");
                        }

                        break;

                    case 10:

                        System.out.print("RAM to release (MB): ");
                        int release = input.nextInt();

                        if (computer.getRAM().releaseMemory(release)) {
                            System.out.println("RAM released successfully.");
                        } else {
                            System.out.println("Invalid RAM release.");
                        }

                        break;

                    case 11:

                        computer.getStorage().displaySpecs();
                        break;

                    case 12:

                        System.out.print("Program Name: ");
                        String programName = input.nextLine();

                        if (programName.trim().isEmpty()) {
                            System.out.println("Invalid program name.");
                            break;
                        }

                        System.out.print("Number of instructions: ");
                        int number = input.nextInt();
                        input.nextLine();

                        if (number <= 0
                                || number > computer.getStorage().getAvailableCapacity()) {

                            System.out.println("Invalid number of instructions.");
                            break;
                        }

                        Program program = new Program(programName);

                        for (int i = 0; i < number; i++) {

                            System.out.println("Instruction " + (i + 1));

                            System.out.print("Opcode: ");
                            String opcode = input.nextLine();

                            while (opcode.trim().isEmpty()) {
                                System.out.print("Enter a valid opcode: ");
                                opcode = input.nextLine();
                            }

                            System.out.print("Operand: ");
                            int operand = input.nextInt();
                            input.nextLine();

                            Instruction instruction
                                    = new Instruction(opcode, operand);

                            program.addInstruction(instruction);
                        }

                        if (computer.writeProgram(program)) {
                            System.out.println("Program written successfully.");
                        } else {
                            System.out.println("Writing failed. Check program name or storage capacity.");
                        }

                        break;

                    case 13:

                        System.out.print("Number of instructions to remove: ");
                        int remove = input.nextInt();

                        if (computer.getStorage().removeData(remove)) {
                            System.out.println("Instructions removed successfully.");
                        } else {
                            System.out.println("Invalid removal operation.");
                        }

                        break;

                    case 14:

                        if (computer.isPoweredOn()) {
                            System.out.println("Turn OFF the computer first.");
                            break;
                        }

                        System.out.print("New CPU Model: ");
                        String newCpuModel = input.nextLine();

                        System.out.print("Number of Cores: ");
                        int newCores = input.nextInt();

                        System.out.print("Clock Speed (GHz): ");
                        double newSpeed = input.nextDouble();

                        if (newCpuModel.trim().isEmpty()
                                || newCores <= 0
                                || newSpeed <= 0) {

                            System.out.println("Invalid CPU specifications.");
                            break;
                        }

                        CPU newCPU = new CPU(newCpuModel, newCores, newSpeed);

                        if (computer.replaceCPU(newCPU)) {
                            System.out.println("CPU replaced successfully.");
                        } else {
                            System.out.println("CPU replacement failed.");
                        }

                        break;

                    case 15:

                        if (computer.isPoweredOn()) {
                            System.out.println("Turn OFF the computer first.");
                            break;
                        }

                        System.out.print("New RAM Capacity (MB): ");
                        int newRamSize = input.nextInt();

                        if (newRamSize <= 0) {
                            System.out.println("Invalid RAM capacity.");
                            break;
                        }

                        RAM newRAM = new RAM(newRamSize);

                        if (computer.replaceRAM(newRAM)) {
                            System.out.println("RAM replaced successfully.");
                        } else {
                            System.out.println("RAM replacement failed.");
                        }

                        break;

                    case 16:

                        if (computer.isPoweredOn()) {
                            System.out.println("Turn OFF the computer first.");
                            break;
                        }

                        System.out.println("1. HDD");
                        System.out.println("2. SSD");

                        System.out.print("New Storage Type: ");
                        int newType = input.nextInt();
                        input.nextLine();

                        System.out.print("New Storage Name: ");
                        String newStorageName = input.nextLine();

                        System.out.print("New Storage Capacity (Instructions): ");
                        int newStorageSize = input.nextInt();

                        if (newStorageName.trim().isEmpty()
                                || newStorageSize <= 0) {

                            System.out.println("Invalid storage specifications.");
                            break;
                        }

                        Storage newStorage;

                        if (newType == 1) {
                            newStorage = new HDD(newStorageName, newStorageSize);
                        } else if (newType == 2) {
                            newStorage = new SSD(newStorageName, newStorageSize);
                        } else {
                            System.out.println("Invalid storage type.");
                            break;
                        }

                        if (computer.replaceStorage(newStorage)) {
                            System.out.println("Storage replaced successfully.");
                        } else {
                            System.out.println("Storage replacement failed.");
                        }

                        break;

                    case 17:

                        System.out.print("Keyboard Name: ");
                        String keyboardName = input.nextLine();

                        System.out.print("Keyboard Type: ");
                        String keyboardType = input.nextLine();

                        System.out.print("Number of Keys: ");
                        int keys = input.nextInt();

                        if (keyboardName.trim().isEmpty()
                                || keyboardType.trim().isEmpty()
                                || keys <= 0) {

                            System.out.println("Invalid keyboard specifications.");
                            break;
                        }

                        Keyboard keyboard
                                = new Keyboard(keyboardName, keyboardType, keys);

                        if (computer.connectPeripheral(keyboard)) {
                            System.out.println("Keyboard connected successfully.");
                        } else {
                            System.out.println("Connection failed.");
                        }

                        break;

                    case 18:

                        System.out.print("Monitor Name: ");
                        String monitorName = input.nextLine();

                        System.out.print("Screen Size (inches): ");
                        double screenSize = input.nextDouble();
                        input.nextLine();

                        System.out.print("Resolution: ");
                        String resolution = input.nextLine();

                        if (monitorName.trim().isEmpty()
                                || resolution.trim().isEmpty()
                                || screenSize <= 0) {

                            System.out.println("Invalid monitor specifications.");
                            break;
                        }

                        Monitor monitor
                                = new Monitor(monitorName, screenSize, resolution);

                        if (computer.connectPeripheral(monitor)) {
                            System.out.println("Monitor connected successfully.");
                        } else {
                            System.out.println("Connection failed.");
                        }

                        break;

                    case 19:

                        System.out.print("Printer Name: ");
                        String printerName = input.nextLine();

                        System.out.print("Ink Level (%): ");
                        int inkLevel = input.nextInt();

                        System.out.print("Paper Count: ");
                        int paperCount = input.nextInt();

                        if (printerName.trim().isEmpty()
                                || inkLevel < 0
                                || inkLevel > 100
                                || paperCount < 0) {

                            System.out.println("Invalid printer specifications.");
                            break;
                        }

                        Printer printer
                                = new Printer(printerName, inkLevel, paperCount);

                        if (computer.connectPeripheral(printer)) {
                            System.out.println("Printer connected successfully.");
                        } else {
                            System.out.println("Connection failed.");
                        }

                        break;

                    case 20:

                        computer.displayConnectedDevices();

                        System.out.print("Device Name: ");
                        String deviceName = input.nextLine();

                        if (computer.disconnectPeripheralByName(deviceName)) {
                            System.out.println("Device disconnected successfully.");
                        } else {
                            System.out.println("Device not found or disconnection failed.");
                        }

                        break;

                    case 21:

                        computer.displayConnectedDevices();
                        break;

                    case 22:

                        System.out.print("Number of instructions to read: ");
                        int read = input.nextInt();

                        if (computer.readStorage(read)) {
                            System.out.println("Reading completed successfully.");
                        } else {
                            System.out.println("Reading failed.");
                        }

                        break;

                    case 23:

                        System.out.print("Enter program name to run: ");
                        String nameToRun = input.nextLine();

                        try {

                            computer.runProgram(nameToRun);

                        } catch (ComputerPoweredOffException e) {

                            System.out.println("Execution failed: " + e.getMessage());

                        } catch (InsufficientMemoryException e) {

                            System.out.println("Memory Error: " + e.getMessage());

                        } catch (InvalidMemoryAddressException e) {

                            System.out.println("Address Error: " + e.getMessage());

                        } catch (InvalidInstructionException e) {

                            System.out.println("Instruction Error: " + e.getMessage());

                        } catch (ComputerException e) {

                            System.out.println("Computer Error: " + e.getMessage());

                        }

                        break;
                }

            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a valid number.");
                input.nextLine();
            }
        }

        input.close();
    }
}