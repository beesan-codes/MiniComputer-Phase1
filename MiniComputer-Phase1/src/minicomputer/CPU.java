package minicomputer;

public class CPU {

    private String model;
    private int numberOfCores;
    private double clockSpeed;
    private int accumulator;
    private int programCounter;

    public CPU(String model, int numberOfCores, double clockSpeed) {

        if (model == null || model.equals("")) {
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

    public void displaySpecs() {
        System.out.println("CPU Model: " + model);
        System.out.println("Number of Cores: " + numberOfCores);
        System.out.println("Clock Speed: " + clockSpeed + " GHz");
        System.out.println("Accumulator: " + accumulator);
        System.out.println("Program Counter: " + programCounter);
    }
}