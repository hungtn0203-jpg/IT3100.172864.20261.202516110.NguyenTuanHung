package hust.soict.computerscience.aims.media;

import java.util.ArrayList;
import java.util.List;

public class Book extends Media {
    private List<String> authors = new ArrayList<String>();
    private String content = "";

    public Book() {
        super();
        this.authors = new ArrayList<String>();
    }

    public Book(String title, String category, float cost) {
        super(title, category, cost);
        this.authors = new ArrayList<String>();
    }

    public Book(String title, String category, float cost, List<String> authors) {
        super(title, category, cost);
        this.authors = new ArrayList<String>();
        if (authors != null) {
            for (String author : authors) {
                addAuthor(author);
            }
        }
    }

    public Book(int id, String title, String category, float cost) {
        super(id, title, category, cost);
        this.authors = new ArrayList<String>();
    }

    public Book(int id, String title, String category, float cost, List<String> authors) {
        super(id, title, category, cost);
        this.authors = new ArrayList<String>();
        if (authors != null) {
            for (String author : authors) {
                addAuthor(author);
            }
        }
    }

    public void addAuthor(String authorName) {
        if (authorName == null || authorName.trim().isEmpty()) {
            System.out.println("Author name cannot be empty.");
            return;
        }
        if (!authors.contains(authorName)) {
            authors.add(authorName);
            System.out.println("Added author \"" + authorName + "\" to book \"" + getTitle() + "\".");
        } else {
            System.out.println("Author \"" + authorName + "\" is already in the author list.");
        }
    }

    public void removeAuthor(String authorName) {
        if (authors.contains(authorName)) {
            authors.remove(authorName);
            System.out.println("Removed author \"" + authorName + "\" from book \"" + getTitle() + "\".");
        } else {
            System.out.println("Author \"" + authorName + "\" is not in the author list.");
        }
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = (content == null) ? "" : content;
    }

    public int getContentLength() {
        if (content == null || content.trim().isEmpty()) {
            return 0;
        }
        return content.trim().split("\\s+").length;
    }

    @Override
    public String toString() {
        return "Book - " + getTitle()
                + " - " + getCategory()
                + " - Authors: " + authors
                + " - Content length: " + getContentLength() + " tokens"
                + ": " + getCost() + " $";
    }
}
