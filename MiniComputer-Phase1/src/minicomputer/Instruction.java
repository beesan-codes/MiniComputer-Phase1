package minicomputer;

public class Instruction {

    private String opcode;
    private int operand;

    public Instruction(String opcode, int operand) {
        this.opcode = opcode;
        this.operand = operand;
    }

    public Instruction(String opcode) {
        this.opcode = opcode;
        this.operand = 0;
    }

    public String getOpcode() {
        return opcode;
    }

    public int getOperand() {
        return operand;
    }
}