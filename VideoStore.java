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
