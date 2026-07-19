# Video Rental Inventory System

This project implements the video rental inventory system described in the screenshot problem statement.

## Problem Statement

 We have a simple video rental store system with these requirements:

1. Build a `Video` class with member variables:
   - `videoName` (String)
   - `checkout` (boolean)
   - `rating` (int)

2. Add member functions to `Video`:
   - `String getName()`
   - `void doCheckout()`
   - `void doReturn()`
   - `void receiveRating(int rating)`
   - `int getRating()`
   - `boolean getCheckout()`

3. Build a `VideoStore` class with member variables:
   - `Video[] store`

4. Add member functions to `VideoStore`:
   - `void addVideo(String name)`
   - `void doCheckout(String name)`
   - `void doReturn(String name)`
   - `void receiveRating(String name, int rating)`
   - `void listInventory()`

5. Build a `VideoLauncher` class containing the `main` method to test the program.

6. Display a menu with options and allow the user to choose operations repeatedly until exit.

## Design and Implementation

The solution uses three classes to follow object-oriented design.

### 1. `Video.java`

This class represents a single video item.

- Constructor stores the video name and initializes the video as not checked out with zero rating.
- `doCheckout()` sets `checkout` to `true`.
- `doReturn()` sets `checkout` to `false`.
- `receiveRating(int rating)` stores a valid rating from 1 to 5.
- `getName()`, `getRating()`, and `getCheckout()` return stored values.

### 2. `VideoStore.java`

This class manages an array of `Video` objects.

- `addVideo(String name)` inserts a new `Video` into the store.
- `findVideo(String name)` is a helper that searches by name ignoring case.
- `doCheckout(String name)` checks out a video if it exists and is not already checked out.
- `doReturn(String name)` returns a video if it exists and is currently checked out.
- `receiveRating(String name, int rating)` updates the rating of a matching video.
- `listInventory()` prints the current inventory with video name, checkout status, and rating.

The array grows automatically if more than 10 videos are added.

### 3. `VideoLauncher.java`

This class contains the menu-driven application.

- It shows the menu exactly as in the screenshot:
  - `MAIN MENU`
  - `========`
  - `1.Add Videos:`
  - `2.Check Out Video :`
  - `3.Return Video :`
  - `4.Receive Rating :`
  - `5.List Inventory :`
  - `6.Exit :`
- It reads the user choice and performs the corresponding operation.
- It repeats the menu until the user chooses `6`.
- For video operations, it asks for the video name and, when rating, also asks for an integer rating.

## How to Compile

Run this command from the project folder:

```powershell
javac Video.java VideoStore.java VideoLauncher.java
```

## How to Run

Run the launcher:

```powershell
java VideoLauncher
```

## Step-by-step Operation

1. Start the program.
2. The menu appears.
3. Enter `1` to add a video.
4. Type the video title and press Enter.
5. Enter `2` to check out a video by name.
6. Enter `3` to return a video by name.
7. Enter `4` to rate a video; then type the rating number.
8. Enter `5` to see the current inventory.
9. Enter `6` to exit.

## Example Session

```text
java VideoLauncher
MAIN MENU
========
1.Add Videos:
2.Check Out Video :
3.Return Video :
4.Receive Rating :
5.List Inventory :
6.Exit :
Enter your choice (1..6): 1
Enter the name of the video you want to add: Matrix
Video "Matrix" added successfully.

MAIN MENU
========
1.Add Videos:
2.Check Out Video :
3.Return Video :
4.Receive Rating :
5.List Inventory :
6.Exit :
Enter your choice (1..6): 5
------------------------------------------------
Video Name           Checkout        Rating
------------------------------------------------
Matrix               No              0     
------------------------------------------------

MAIN MENU
========
1.Add Videos:
2.Check Out Video :
3.Return Video :
4.Receive Rating :
5.List Inventory :
6.Exit :
Enter your choice (1..6): 6
```

## Notes

- The program follows the screenshot menu formatting and behavior.
- The code is easy to extend with more fields or a larger video store.
- The `Video` and `VideoStore` classes isolate logic from the user interface.

## Detailed Code Walkthrough

### `Video.java`

```java
public class Video {
    private String videoName;
    private boolean checkout;
    private int rating;

    public Video(String videoName) {
        this.videoName = videoName;
        this.checkout = false;
        this.rating = 0;
    }

    public String getName() {
        return videoName;
    }

    public void doCheckout() {
        checkout = true;
    }

    public void doReturn() {
        checkout = false;
    }

    public void receiveRating(int rating) {
        if (rating >= 1 && rating <= 5) {
            this.rating = rating;
        }
    }

    public int getRating() {
        return rating;
    }

    public boolean getCheckout() {
        return checkout;
    }
}
```

- `private String videoName;` stores the video title.
- `private boolean checkout;` indicates if the video is checked out.
- `private int rating;` stores the latest rating.
- The constructor sets the name and initializes `checkout` to `false` and `rating` to `0`.
- `doCheckout()` marks the video as rented out.
- `doReturn()` marks the video as returned.
- `receiveRating(int rating)` accepts a rating only if it is between 1 and 5.
- `getName()`, `getRating()`, and `getCheckout()` return the stored fields.

### `VideoStore.java`

```java
public class VideoStore {
    private Video[] store;
    private int count;

    public VideoStore() {
        store = new Video[10];
        count = 0;
    }

    public void addVideo(String name) {
        if (count < store.length) {
            store[count++] = new Video(name);
        } else {
            Video[] larger = new Video[store.length + 10];
            System.arraycopy(store, 0, larger, 0, store.length);
            store = larger;
            store[count++] = new Video(name);
        }
    }

    public void doCheckout(String name) {
        Video video = findVideo(name);
        if (video != null && !video.getCheckout()) {
            video.doCheckout();
            System.out.println(name + " checked out successfully.");
        } else if (video == null) {
            System.out.println(name + " is not in the inventory.");
        } else {
            System.out.println(name + " is already checked out.");
        }
    }

    public void doReturn(String name) {
        Video video = findVideo(name);
        if (video != null && video.getCheckout()) {
            video.doReturn();
            System.out.println(name + " returned successfully.");
        } else if (video == null) {
            System.out.println(name + " is not in the inventory.");
        } else {
            System.out.println(name + " was not checked out.");
        }
    }

    public void receiveRating(String name, int rating) {
        Video video = findVideo(name);
        if (video != null) {
            video.receiveRating(rating);
            System.out.println(name + " rating has been updated to " + rating + ".");
        } else {
            System.out.println(name + " is not in the inventory.");
        }
    }

    public void listInventory() {
        System.out.println("------------------------------------------------");
        System.out.printf("%-20s %-15s %-6s\n", "Video Name", "Checkout", "Rating");
        System.out.println("------------------------------------------------");
        for (int i = 0; i < count; i++) {
            Video video = store[i];
            System.out.printf("%-20s %-15s %-6d\n",
                    video.getName(), video.getCheckout() ? "Yes" : "No", video.getRating());
        }
        System.out.println("------------------------------------------------");
    }

    private Video findVideo(String name) {
        for (int i = 0; i < count; i++) {
            if (store[i].getName().equalsIgnoreCase(name)) {
                return store[i];
            }
        }
        return null;
    }
}
```

- `private Video[] store;` holds the video objects.
- `private int count;` keeps track of the number of videos stored.
- The constructor creates an array for 10 videos.
- `addVideo(String name)` creates and stores a new `Video`
  - If the array is full, it creates a larger array and copies the videos.
- `findVideo(String name)` searches the inventory using case-insensitive comparison.
- `doCheckout(String name)` checks out a video only if it exists and is not already checked out.
- `doReturn(String name)` returns a video only if it exists and is currently checked out.
- `receiveRating(String name, int rating)` updates the rating of the video.
- `listInventory()` prints the current inventory in table form.

### `VideoLauncher.java`

```java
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
```

- `Scanner scanner` reads user input from the keyboard.
- `VideoStore store` holds the program inventory.
- The `while (!exit)` loop keeps the program running until the user chooses `6`.
- `printMenu()` shows the screenshot-style menu.
- `readInt(String prompt)` safely reads an integer from the user.
- The helper methods `addVideo()`, `checkoutVideo()`, `returnVideo()`, `receiveRating()`, and `listInventory()` connect the menu options to `VideoStore` methods.

If you want, I can also turn this explanation into a separate `CODE_EXPLANATION.md` file instead of keeping it in the README.
