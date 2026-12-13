package hust.soict.computerscience.aims.store;

import java.util.ArrayList;

import hust.soict.computerscience.aims.media.Media;

public class Store {
    private ArrayList<Media> itemsInStore = new ArrayList<Media>();

    public Store() {
        this.itemsInStore = new ArrayList<Media>();
    }

    public ArrayList<Media> getItemsInStore() {
        return itemsInStore;
    }

    public void addMedia(Media media) {
        if (media == null) {
            System.out.println("Cannot add null media to store.");
            return;
        }
        if (itemsInStore.contains(media)) {
            System.out.println("The media \"" + media.getTitle() + "\" is already in the store.");
            return;
        }
        itemsInStore.add(media);
        System.out.println("Added \"" + media.getTitle() + "\" to the store.");
    }

    public void removeMedia(Media media) {
        if (media == null) {
            System.out.println("Cannot remove null media from store.");
            return;
        }
        if (itemsInStore.contains(media)) {
            itemsInStore.remove(media);
            System.out.println("Removed \"" + media.getTitle() + "\" from the store.");
        } else {
            System.out.println("The media \"" + media.getTitle() + "\" does not exist in the store.");
        }
    }

    public Media findByTitle(String title) {
        if (title == null) {
            return null;
        }
        for (Media media : itemsInStore) {
            if (media.getTitle() != null && media.getTitle().equalsIgnoreCase(title.trim())) {
                return media;
            }
        }
        return null;
    }

    public void print() {
        System.out.println("**********************STORE************************");
        if (itemsInStore.isEmpty()) {
            System.out.println("The store is currently empty.");
        } else {
            for (int i = 0; i < itemsInStore.size(); i++) {
                Media media = itemsInStore.get(i);
                System.out.println((i + 1) + ". [ID=" + media.getId() + "] " + media.toString());
            }
        }
        System.out.println("***************************************************");
    }
}
