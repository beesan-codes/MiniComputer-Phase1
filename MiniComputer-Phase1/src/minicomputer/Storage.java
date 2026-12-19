package minicomputer;

import java.util.ArrayList;

public abstract class Storage {

    private String deviceName;
    private int totalCapacity;
    private int usedCapacity;

    private int programSpace;
    private ArrayList<Program> storedPrograms = new ArrayList<>();

    public Storage(String deviceName, int totalCapacity) {

        if (deviceName == null || deviceName.isEmpty()) {
            System.out.println("Invalid storage name. Using Default Storage.");
            this.deviceName = "Default Storage";
        } else {
            this.deviceName = deviceName;
        }

        if (totalCapacity <= 0) {
            System.out.println("Invalid storage capacity. Using 1 instruction.");
            this.totalCapacity = 1;
        } else {
            this.totalCapacity = totalCapacity;
        }

        this.usedCapacity = 0;
        this.programSpace = 0;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public int getTotalCapacity() {
        return totalCapacity;
    }

    public int getUsedCapacity() {
        return usedCapacity;
    }

    public int getAvailableCapacity() {
        return totalCapacity - usedCapacity;
    }

    public boolean storeData(int numberOfInstructions) {

        if (numberOfInstructions <= 0 ||
                numberOfInstructions > getAvailableCapacity()) {
            return false;
        }

        usedCapacity += numberOfInstructions;
        return true;
    }

    public boolean removeData(int numberOfInstructions) {

        if (numberOfInstructions <= 0 ||
                numberOfInstructions > usedCapacity - programSpace) {
            return false;
        }

        usedCapacity -= numberOfInstructions;
        return true;
    }

    public boolean saveProgram(Program program) {

        if (program == null || program.getSize() == 0) {
            return false;
        }

        String name = program.getName();

        if (name == null) {
            return storeData(program.getSize());
        }

        if (name.isEmpty()) {
            return false;
        }

        for (Program p : storedPrograms) {
            if (name.equalsIgnoreCase(p.getName())) {
                return false;
            }
        }

        int size = program.getSize();

        if (!storeData(size)) {
            return false;
        }

        storedPrograms.add(program);
        programSpace += size;

        return true;
    }

    public Program readProgram(String name) {

        if (name == null || name.isEmpty()) {
            return null;
        }

        for (Program p : storedPrograms) {

            if (name.equalsIgnoreCase(p.getName())) {

                if (read(p.getSize())) {
                    return p;
                }

                return null;
            }
        }

        return null;
    }

    public boolean removeProgram(String name) {

        if (name == null || name.isEmpty()) {
            return false;
        }

        for (int i = 0; i < storedPrograms.size(); i++) {

            Program p = storedPrograms.get(i);

            if (name.equalsIgnoreCase(p.getName())) {

                int size = p.getSize();

                storedPrograms.remove(i);
                programSpace -= size;
                usedCapacity -= size;

                return true;
            }
        }

        return false;
    }

    public abstract boolean read(int numberOfInstructions);

    public abstract boolean write(Program program);

    public void displaySpecs() {

        System.out.println("Storage Device: " + deviceName);
        System.out.println("Total Capacity: " + totalCapacity + " Instructions");
        System.out.println("Used Capacity: " + usedCapacity + " Instructions");
        System.out.println("Available Capacity: "
                + getAvailableCapacity() + " Instructions");
    }
}