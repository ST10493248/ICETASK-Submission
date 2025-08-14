import java.util.ArrayList;
import java.util.Scanner;

public class Series {
    private ArrayList<SeriesModel> seriesList = new ArrayList<>();
    private SeriesModel s;

    // Capture Series
    public void CaptureSeries(Scanner scanner) {
        SeriesModel Sm = new SeriesModel();

        System.out.print("Enter Series ID: ");
        Sm.SeriesId = scanner.nextLine();

        System.out.print("Enter Series Name: ");
        Sm.SeriesName = scanner.nextLine();

        Sm.SeriesAge = getValidAge(scanner);

        System.out.print("Enter Number of Episodes: ");
        Sm.SeriesNumberOfEpisodes = scanner.nextLine();

        seriesList.add(Sm);
        System.out.println("Series details successfully saved.");
    }

    private String getValidAge(Scanner scanner) {
        while (true) {
            System.out.print("Enter Age Restriction (2-18): ");
            String age = scanner.nextLine();
            if (age.matches("\\d+")) {
                int ageNum = Integer.parseInt(age);
                if (ageNum >= 2 && ageNum <= 18) {
                    return age;
                } else {
                    System.out.println("Invalid age. Must be between 2 and 18.");
                }
            } else {
                System.out.println("Invalid input. Only numbers allowed.");
            }
        }
    }

    // Search Series
    public void SearchSeries(Scanner scanner) {
        System.out.print("Enter Series ID to search: ");
        String id = scanner.nextLine();

        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equalsIgnoreCase(id)) {
                displaySeries(s);
                return;
            }
        }
        System.out.println("No series found with ID: " + id);
    }

    // Updates the Series
    public void UpdateSeries(Scanner scanner) {
        System.out.print("Enter Series ID to update: ");
        String id = scanner.nextLine();

        for (SeriesModel SM : seriesList) {
            if (SM.SeriesId.equalsIgnoreCase(id)) {
                System.out.print("Enter new Series Name (" + SM.SeriesName + "): ");
                String newName = scanner.nextLine();
                if (!newName.isEmpty()) SM.SeriesName = newName;

                SM.SeriesAge = getValidAge(scanner);

                System.out.print("Enter new Number of Episodes (" + SM.SeriesNumberOfEpisodes + "): ");
                String newEpisodes = scanner.nextLine();
                if (!newEpisodes.isEmpty()) SM.SeriesNumberOfEpisodes = newEpisodes;

                System.out.println("Series updated successfully.");
                return;
            }
        }
        System.out.println("No series found with ID: " + id);
    }

    // Delete Series
    public void DeleteSeries(Scanner scanner) {
        System.out.print("Enter Series ID to delete: ");
        String id = scanner.nextLine();

        for (SeriesModel S : seriesList) {
            if (S.SeriesId.equalsIgnoreCase(id)) {
                System.out.print("Are you sure you want to delete this series? (y/n): ");
                String confirm = scanner.nextLine();
                if (confirm.equalsIgnoreCase("y")) {
                    seriesList.remove(S);
                    System.out.println("Series deleted successfully.");
                } else {
                    System.out.println("Deletion cancelled.");
                }
                return;
            }
        }
        System.out.println("No series found with ID: " + id);
    }

    // Series Report
    public void SeriesReport() {
        if (seriesList.isEmpty()) {
            System.out.println("No series data available.");
            return;
        }

        System.out.println("==== SERIES REPORT ====");
        for (SeriesModel s : seriesList) {
            System.out.println("ID: " + s.SeriesId);
            System.out.println("Name: " + s.SeriesName);
            System.out.println("Age Restriction: " + s.SeriesAge);
            System.out.println("Episodes: " + s.SeriesNumberOfEpisodes);
            System.out.println("----------------------");
        }
    }

    private void displaySeries(SeriesModel s) {
        this.s = s;
        System.out.println("Series ID: " + s.SeriesId);
        System.out.println("Name: " + s.SeriesName);
        System.out.println("Age Restriction: " + s.SeriesAge);
        System.out.println("Episodes: " + s.SeriesNumberOfEpisodes);
    }

    // Exit
    public void ExitSeriesApplication() {
        System.out.println("Exiting application... Goodbye!");
    }

    }
