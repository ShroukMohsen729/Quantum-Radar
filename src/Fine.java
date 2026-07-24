import java.util.List;

public class Fine {

    private String plateNumber;
    private List<Violation> violations;


    public Fine(String plateNumber, List<Violation> violations) {
        this.plateNumber = plateNumber;
        this.violations = violations;
    }


    public double getTotalAmount() {

        double total = 0;

        for (Violation violation : violations) {
            total += violation.getFee();
        }

        return total;
    }


    public String getPlateNumber() {
        return plateNumber;
    }


    public List<Violation> getViolations() {
        return violations;
    }


    public void printFine() {

        System.out.println("Traffic fine for car " + plateNumber);

        System.out.println("Total amount: " 
                + getTotalAmount() + " EGP");

        System.out.println("Violations:");

        for (Violation violation : violations) {

            System.out.println("- "
                    + violation.getDescription()
                    + ": "
                    + violation.getFee()
                    + " EGP");
        }
    }
}