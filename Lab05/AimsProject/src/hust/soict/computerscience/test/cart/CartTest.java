package hust.soict.computerscience.test.cart;

import hust.soict.computerscience.aims.cart.Cart;
import hust.soict.computerscience.aims.media.Book;
import hust.soict.computerscience.aims.media.CompactDisc;
import hust.soict.computerscience.aims.media.DigitalVideoDisc;
import hust.soict.computerscience.aims.media.Track;

public class CartTest {
    public static void main(String[] args) {
        // Create a new cart
        Cart cart = new Cart();

        // Create new DVD objects and add them to the cart
        DigitalVideoDisc dvd1 = new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f);
        cart.addMedia(dvd1);

        DigitalVideoDisc dvd2 = new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 87, 24.95f);
        cart.addMedia(dvd2);

        DigitalVideoDisc dvd3 = new DigitalVideoDisc("Aladin", "Animation", 18.99f);
        cart.addMedia(dvd3);

        // Add CD and Book to test polymorphic Cart
        CompactDisc cd = new CompactDisc("Hybrid Theory", "Rock", "Linkin Park", "Don Gilmore", 15.50f);
        cd.addTrack(new Track("In the End", 4));
        cart.addMedia(cd);

        Book book = new Book("Clean Code", "Programming", 29.99f);
        book.addAuthor("Robert C. Martin");
        cart.addMedia(book);

        // Test the print method
        cart.print();

        // Test search methods
        System.out.println("\n--- Search by ID ---");
        cart.searchById(dvd2.getId());
        cart.searchById(999);

        System.out.println("\n--- Search by Title ---");
        cart.searchByTitle("Lion");
        cart.searchByTitle("Unknown Title");

        // Test sort methods
        System.out.println("\n--- Sort by Title then Cost ---");
        cart.sortByTitleCost();
        cart.print();

        System.out.println("\n--- Sort by Cost then Title ---");
        cart.sortByCostTitle();
        cart.print();
    }
}
