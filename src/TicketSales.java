import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class TicketSales {
    public static void main(String[] args) {
        Scanner insert =new Scanner(System.in);
        // Define the file name

        System.out.print("Enter filename: ");
        String filename = insert.nextLine();

        try {
            File inputFile = new File(filename);
            Scanner scanner = new Scanner(inputFile);

            int totalTicketsSold = 0;
            double totalSalesAmount = 0.0;

            // Loop through the file while there is data to read
            while (scanner.hasNext()) {
                double price = scanner.nextDouble();
                int count = scanner.nextInt();

                // Add to totals
                totalTicketsSold += count;
                totalSalesAmount += (price * count);
            }


            System.out.println("Total number of tickets sold: " + totalTicketsSold);
            System.out.printf("Total sale amount: %.2f%n", totalSalesAmount);

        } catch (FileNotFoundException e) {
            System.out.println("Error: The file 'tickets.txt' was not found.");
            e.printStackTrace();
        }
    }
}