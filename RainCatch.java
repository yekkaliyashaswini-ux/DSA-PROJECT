import java.util.HashSet;
import java.util.Scanner;

public class RainCatch {

    public static double calculateWater(double rainfall, double roofArea,
                                        double runoffCoefficient) {
        return rainfall * roofArea * runoffCoefficient;
    }

    
    public static double recursiveTotal(double[] water, int index) {
        if (index == water.length) {
            return 0;
        }

        return water[index] + recursiveTotal(water, index + 1);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("==================================");
        System.out.println("       RAIN CATCH SYSTEM           ");
        System.out.println("  Rooftop Water Harvesting");
        System.out.println("==================================");

        System.out.print("Enter rooftop area in square metres: ");
        double roofArea = input.nextDouble();

        if (roofArea <= 0) {
            System.out.println("Roof area must be greater than zero.");
            input.close();
            return;
        }

        System.out.print("Enter runoff coefficient (0 to 1): ");
        double runoffCoefficient = input.nextDouble();

        if (runoffCoefficient < 0 || runoffCoefficient > 1) {
            System.out.println("Runoff coefficient must be between 0 and 1.");
            input.close();
            return;
        }

        System.out.print("Enter number of months to record: ");
        int numberOfMonths = input.nextInt();
        input.nextLine(); 
        if (numberOfMonths <= 0) {
            System.out.println("Enter at least one month.");
            input.close();
            return;
        }

        String[] months = new String[numberOfMonths];
        double[] waterCollected = new double[numberOfMonths];


        HashSet<String> recordedMonths = new HashSet<>();

        for (int i = 0; i < numberOfMonths; i++) {
            System.out.println("\nRecord " + (i + 1));

            System.out.print("Enter month name: ");
            String month = input.nextLine().trim();

            if (month.isEmpty()) {
                System.out.println("Month name cannot be empty. Try again.");
                i--;
                continue;
            }


            String monthKey = month.toLowerCase();

            if (recordedMonths.contains(monthKey)) {

                System.out.println("This month has already been recorded. Try another month.");
                i--;
                continue;
            }

            recordedMonths.add(monthKey);
            months[i] = month;

            System.out.print("Enter rainfall in mm: ");
            double rainfall = input.nextDouble();
            input.nextLine();

            if (rainfall < 0) {
                System.out.println("Rainfall cannot be negative. Enter this record again.");
                recordedMonths.remove(monthKey);
                i--;
                continue;
            }

            waterCollected[i] =
                    calculateWater(rainfall, roofArea, runoffCoefficient);

            System.out.printf("Estimated water collected in %s: %.2f litres%n",
                    month, waterCollected[i]);
        }

        System.out.println("\n========== RAINCATCH REPORT ==========");
        for (int i = 0; i < numberOfMonths; i++) {
            System.out.printf("%-12s : %.2f litres%n",
                    months[i], waterCollected[i]);
        }

        // Uses the recursive method from Module 2.
        double total = recursiveTotal(waterCollected, 0);

        System.out.printf("--------------------------------------%n");
        System.out.printf("Total estimated water: %.2f litres%n", total);
        System.out.println("======================================");

        input.close();
    }
}
