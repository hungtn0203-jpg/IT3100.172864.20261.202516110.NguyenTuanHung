package hust.soict.computerscience.aims;

import java.util.Scanner;

import hust.soict.computerscience.aims.cart.Cart;
import hust.soict.computerscience.aims.media.Book;
import hust.soict.computerscience.aims.media.CompactDisc;
import hust.soict.computerscience.aims.media.DigitalVideoDisc;
import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.media.Playable;
import hust.soict.computerscience.aims.media.Track;
import hust.soict.computerscience.aims.store.Store;

public class Aims {
    private static Store store = new Store();
    private static Cart cart = new Cart();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        initSampleStore();

        int choice = -1;
        while (choice != 0) {
            showMenu();
            choice = readInt();
            switch (choice) {
                case 1:
                    handleViewStore();
                    break;
                case 2:
                    handleUpdateStore();
                    break;
                case 3:
                    handleSeeCurrentCart();
                    break;
                case 0:
                    System.out.println("Exiting AIMS. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please choose a number: 0-1-2-3");
            }
        }
        scanner.close();
    }

    private static void initSampleStore() {
        DigitalVideoDisc dvd1 = new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f);
        DigitalVideoDisc dvd2 = new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 87, 24.95f);
        DigitalVideoDisc dvd3 = new DigitalVideoDisc("Aladdin", "Animation", "John Musker", 90, 18.99f);

        CompactDisc cd1 = new CompactDisc("Hybrid Theory", "Rock", "Linkin Park", "Don Gilmore", 15.50f);
        cd1.addTrack(new Track("Papercut", 3));
        cd1.addTrack(new Track("In the End", 4));
        cd1.addTrack(new Track("Crawling", 3));

        Book book1 = new Book("Clean Code", "Programming", 29.99f);
        book1.addAuthor("Robert C. Martin");
        book1.setContent("A handbook of agile software craftsmanship focusing on writing clean maintainable code");

        Book book2 = new Book("Design Patterns", "Computer Science", 35.00f);
        book2.addAuthor("Erich Gamma");
        book2.addAuthor("Richard Helm");
        book2.addAuthor("Ralph Johnson");
        book2.addAuthor("John Vlissides");
        book2.setContent("Elements of reusable object oriented software design patterns");

        store.addMedia(dvd1);
        store.addMedia(dvd2);
        store.addMedia(dvd3);
        store.addMedia(cd1);
        store.addMedia(book1);
        store.addMedia(book2);
    }

    public static void showMenu() {
        System.out.println("AIMS: ");
        System.out.println("--------------------------------");
        System.out.println("1. View store");
        System.out.println("2. Update store");
        System.out.println("3. See current cart");
        System.out.println("0. Exit");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2-3");
    }

    public static void storeMenu() {
        System.out.println("Options: ");
        System.out.println("--------------------------------");
        System.out.println("1. See a media's details");
        System.out.println("2. Add a media to cart");
        System.out.println("3. Play a media");
        System.out.println("4. See current cart");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2-3-4");
    }

    public static void mediaDetailsMenu() {
        System.out.println("Options: ");
        System.out.println("--------------------------------");
        System.out.println("1. Add to cart");
        System.out.println("2. Play");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2");
    }

    public static void mediaDetailsMenu(boolean isPlayable) {
        if (isPlayable) {
            mediaDetailsMenu();
        } else {
            System.out.println("Options: ");
            System.out.println("--------------------------------");
            System.out.println("1. Add to cart");
            System.out.println("0. Back");
            System.out.println("--------------------------------");
            System.out.println("Please choose a number: 0-1");
        }
    }

    public static void cartMenu() {
        System.out.println("Options: ");
        System.out.println("--------------------------------");
        System.out.println("1. Filter media in cart");
        System.out.println("2. Sort media in cart");
        System.out.println("3. Remove media from cart");
        System.out.println("4. Play a media");
        System.out.println("5. Place order");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2-3-4-5");
    }

    private static void handleViewStore() {
        int choice = -1;
        while (choice != 0) {
            store.print();
            storeMenu();
            choice = readInt();
            switch (choice) {
                case 1:
                    handleSeeMediaDetails();
                    break;
                case 2:
                    handleAddMediaToCart();
                    break;
                case 3:
                    handlePlayMediaInStore();
                    break;
                case 4:
                    handleSeeCurrentCart();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid choice. Please choose a number: 0-1-2-3-4");
            }
        }
    }

    private static void handleSeeMediaDetails() {
        System.out.print("Enter the title of the media: ");
        String title = scanner.nextLine().trim();
        Media media = store.findByTitle(title);
        if (media == null) {
            System.out.println("Media with title \"" + title + "\" was not found in the store.");
            return;
        }
        System.out.println("Media Details:");
        System.out.println(media.toString());

        boolean isPlayable = media instanceof Playable;
        int choice = -1;
        while (choice != 0) {
            mediaDetailsMenu(isPlayable);
            choice = readInt();
            if (choice == 1) {
                cart.addMedia(media);
                if (media instanceof DigitalVideoDisc) {
                    System.out.println("Current number of DVDs in cart: " + cart.getNumberOfDVDs());
                }
            } else if (choice == 2 && isPlayable) {
                ((Playable) media).play();
            } else if (choice == 0) {
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    private static void handleAddMediaToCart() {
        System.out.print("Enter the title of the media to add to cart: ");
        String title = scanner.nextLine().trim();
        Media media = store.findByTitle(title);
        if (media == null) {
            System.out.println("Media with title \"" + title + "\" was not found in the store.");
            return;
        }
        cart.addMedia(media);
        if (media instanceof DigitalVideoDisc) {
            System.out.println("Current number of DVDs in cart: " + cart.getNumberOfDVDs());
        }
    }

    private static void handlePlayMediaInStore() {
        System.out.print("Enter the title of the media to play: ");
        String title = scanner.nextLine().trim();
        Media media = store.findByTitle(title);
        if (media == null) {
            System.out.println("Media with title \"" + title + "\" was not found in the store.");
            return;
        }
        if (media instanceof Playable) {
            ((Playable) media).play();
        } else {
            System.out.println("Media \"" + media.getTitle() + "\" is not playable.");
        }
    }

    private static void handleUpdateStore() {
        int choice = -1;
        while (choice != 0) {
            System.out.println("Update Store: ");
            System.out.println("--------------------------------");
            System.out.println("1. Add a media to store");
            System.out.println("2. Remove a media from store");
            System.out.println("0. Back");
            System.out.println("--------------------------------");
            System.out.println("Please choose a number: 0-1-2");
            choice = readInt();
            switch (choice) {
                case 1:
                    handleAddMediaToStore();
                    break;
                case 2:
                    handleRemoveMediaFromStore();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid choice. Please choose a number: 0-1-2");
            }
        }
    }

    private static void handleAddMediaToStore() {
        System.out.println("Choose media type to add:");
        System.out.println("1. DVD");
        System.out.println("2. CD");
        System.out.println("3. Book");
        System.out.println("0. Cancel");
        int type = readInt();
        if (type == 0) {
            return;
        }

        System.out.print("Enter title: ");
        String title = scanner.nextLine().trim();
        System.out.print("Enter category: ");
        String category = scanner.nextLine().trim();
        System.out.print("Enter cost: ");
        float cost = readFloat();

        if (type == 1) {
            System.out.print("Enter director: ");
            String director = scanner.nextLine().trim();
            System.out.print("Enter length (minutes): ");
            int length = readInt();
            store.addMedia(new DigitalVideoDisc(title, category, director, length, cost));
        } else if (type == 2) {
            System.out.print("Enter artist: ");
            String artist = scanner.nextLine().trim();
            System.out.print("Enter director: ");
            String director = scanner.nextLine().trim();
            CompactDisc cd = new CompactDisc(title, category, artist, director, cost);
            System.out.print("Enter number of tracks: ");
            int numTracks = readInt();
            for (int i = 0; i < numTracks; i++) {
                System.out.print("Track " + (i + 1) + " title: ");
                String trackTitle = scanner.nextLine().trim();
                System.out.print("Track " + (i + 1) + " length: ");
                int trackLength = readInt();
                cd.addTrack(new Track(trackTitle, trackLength));
            }
            store.addMedia(cd);
        } else if (type == 3) {
            Book book = new Book(title, category, cost);
            System.out.print("Enter number of authors: ");
            int numAuthors = readInt();
            for (int i = 0; i < numAuthors; i++) {
                System.out.print("Author " + (i + 1) + " name: ");
                book.addAuthor(scanner.nextLine().trim());
            }
            System.out.print("Enter book content/summary (optional): ");
            book.setContent(scanner.nextLine().trim());
            store.addMedia(book);
        } else {
            System.out.println("Invalid media type.");
        }
    }

    private static void handleRemoveMediaFromStore() {
        store.print();
        System.out.print("Enter the title of the media to remove from store: ");
        String title = scanner.nextLine().trim();
        Media media = store.findByTitle(title);
        if (media == null) {
            System.out.println("Media with title \"" + title + "\" was not found in the store.");
        } else {
            store.removeMedia(media);
        }
    }

    private static void handleSeeCurrentCart() {
        int choice = -1;
        while (choice != 0) {
            cart.print();
            cartMenu();
            choice = readInt();
            switch (choice) {
                case 1:
                    handleFilterCart();
                    break;
                case 2:
                    handleSortCart();
                    break;
                case 3:
                    handleRemoveFromCart();
                    break;
                case 4:
                    handlePlayMediaInCart();
                    break;
                case 5:
                    System.out.println("An order has been created! Thank you for shopping with AIMS.");
                    cart.emptyCart();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid choice. Please choose a number: 0-1-2-3-4-5");
            }
        }
    }

    private static void handleFilterCart() {
        System.out.println("Filter media in cart by:");
        System.out.println("1. ID");
        System.out.println("2. Title");
        System.out.println("0. Back");
        int choice = readInt();
        if (choice == 1) {
            System.out.print("Enter ID: ");
            int id = readInt();
            cart.searchById(id);
        } else if (choice == 2) {
            System.out.print("Enter title: ");
            String title = scanner.nextLine().trim();
            cart.searchByTitle(title);
        }
    }

    private static void handleSortCart() {
        System.out.println("Sort media in cart by:");
        System.out.println("1. Title");
        System.out.println("2. Cost");
        System.out.println("0. Back");
        int choice = readInt();
        if (choice == 1) {
            cart.sortByTitleCost();
            System.out.println("Cart sorted by title (then decreasing cost).");
        } else if (choice == 2) {
            cart.sortByCostTitle();
            System.out.println("Cart sorted by decreasing cost (then title).");
        }
    }

    private static void handleRemoveFromCart() {
        System.out.print("Enter the title of the media to remove from cart: ");
        String title = scanner.nextLine().trim();
        Media media = cart.findByTitle(title);
        if (media == null) {
            System.out.println("Media with title \"" + title + "\" was not found in the cart.");
        } else {
            cart.removeMedia(media);
        }
    }

    private static void handlePlayMediaInCart() {
        System.out.print("Enter the title of the media to play: ");
        String title = scanner.nextLine().trim();
        Media media = cart.findByTitle(title);
        if (media == null) {
            System.out.println("Media with title \"" + title + "\" was not found in the cart.");
            return;
        }
        if (media instanceof Playable) {
            ((Playable) media).play();
        } else {
            System.out.println("Media \"" + media.getTitle() + "\" is not playable.");
        }
    }

    private static int readInt() {
        while (true) {
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid integer: ");
            }
        }
    }

    private static float readFloat() {
        while (true) {
            String line = scanner.nextLine().trim();
            try {
                return Float.parseFloat(line);
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }
}
