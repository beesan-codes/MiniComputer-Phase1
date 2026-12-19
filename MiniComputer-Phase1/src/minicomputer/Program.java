package minicomputer;

import java.util.ArrayList;

public class Program {

    private String name;
    private int requiredMemory;
    private ArrayList<Instruction> instructions = new ArrayList<>();

    public Program() {
    }

    public Program(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid program name");
        }
        this.name = name;
    }

    public void addInstruction(Instruction instruction) {
        if (instruction == null) {
            throw new IllegalArgumentException("Instruction cannot be null");
        }

        instructions.add(instruction);
        requiredMemory = instructions.size();
    }

    public String getName() {
        return name;
    }

    public int getRequiredMemory() {
        return requiredMemory;
    }

    public int getSize() {
        return instructions.size();
    }

    public ArrayList<Instruction> getInstructions() {
        return new ArrayList<>(instructions);
    }
}