package minicomputer;

import java.util.ArrayList;

public class Program {

    private ArrayList<Instruction> instructions = new ArrayList<>();

    public void addInstruction(Instruction instruction) {
        instructions.add(instruction);
    }

    public int getSize() {
        return instructions.size();
    }
}