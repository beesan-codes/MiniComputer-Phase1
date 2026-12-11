package minicomputer;

public class SSD extends Storage {

    private double accessSpeed = 200.0;

    public SSD(String deviceName, int totalCapacity) {
        super(deviceName, totalCapacity);
    }

    @Override
    public boolean read(int numberOfInstructions) {

        if (numberOfInstructions > 0 &&
            numberOfInstructions <= getUsedCapacity()) {

            double simulatedTime =
                    numberOfInstructions / accessSpeed;

            System.out.println("SSD: Reading "
                    + numberOfInstructions + " instructions");

            System.out.println("Simulated time: "
                    + simulatedTime + " seconds");

            return true;
        }

        return false;
    }

    @Override
    public boolean write(Program program) {

        if (program == null) {
            return false;
        }

        if (storeData(program.getSize())) {

            double simulatedTime =
                    program.getSize() / accessSpeed;

            System.out.println("SSD: Writing "
                    + program.getSize() + " instructions");

            System.out.println("Simulated time: "
                    + simulatedTime + " seconds");

            return true;
        }

        return false;
    }
}