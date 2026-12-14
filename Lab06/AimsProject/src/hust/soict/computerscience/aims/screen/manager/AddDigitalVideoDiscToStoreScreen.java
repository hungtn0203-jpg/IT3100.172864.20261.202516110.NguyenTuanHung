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

import hust.soict.computerscience.aims.media.DigitalVideoDisc;
import hust.soict.computerscience.aims.store.Store;

public class AddDigitalVideoDiscToStoreScreen extends AddItemToStoreScreen {
    private JTextField tfTitle;
    private JTextField tfCategory;
    private JTextField tfDirector;
    private JTextField tfLength;
    private JTextField tfCost;

    public AddDigitalVideoDiscToStoreScreen(Store store) {
        super(store);
        initUI("Add DVD", "AIMS - Add DVD");
    }

    @Override
    protected JPanel createCenter() {
        JPanel center = new JPanel(new BorderLayout(10, 10));
        center.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 15));

        formPanel.add(new JLabel("Title:"));
        tfTitle = new JTextField();
        formPanel.add(tfTitle);

        formPanel.add(new JLabel("Category:"));
        tfCategory = new JTextField();
        formPanel.add(tfCategory);

        formPanel.add(new JLabel("Director:"));
        tfDirector = new JTextField();
        formPanel.add(tfDirector);

        formPanel.add(new JLabel("Length:"));
        tfLength = new JTextField();
        formPanel.add(tfLength);

        formPanel.add(new JLabel("Cost:"));
        tfCost = new JTextField();
        formPanel.add(tfCost);

        JButton btnAdd = new JButton("Add DVD");
        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addDigitalVideoDisc();
            }
        });

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.add(btnAdd);

        center.add(formPanel, BorderLayout.NORTH);
        center.add(buttonPanel, BorderLayout.CENTER);
        return center;
    }

    private void addDigitalVideoDisc() {
        String title = tfTitle.getText().trim();
        String category = tfCategory.getText().trim();
        String director = tfDirector.getText().trim();
        String lengthText = tfLength.getText().trim();
        String costText = tfCost.getText().trim();

        if (title.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Title cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int length;
        float cost;
        try {
            length = Integer.parseInt(lengthText);
            cost = Float.parseFloat(costText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid length or cost value.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        DigitalVideoDisc dvd = new DigitalVideoDisc(title, category, director, length, cost);
        store.addMedia(dvd);
        JOptionPane.showMessageDialog(this, "Added DVD \"" + title + "\" to store.");
        dispose();
        new StoreManagerScreen(store);
    }
}
