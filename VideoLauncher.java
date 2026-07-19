import java.util.Scanner;

public class VideoLauncher {
    private static final Scanner scanner = new Scanner(System.in);
    private static final VideoStore store = new VideoStore();

    public static void main(String[] args) {
        boolean exit = false;
        while (!exit) {
            printMenu();
            int choice = readInt("Enter your choice (1..6): ");
            switch (choice) {
                case 1:
                    addVideo();
                    break;
                case 2:
                    checkoutVideo();
                    break;
                case 3:
                    returnVideo();
                    break;
                case 4:
                    receiveRating();
                    break;
                case 5:
                    listInventory();
                    break;
                case 6:
                    exit = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1 through 6.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("MAIN MENU");
        System.out.println("========");
        System.out.println("1.Add Videos:");
        System.out.println("2.Check Out Video :");
        System.out.println("3.Return Video :");
        System.out.println("4.Receive Rating :");
        System.out.println("5.List Inventory :");
        System.out.println("6.Exit :");
    }

    private static void addVideo() {
        System.out.print("Enter the name of the video you want to add: ");
        String name = scanner.nextLine().trim();
        if (!name.isEmpty()) {
            store.addVideo(name);
            System.out.println("Video \"" + name + "\" added successfully.");
        } else {
            System.out.println("Video name cannot be empty.");
        }
    }

    private static void checkoutVideo() {
        System.out.print("Enter the name of the video you want to check out: ");
        String name = scanner.nextLine().trim();
        store.doCheckout(name);
    }

    private static void returnVideo() {
        System.out.print("Enter the name of the video you want to return: ");
        String name = scanner.nextLine().trim();
        store.doReturn(name);
    }

    private static void receiveRating() {
        System.out.print("Enter the name of the video you want to rate: ");
        String name = scanner.nextLine().trim();
        int rating = readInt("Enter the rating (1..5): ");
        if (rating >= 1 && rating <= 5) {
            store.receiveRating(name, rating);
        } else {
            System.out.println("Rating must be between 1 and 5.");
        }
    }

    private static void listInventory() {
        store.listInventory();
    }

    private static int readInt(String prompt) {
        System.out.print(prompt);
        while (true) {
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }
}
