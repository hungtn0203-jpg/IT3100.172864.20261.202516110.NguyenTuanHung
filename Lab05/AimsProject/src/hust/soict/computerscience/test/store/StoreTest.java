package hust.soict.computerscience.test.store;

import hust.soict.computerscience.aims.media.Book;
import hust.soict.computerscience.aims.media.CompactDisc;
import hust.soict.computerscience.aims.media.DigitalVideoDisc;
import hust.soict.computerscience.aims.media.Track;
import hust.soict.computerscience.aims.store.Store;

public class StoreTest {
    public static void main(String[] args) {
        Store store = new Store();

        DigitalVideoDisc dvd1 = new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f);
        DigitalVideoDisc dvd2 = new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 87, 24.95f);
        CompactDisc cd1 = new CompactDisc("Meteora", "Rock", "Linkin Park", "Don Gilmore", 16.50f);
        cd1.addTrack(new Track("Numb", 3));
        Book book1 = new Book("Effective Java", "Programming", 45.00f);
        book1.addAuthor("Joshua Bloch");

        store.addMedia(dvd1);
        store.addMedia(dvd2);
        store.addMedia(cd1);
        store.addMedia(book1);
        store.print();

        store.removeMedia(dvd2);
        store.removeMedia(dvd2); // Test removing an item not in store
        store.print();
    }
}
