import java.util.Scanner;
import java.util.Stack;

public class BrowserHistorySimulation {

    static Stack<String> backStack = new Stack<>();
    static Stack<String> forwardStack = new Stack<>();
    static String currentPage = "Home";

    // Visit a new page
    public static void visit(String url) {
        backStack.push(currentPage);
        currentPage = url;
        forwardStack.clear();
        System.out.println("Visited: " + currentPage);
    }

    // Go back
    public static void back() {
        if (!backStack.isEmpty()) {
            forwardStack.push(currentPage);
            currentPage = backStack.pop();
            System.out.println("Back to: " + currentPage);
        } else {
            System.out.println("No pages in back history.");
        }
    }

    // Go forward
    public static void forward() {
        if (!forwardStack.isEmpty()) {
            backStack.push(currentPage);
            currentPage = forwardStack.pop();
            System.out.println("Forward to: " + currentPage);
        } else {
            System.out.println("No pages in forward history.");
        }
    }

    // Display current page
    public static void current() {
        System.out.println("Current Page: " + currentPage);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        String url;

        do {
            System.out.println("\n===== Browser History Simulation =====");
            System.out.println("1. Visit New Page");
            System.out.println("2. Back");
            System.out.println("3. Forward");
            System.out.println("4. Current Page");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter URL: ");
                    url = sc.nextLine();
                    visit(url);
                    break;

                case 2:
                    back();
                    break;

                case 3:
                    forward();
                    break;

                case 4:
                    current();
                    break;

                case 5:
                    System.out.println("Exiting Browser Simulation...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}