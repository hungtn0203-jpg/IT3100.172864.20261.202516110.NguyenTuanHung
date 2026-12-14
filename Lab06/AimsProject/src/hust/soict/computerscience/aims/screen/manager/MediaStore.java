package hust.soict.computerscience.aims.screen.manager;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;

import hust.soict.computerscience.aims.media.CompactDisc;
import hust.soict.computerscience.aims.media.DigitalVideoDisc;
import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.media.Playable;
import hust.soict.computerscience.aims.media.Track;

public class MediaStore extends JPanel {
    private Media media;

    public MediaStore(Media media) {
        this.media = media;
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        JLabel title = new JLabel(media.getTitle());
        title.setFont(new Font(title.getFont().getName(), Font.PLAIN, 15));
        title.setAlignmentX(CENTER_ALIGNMENT);

        JLabel cost = new JLabel("" + media.getCost() + " $");
        cost.setAlignmentX(CENTER_ALIGNMENT);

        JPanel container = new JPanel();
        container.setLayout(new FlowLayout(FlowLayout.CENTER));

        if (media instanceof Playable) {
            JButton playButton = new JButton("Play");
            playButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    showPlayDialog();
                }
            });
            container.add(playButton);
        }

        this.add(Box.createVerticalGlue());
        this.add(title);
        this.add(cost);
        this.add(Box.createVerticalGlue());
        this.add(container);

        this.setBorder(BorderFactory.createLineBorder(Color.BLACK));
    }

    private void showPlayDialog() {
        JDialog playDialog = new JDialog(SwingUtilities.getWindowAncestor(this), "Playing Media");
        playDialog.setLayout(new BorderLayout(10, 10));

        StringBuilder sb = new StringBuilder();
        if (media instanceof DigitalVideoDisc) {
            DigitalVideoDisc dvd = (DigitalVideoDisc) media;
            if (dvd.getLength() <= 0) {
                sb.append("Cannot play DVD \"").append(dvd.getTitle()).append("\" because length is 0 or less.");
            } else {
                sb.append("Playing DVD: ").append(dvd.getTitle()).append("\n");
                sb.append("DVD length: ").append(dvd.getLength()).append("\n");
            }
        } else if (media instanceof CompactDisc) {
            CompactDisc cd = (CompactDisc) media;
            if (cd.getTracks().isEmpty() || cd.getLength() <= 0) {
                sb.append("Cannot play CD \"").append(cd.getTitle()).append("\" because it has no playable tracks.");
            } else {
                sb.append("Playing CD: ").append(cd.getTitle()).append("\n");
                sb.append("CD artist: ").append(cd.getArtist()).append("\n");
                sb.append("CD length: ").append(cd.getLength()).append("\n\n");
                for (Track track : cd.getTracks()) {
                    if (track.getLength() > 0) {
                        sb.append("Playing track: ").append(track.getTitle())
                          .append(" (").append(track.getLength()).append(")\n");
                    } else {
                        sb.append("Cannot play track: ").append(track.getTitle()).append("\n");
                    }
                }
            }
        } else {
            sb.append("Playing media: ").append(media.getTitle());
        }

        JTextArea textArea = new JTextArea(sb.toString());
        textArea.setEditable(false);
        textArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        playDialog.add(new JScrollPane(textArea), BorderLayout.CENTER);

        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                playDialog.dispose();
            }
        });
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottomPanel.add(closeButton);
        playDialog.add(bottomPanel, BorderLayout.SOUTH);

        playDialog.setSize(380, 240);
        playDialog.setLocationRelativeTo(this);
        playDialog.setVisible(true);
    }
}
