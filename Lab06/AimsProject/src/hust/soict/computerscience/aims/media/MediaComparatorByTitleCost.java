package hust.soict.computerscience.aims.media;

import java.util.Comparator;

public class MediaComparatorByTitleCost implements Comparator<Media> {
    private static final Comparator<Media> COMPARATOR = Comparator
            .comparing(Media::getTitle, Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER))
            .thenComparing(Comparator.<Media>comparingDouble(Media::getCost).reversed());

    @Override
    public int compare(Media m1, Media m2) {
        return COMPARATOR.compare(m1, m2);
    }
}
