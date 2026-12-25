package minicomputer;

public class CPU {

    private String model;
    private int numberOfCores;
    private double clockSpeed;
    private int accumulator;
    private int programCounter;

    public CPU(String model, int numberOfCores, double clockSpeed) {

        if (model == null || model.trim().isEmpty()) {
            System.out.println("Invalid CPU model. Using Default CPU.");
            this.model = "Default CPU";
        } else {
            this.model = model;
        }

        if (numberOfCores <= 0) {
            System.out.println("Invalid number of cores. Using 1 core.");
            this.numberOfCores = 1;
        } else {
            this.numberOfCores = numberOfCores;
        }

        if (clockSpeed <= 0) {
            System.out.println("Invalid clock speed. Using 1.0 GHz.");
            this.clockSpeed = 1.0;
        } else {
            this.clockSpeed = clockSpeed;
        }

        this.accumulator = 0;
        this.programCounter = 0;
    }

    public String getModel() {
        return model;
    }

    public int getNumberOfCores() {
        return numberOfCores;
    }

    public double getClockSpeed() {
        return clockSpeed;
    }

    public int getAccumulator() {
        return accumulator;
    }

    public int getProgramCounter() {
        return programCounter;
    }

    public void resetRegisters() {
        accumulator = 0;
        programCounter = 0;
    }

    // Execute program using Fetch, Decode and Execute
    public void executeProgram(RAM ram) throws ComputerException {

        if (ram == null) {
            throw new ComputerException("RAM cannot be null");
        }

        boolean halted = false;

        while (!halted) {

            // 1. FETCH
            Instruction instruction
                    = ram.fetchInstruction(programCounter);

            // Move to the next instruction
            programCounter++;

            // 2. DECODE
            if (instruction == null || instruction.getOpcode() == null) {
                throw new InvalidInstructionException("Invalid instruction");
            }

            String opcode = instruction.getOpcode()
                    .trim().toUpperCase();

            int operand = instruction.getOperand();

            // 3. EXECUTE
            switch (opcode) {

                case "LOAD":
                    accumulator = operand;
                    break;

                case "ADD":
                    accumulator += operand;
                    break;

                case "SUB":
                    accumulator -= operand;
                    break;

                case "DIV":

                    if (operand == 0) {
                        throw new ComputerException(
                                "Cannot divide by zero"
                        );
                    }

                    accumulator /= operand;
                    break;

                case "STORE":
                    ram.writeData(operand, accumulator);
                    break;
                case "PRINT":
                    System.out.println(
                            "Accumulator = " + accumulator
                    );
                    break;

                case "HALT":
                    halted = true;
                    System.out.println("Program execution finished.");
                    break;

                default:
                    throw new InvalidInstructionException(
                            "Unknown instruction: " + opcode
                    );
            }
        }
    }

    public void displaySpecs() {
        System.out.println("CPU Model: " + model);
        System.out.println("Number of Cores: " + numberOfCores);
        System.out.println("Clock Speed: " + clockSpeed + " GHz");
        System.out.println("Accumulator: " + accumulator);
        System.out.println("Program Counter: " + programCounter);
    }
}
