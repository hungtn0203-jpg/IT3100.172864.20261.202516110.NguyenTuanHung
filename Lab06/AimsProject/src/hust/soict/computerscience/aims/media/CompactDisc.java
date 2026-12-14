package hust.soict.computerscience.aims.media;

import java.util.ArrayList;
import java.util.List;

public class CompactDisc extends Disc implements Playable {
    private String artist;
    private ArrayList<Track> tracks = new ArrayList<Track>();

    public CompactDisc() {
        super();
        this.tracks = new ArrayList<Track>();
    }

    public CompactDisc(String title, String category, String artist, String director, float cost) {
        super(title, category, director, cost);
        this.artist = artist;
        this.tracks = new ArrayList<Track>();
    }

    public CompactDisc(String title, String category, String artist, String director, float cost, List<Track> tracks) {
        super(title, category, director, cost);
        this.artist = artist;
        this.tracks = new ArrayList<Track>();
        if (tracks != null) {
            for (Track track : tracks) {
                addTrack(track);
            }
        }
    }

    public CompactDisc(int id, String title, String category, String artist, String director, float cost) {
        super(id, title, category, director, 0, cost);
        this.artist = artist;
        this.tracks = new ArrayList<Track>();
    }

    public CompactDisc(int id, String title, String category, String artist, String director, float cost, List<Track> tracks) {
        super(id, title, category, director, 0, cost);
        this.artist = artist;
        this.tracks = new ArrayList<Track>();
        if (tracks != null) {
            for (Track track : tracks) {
                addTrack(track);
            }
        }
    }

    public String getArtist() {
        return artist;
    }

    public ArrayList<Track> getTracks() {
        return tracks;
    }

    public void addTrack(Track track) {
        if (track == null) {
            System.out.println("Track cannot be null.");
            return;
        }
        if (tracks.contains(track)) {
            System.out.println("Track \"" + track.getTitle() + "\" is already in the CD \"" + getTitle() + "\".");
        } else {
            tracks.add(track);
            System.out.println("Added track \"" + track.getTitle() + "\" to CD \"" + getTitle() + "\".");
        }
    }

    public void removeTrack(Track track) {
        if (track == null) {
            System.out.println("Track cannot be null.");
            return;
        }
        if (tracks.contains(track)) {
            tracks.remove(track);
            System.out.println("Removed track \"" + track.getTitle() + "\" from CD \"" + getTitle() + "\".");
        } else {
            System.out.println("Track \"" + track.getTitle() + "\" does not exist in CD \"" + getTitle() + "\".");
        }
    }

    @Override
    public int getLength() {
        int totalLength = 0;
        for (Track track : tracks) {
            totalLength += track.getLength();
        }
        return totalLength;
    }

    @Override
    public void play() {
        if (tracks.isEmpty() || this.getLength() <= 0) {
            System.out.println("Cannot play CD \"" + this.getTitle() + "\" because it has no playable tracks or total length is 0 or less.");
            return;
        }
        System.out.println("Playing CD: " + this.getTitle());
        System.out.println("CD artist: " + this.getArtist());
        System.out.println("CD length: " + this.getLength());
        for (Track track : tracks) {
            track.play();
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("CD - ").append(getTitle())
                .append(" - ").append(getCategory())
                .append(" - ").append(artist)
                .append(" - ").append(getDirector())
                .append(" - ").append(getLength())
                .append(": ").append(getCost()).append(" $");
        if (!tracks.isEmpty()) {
            sb.append(" | Tracks: ");
            for (int i = 0; i < tracks.size(); i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(tracks.get(i).getTitle())
                        .append(" (").append(tracks.get(i).getLength()).append(")");
            }
        }
        return sb.toString();
    }
}
