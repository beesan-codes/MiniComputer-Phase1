package minicomputer;

public abstract class Storage {

    private String deviceName;
    private int totalCapacity;
    private int usedCapacity;

    public Storage(String deviceName, int totalCapacity) {

        if (deviceName == null || deviceName.equals("")) {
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
            numberOfInstructions > usedCapacity) {
            return false;
        }

        usedCapacity -= numberOfInstructions;
        return true;
    }

    public abstract boolean read(int numberOfInstructions);

    public abstract boolean write(Program program);

    public void displaySpecs() {
        System.out.println("Storage Device: " + deviceName);
        System.out.println("Total Capacity: " + totalCapacity + " Instructions");
        System.out.println("Used Capacity: " + usedCapacity + " Instructions");
        System.out.println("Available Capacity: " + getAvailableCapacity() + " Instructions");
    }
}