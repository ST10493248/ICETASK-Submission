import java.util.Scanner;

public class SeriesApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Series seriesManager = new Series();
        int choice;

        do {
            System.out.println("\n==== TV SERIES MANAGEMENT ====");
            System.out.println("(1) Capture New Series");
            System.out.println("(2) Search Series");
            System.out.println("(3) Update Series");
            System.out.println("(4) Delete Series");
            System.out.println("(5) View Series Report");
            System.out.println("(6) Exit");
            System.out.print("Enter your choice: ");

            while (!input.hasNextInt()) {
                System.out.print("Invalid input. Enter a number: ");
                input.next();
            }
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    seriesManager.CaptureSeries(input);
                    break;
                case 2:
                    seriesManager.SearchSeries(input);
                    break;
                case 3:
                    seriesManager.UpdateSeries(input);
                    break;
                case 4:
                    seriesManager.DeleteSeries(input);
                    break;
                case 5:
                    seriesManager.SeriesReport();
                    break;
                case 6:
                    seriesManager.ExitSeriesApplication();
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 6);

        input.close();
    }
}
