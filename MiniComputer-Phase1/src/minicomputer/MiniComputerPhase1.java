package minicomputer;

import java.util.Scanner;

public class MiniComputerPhase1 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Computer computer = null;

        int choice = -1;

        while (choice != 0) {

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
            System.out.println("12. Store Data");
            System.out.println("13. Remove Data");
            System.out.println("0. Exit");
            System.out.println("===============================");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine();

            if (choice == 0) {
                System.out.println("Goodbye!");
                break;
            }

            if (choice == 1) {

                System.out.println("\n===== CREATE COMPUTER =====");

                System.out.print("Computer Name: ");
                String name = input.nextLine();

                while (name.trim().equals("")) {
                    System.out.print("Enter a valid computer name: ");
                    name = input.nextLine();
                }

                System.out.print("CPU Model: ");
                String cpuModel = input.nextLine();

                while (cpuModel.trim().equals("")) {
                    System.out.print("Enter a valid CPU model: ");
                    cpuModel = input.nextLine();
                }

                System.out.print("Number of Cores: ");
                int cores = input.nextInt();

                while (cores <= 0) {
                    System.out.print("Enter positive number of cores: ");
                    cores = input.nextInt();
                }

                System.out.print("Clock Speed (GHz): ");
                double speed = input.nextDouble();

                while (speed <= 0) {
                    System.out.print("Enter positive clock speed: ");
                    speed = input.nextDouble();
                }

                System.out.print("RAM Capacity (MB): ");
                int ramSize = input.nextInt();

                while (ramSize <= 0) {
                    System.out.print("Enter positive RAM capacity: ");
                    ramSize = input.nextInt();
                }

                input.nextLine();

                System.out.print("Storage Device Name: ");
                String storageName = input.nextLine();

                while (storageName.trim().equals("")) {
                    System.out.print("Enter a valid storage name: ");
                    storageName = input.nextLine();
                }

                System.out.print("Storage Capacity (GB): ");
                int storageSize = input.nextInt();

                while (storageSize <= 0) {
                    System.out.print("Enter positive storage capacity: ");
                    storageSize = input.nextInt();
                }

                CPU cpu = new CPU(cpuModel, cores, speed);
                RAM ram = new RAM(ramSize);
                Storage storage = new Storage(storageName, storageSize);

                computer = new Computer(name, cpu, ram, storage);

                System.out.println("Computer created successfully!");
                computer.displayPowerStatus();

                continue;
            }

            if (choice < 0 || choice > 13) {
                System.out.println("Invalid menu option.");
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
                    System.out.println("CPU registers reset successfully.");
                    break;

                case 8:
                    computer.getRAM().displayInfo();
                    break;

                case 9:
                    System.out.print("RAM to allocate (MB): ");
                    int allocate = input.nextInt();

                    if (computer.getRAM().allocateMemory(allocate)) {
                        System.out.println("RAM allocated successfully.");
                        computer.getRAM().displayInfo();
                    } else {
                        System.out.println("Invalid RAM allocation.");
                    }
                    break;

                case 10:
                    System.out.print("RAM to release (MB): ");
                    int release = input.nextInt();

                    if (computer.getRAM().releaseMemory(release)) {
                        System.out.println("RAM released successfully.");
                        computer.getRAM().displayInfo();
                    } else {
                        System.out.println("Invalid RAM release.");
                    }
                    break;

                case 11:
                    computer.getStorage().displaySpecs();
                    break;

                case 12:
                    System.out.print("Data to store (GB): ");
                    int store = input.nextInt();

                    if (computer.getStorage().storeData(store)) {
                        System.out.println("Data stored successfully.");
                        computer.getStorage().displaySpecs();
                    } else {
                        System.out.println("Invalid storage operation.");
                    }
                    break;

                case 13:
                    System.out.print("Data to remove (GB): ");
                    int remove = input.nextInt();

                    if (computer.getStorage().removeData(remove)) {
                        System.out.println("Data removed successfully.");
                        computer.getStorage().displaySpecs();
                    } else {
                        System.out.println("Invalid removal operation.");
                    }
                    break;
            }
        }

        input.close();
    }
}