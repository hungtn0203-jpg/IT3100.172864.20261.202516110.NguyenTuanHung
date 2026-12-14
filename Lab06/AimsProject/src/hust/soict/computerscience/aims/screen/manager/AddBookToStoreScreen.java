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

import hust.soict.computerscience.aims.media.Book;
import hust.soict.computerscience.aims.store.Store;

public class AddBookToStoreScreen extends AddItemToStoreScreen {
    private JTextField tfTitle;
    private JTextField tfCategory;
    private JTextField tfCost;
    private JTextField tfAuthors;

    public AddBookToStoreScreen(Store store) {
        super(store);
        initUI("Add Book", "AIMS - Add Book");
    }

    @Override
    protected JPanel createCenter() {
        JPanel center = new JPanel(new BorderLayout(10, 10));
        center.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 15));

        formPanel.add(new JLabel("Title:"));
        tfTitle = new JTextField();
        formPanel.add(tfTitle);

        formPanel.add(new JLabel("Category:"));
        tfCategory = new JTextField();
        formPanel.add(tfCategory);

        formPanel.add(new JLabel("Cost:"));
        tfCost = new JTextField();
        formPanel.add(tfCost);

        formPanel.add(new JLabel("Authors (comma-separated):"));
        tfAuthors = new JTextField();
        formPanel.add(tfAuthors);

        JButton btnAdd = new JButton("Add Book");
        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addBook();
            }
        });

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.add(btnAdd);

        center.add(formPanel, BorderLayout.NORTH);
        center.add(buttonPanel, BorderLayout.CENTER);
        return center;
    }

    private void addBook() {
        String title = tfTitle.getText().trim();
        String category = tfCategory.getText().trim();
        String costText = tfCost.getText().trim();
        String authorsText = tfAuthors.getText().trim();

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

        Book book = new Book(title, category, cost);
        if (!authorsText.isEmpty()) {
            String[] authors = authorsText.split(",");
            for (String author : authors) {
                if (!author.trim().isEmpty()) {
                    book.addAuthor(author.trim());
                }
            }
        }

        store.addMedia(book);
        JOptionPane.showMessageDialog(this, "Added book \"" + title + "\" to store.");
        dispose();
        new StoreManagerScreen(store);
    }
}
