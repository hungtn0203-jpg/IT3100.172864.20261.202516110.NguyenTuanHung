package hust.soict.computerscience.aims.screen.manager;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import hust.soict.computerscience.aims.media.CompactDisc;
import hust.soict.computerscience.aims.media.Track;
import hust.soict.computerscience.aims.store.Store;

public class AddCompactDiscToStoreScreen extends AddItemToStoreScreen {
    private JTextField tfTitle;
    private JTextField tfCategory;
    private JTextField tfArtist;
    private JTextField tfDirector;
    private JTextField tfCost;
    private JTextField tfTracks;

    public AddCompactDiscToStoreScreen(Store store) {
        super(store);
        initUI("Add CD", "AIMS - Add CD");
    }

    @Override
    protected JPanel createCenter() {
        JPanel center = new JPanel(new BorderLayout(10, 10));
        center.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 15));

        formPanel.add(new JLabel("Title:"));
        tfTitle = new JTextField();
        formPanel.add(tfTitle);

        formPanel.add(new JLabel("Category:"));
        tfCategory = new JTextField();
        formPanel.add(tfCategory);

        formPanel.add(new JLabel("Artist:"));
        tfArtist = new JTextField();
        formPanel.add(tfArtist);

        formPanel.add(new JLabel("Director:"));
        tfDirector = new JTextField();
        formPanel.add(tfDirector);

        formPanel.add(new JLabel("Cost:"));
        tfCost = new JTextField();
        formPanel.add(tfCost);

        formPanel.add(new JLabel("Tracks (title:length, comma-separated):"));
        tfTracks = new JTextField();
        formPanel.add(tfTracks);

        JButton btnAdd = new JButton("Add CD");
        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addCompactDisc();
            }
        });

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.add(btnAdd);

        center.add(formPanel, BorderLayout.NORTH);
        center.add(buttonPanel, BorderLayout.CENTER);
        return center;
    }

    private void addCompactDisc() {
        String title = tfTitle.getText().trim();
        String category = tfCategory.getText().trim();
        String artist = tfArtist.getText().trim();
        String director = tfDirector.getText().trim();
        String costText = tfCost.getText().trim();
        String tracksText = tfTracks.getText().trim();

        if (title.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Title cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        float cost;
        try {
            cost = Float.parseFloat(costText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid cost value.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        CompactDisc cd = new CompactDisc(title, category, artist, director, cost);
        if (!tracksText.isEmpty()) {
            String[] entries = tracksText.split(",");
            for (String entry : entries) {
                String[] parts = entry.split(":");
                if (parts.length == 2) {
                    String trackTitle = parts[0].trim();
                    try {
                        int trackLength = Integer.parseInt(parts[1].trim());
                        if (!trackTitle.isEmpty()) {
                            cd.addTrack(new Track(trackTitle, trackLength));
                        }
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(this, "Invalid track length in: " + entry, "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                }
            }
        }

        store.addMedia(cd);
        JOptionPane.showMessageDialog(this, "Added CD \"" + title + "\" to store.");
        dispose();
        new StoreManagerScreen(store);
    }
}
