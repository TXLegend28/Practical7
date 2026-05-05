import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class EmployeePayRaise {
    public static void main(String[] args) {
        try {

            Scanner scanner = new Scanner(new File("Employees.txt"));

            PrintWriter writer = new PrintWriter("EmployeesOutput.txt");


            while (scanner.hasNext()) {

                String lastName = scanner.next();
                String firstName = scanner.next();
                double currentSalary = scanner.nextDouble();
                double percentIncrease = scanner.nextDouble();

                // Calculate the new salary
                // Formula: Current + (Current * (Percent / 100))
                double updatedSalary = currentSalary + (currentSalary * (percentIncrease / 100.0));

                // Write to output file
                // Format: firstName lastName updatedSalary (formatted to 2 decimal places)
                writer.printf("%s %s %.2f%n", firstName, lastName, updatedSalary);
            }

            // Close resources to ensure data is saved
            scanner.close();
            writer.close();

            System.out.println("Processing complete. Output saved to EmployeesOutput.txt");

        } catch (FileNotFoundException e) {
            System.out.println("Error: Input file not found.");
            e.printStackTrace();
        }
    }
}