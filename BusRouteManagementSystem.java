
import java.util.LinkedList;
import java.util.Scanner;

public class BusRouteManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        LinkedList<String> stops = new LinkedList<>();

        int choice;

        do {
            System.out.println("\n===== BUS ROUTE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Stop at Beginning");
            System.out.println("2. Add Stop at End");
            System.out.println("3. Add Stop at Position");
            System.out.println("4. Remove Stop by Name");
            System.out.println("5. Remove Stop by Position");
            System.out.println("6. Search Stop");
            System.out.println("7. Display Route");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter stop name: ");
                    String first = sc.nextLine();

                    stops.addFirst(first);

                    System.out.println("Stop added at beginning.");
                    break;

                case 2:
                    System.out.print("Enter stop name: ");
                    String last = sc.nextLine();

                    stops.addLast(last);

                    System.out.println("Stop added at end.");
                    break;

                case 3:
                    System.out.print("Enter stop name: ");
                    String stop = sc.nextLine();

                    System.out.print("Enter position: ");
                    int pos = sc.nextInt();

                    if (pos >= 1 && pos <= stops.size() + 1) {
                        stops.add(pos - 1, stop);
                        System.out.println("Stop added successfully.");
                    } else {
                        System.out.println("Invalid position.");
                    }
                    break;

                case 4:
                    System.out.print("Enter stop name to remove: ");
                    String name = sc.nextLine();

                    if (stops.remove(name)) {
                        System.out.println("Stop removed successfully.");
                    } else {
                        System.out.println("Bus stop not found.");
                    }
                    break;

                case 5:
                    System.out.print("Enter position to remove: ");
                    int removePos = sc.nextInt();

                    if (removePos >= 1 && removePos <= stops.size()) {
                        String removed = stops.remove(removePos - 1);
                        System.out.println("Removed stop: " + removed);
                    } else {
                        System.out.println("Invalid position.");
                    }
                    break;

                case 6:
                    System.out.print("Enter stop name to search: ");
                    String search = sc.nextLine();

                    int index = stops.indexOf(search);

                    if (index != -1) {
                        System.out.println("Stop found at position: " + (index + 1));
                    } else {
                        System.out.println("Bus stop not found.");
                    }
                    break;

                case 7:
                    System.out.println("Bus Route: " + stops);
                    break;

                case 0:
                    System.out.println("Exiting Bus Route Management System.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 0);

        sc.close();
    }
}
