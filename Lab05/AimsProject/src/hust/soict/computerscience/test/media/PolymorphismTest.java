package hust.soict.computerscience.test.media;

import java.util.ArrayList;
import java.util.List;

import hust.soict.computerscience.aims.media.Book;
import hust.soict.computerscience.aims.media.CompactDisc;
import hust.soict.computerscience.aims.media.DigitalVideoDisc;
import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.media.Track;

public class PolymorphismTest {
    public static void main(String[] args) {
        List<Media> mediae = new ArrayList<Media>();

        // Create some media: CD, DVD, and Book
        CompactDisc cd = new CompactDisc("Thriller", "Pop", "Michael Jackson", "Quincy Jones", 19.99f);
        cd.addTrack(new Track("Beat It", 4));
        cd.addTrack(new Track("Billie Jean", 5));

        DigitalVideoDisc dvd = new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f);

        Book book = new Book("Object-Oriented Design", "Computer Science", 32.50f);
        book.addAuthor("Grady Booch");
        book.setContent("Fundamental principles of object oriented analysis and design");

        mediae.add(cd);
        mediae.add(dvd);
        mediae.add(book);

        for (Media m : mediae) {
            System.out.println(m.toString());
        }
    }
}
