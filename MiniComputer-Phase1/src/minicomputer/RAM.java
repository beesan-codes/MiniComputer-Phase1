package minicomputer;

public class RAM {

    private int totalCapacity;
    private int usedMemory;

    public RAM(int totalCapacity) {

        if (totalCapacity <= 0) {
            System.out.println("Invalid RAM capacity. Using 1 MB.");
            this.totalCapacity = 1;
        } else {
            this.totalCapacity = totalCapacity;
        }

        this.usedMemory = 0;
    }

    public int getTotalCapacity() {
        return totalCapacity;
    }

    public int getUsedMemory() {
        return usedMemory;
    }

    public int getAvailableMemory() {
        return totalCapacity - usedMemory;
    }

    public boolean allocateMemory(int amount) {

        if (amount <= 0 || amount > getAvailableMemory()) {
            return false;
        }

        usedMemory += amount;
        return true;
    }

    public boolean releaseMemory(int amount) {

        if (amount <= 0 || amount > usedMemory) {
            return false;
        }

        usedMemory -= amount;
        return true;
    }

    public void displayInfo() {
        System.out.println("Total RAM: " + totalCapacity + " MB");
        System.out.println("Used RAM: " + usedMemory + " MB");
        System.out.println("Available RAM: " + getAvailableMemory() + " MB");
    }
}