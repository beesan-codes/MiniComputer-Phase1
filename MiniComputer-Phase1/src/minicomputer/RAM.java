package minicomputer;

import java.util.ArrayList;
import java.util.HashMap;

public class RAM {

    private int totalCapacity;
    private int usedMemory;

    private ArrayList<Instruction> loadedInstructions = new ArrayList<>();
    private int loadedProgramSize = 0;

    private HashMap<Integer, Integer> dataMemory = new HashMap<>();

    public RAM(int totalCapacity) {

        if (totalCapacity <= 0) {
            System.out.println("Invalid RAM capacity. Using 1 instruction.");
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

    // Allocate RAM space
    public boolean allocateMemory(int amount) {

        if (amount <= 0 || amount > getAvailableMemory()) {
            return false;
        }

        usedMemory += amount;
        return true;
    }

    // Release RAM space
    public boolean releaseMemory(int amount) {

        if (loadedProgramSize > 0 ||
                amount <= 0 || amount > usedMemory) {
            return false;
        }

        usedMemory -= amount;
        return true;
    }

    // Load program instructions into RAM
    public void loadProgram(Program program)
            throws InsufficientMemoryException {

        if (program == null || program.getSize() == 0) {
            throw new IllegalArgumentException("Invalid program");
        }

        if (loadedProgramSize != 0) {
            throw new IllegalStateException("A program is already loaded");
        }

        int size = program.getRequiredMemory();

        if (size < program.getSize()) {
            throw new IllegalArgumentException("Invalid program memory");
        }

        if (!allocateMemory(size)) {
            throw new InsufficientMemoryException("Not enough RAM");
        }

        loadedInstructions = program.getInstructions();
        loadedProgramSize = size;
    }

    // Fetch instruction using Program Counter
    public Instruction fetchInstruction(int pc)
            throws InvalidMemoryAddressException {

        if (pc < 0 || pc >= loadedInstructions.size()) {
            throw new InvalidMemoryAddressException("Invalid PC");
        }

        return loadedInstructions.get(pc);
    }

    // Write data to RAM
    public void writeData(int address, int value)
            throws InvalidMemoryAddressException,
                   InsufficientMemoryException {

        if (address < 0 || address >= 1024) {
            throw new InvalidMemoryAddressException("Invalid RAM address");
        }

        if (loadedProgramSize == 0) {
            throw new IllegalStateException("No program loaded");
        }

        if (!dataMemory.containsKey(address)) {

            if (!allocateMemory(1)) {
                throw new InsufficientMemoryException("Not enough RAM for data");
            }
        }

        dataMemory.put(address, value);
    }

    // Read data from RAM
    public int readData(int address)
            throws InvalidMemoryAddressException {

        if (address < 0 || address >= 1024) {
            throw new InvalidMemoryAddressException("Invalid RAM address");
        }

        if (dataMemory.containsKey(address)) {
            return dataMemory.get(address);
        }

        return 0;
    }

    // Remove loaded program and release its memory
    public void unloadProgram() {

        int releasedMemory = loadedProgramSize + dataMemory.size();

        usedMemory -= releasedMemory;

        loadedInstructions.clear();
        dataMemory.clear();

        loadedProgramSize = 0;
    }

    public void displayInfo() {

        System.out.println("Total RAM: " + totalCapacity + " units");
        System.out.println("Used RAM: " + usedMemory + " units");
        System.out.println("Available RAM: "
                + getAvailableMemory() + " units");
    }
}