package minicomputer;

public class Storage {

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
            System.out.println("Invalid storage capacity. Using 1 GB.");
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

    public boolean storeData(int amount) {

        if (amount <= 0 || amount > getAvailableCapacity()) {
            return false;
        }

        usedCapacity += amount;
        return true;
    }

    public boolean removeData(int amount) {

        if (amount <= 0 || amount > usedCapacity) {
            return false;
        }

        usedCapacity -= amount;
        return true;
    }

    public void displaySpecs() {
        System.out.println("Storage Device: " + deviceName);
        System.out.println("Total Capacity: " + totalCapacity + " GB");
        System.out.println("Used Capacity: " + usedCapacity + " GB");
        System.out.println("Available Capacity: " + getAvailableCapacity() + " GB");
    }
}