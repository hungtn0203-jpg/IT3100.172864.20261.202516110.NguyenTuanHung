package hust.soict.computerscience.aims.media;

import java.util.Comparator;

public abstract class Media {
    public static final Comparator<Media> COMPARE_BY_TITLE_COST = new MediaComparatorByTitleCost();
    public static final Comparator<Media> COMPARE_BY_COST_TITLE = new MediaComparatorByCostTitle();

    private static int nbMedia = 0;

    private int id;
    private String title;
    private String category;
    private float cost;

    public Media() {
        this.id = ++nbMedia;
    }

    public Media(String title) {
        this.id = ++nbMedia;
        this.title = title;
    }

    public Media(String title, String category, float cost) {
        this.id = ++nbMedia;
        this.title = title;
        this.category = category;
        this.cost = cost;
    }

    public Media(int id, String title, String category, float cost) {
        this.id = id;
        if (id > nbMedia) {
            nbMedia = id;
        }
        this.title = title;
        this.category = category;
        this.cost = cost;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public float getCost() {
        return cost;
    }

    public void setCost(float cost) {
        this.cost = cost;
    }

    public boolean isMatch(String title) {
        if (this.title == null || title == null) {
            return false;
        }
        return this.title.toLowerCase().contains(title.trim().toLowerCase());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || !(o instanceof Media)) {
            return false;
        }
        Media other = (Media) o;
        if (this.title == null) {
            return other.title == null;
        }
        return this.title.equals(other.title);
    }

    @Override
    public String toString() {
        return "Media - " + title + " - " + category + ": " + cost + " $";
    }
}
