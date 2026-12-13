package hust.soict.computerscience.aims.media;

public class Track implements Playable {
    private String title;
    private int length;

    public Track() {
    }

    public Track(String title, int length) {
        this.title = title;
        this.length = length;
    }

    public String getTitle() {
        return title;
    }

    public int getLength() {
        return length;
    }

    @Override
    public void play() {
        if (this.length <= 0) {
            System.out.println("Cannot play track \"" + this.title + "\" because its length is 0 or less.");
            return;
        }
        System.out.println("Playing track: " + this.getTitle());
        System.out.println("Track length: " + this.getLength());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || !(o instanceof Track)) {
            return false;
        }
        Track other = (Track) o;
        if (this.length != other.length) {
            return false;
        }
        if (this.title == null) {
            return other.title == null;
        }
        return this.title.equals(other.title);
    }

    @Override
    public String toString() {
        return "Track - " + title + " (" + length + " min)";
    }
}
