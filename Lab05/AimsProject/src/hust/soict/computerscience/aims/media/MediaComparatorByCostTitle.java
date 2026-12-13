package hust.soict.computerscience.aims.media;

import java.util.Comparator;

public class MediaComparatorByCostTitle implements Comparator<Media> {
    private static final Comparator<Media> COMPARATOR = Comparator
            .<Media>comparingDouble(Media::getCost).reversed()
            .thenComparing(Media::getTitle, Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER));

    @Override
    public int compare(Media m1, Media m2) {
        return COMPARATOR.compare(m1, m2);
    }
}
