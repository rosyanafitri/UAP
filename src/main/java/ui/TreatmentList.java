package ui;

import model.Treatment;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class TreatmentList extends JFrame {

    private JPanel listPanel;
    private ArrayList<Treatment> data = new ArrayList<>();

    public TreatmentList(String category) {
        setTitle(category + " Treatment");
        setSize(500, 600);
        setLocationRelativeTo(null);

        loadData(category);

        JPanel container = new JPanel(new BorderLayout());
        container.setBackground(new Color(255, 240, 245));

        JTextField search = new JTextField();
        search.setPreferredSize(new Dimension(200, 35));

        RoundedButton searchBtn = new RoundedButton("Search");

        JPanel top = new JPanel();
        top.setBackground(new Color(255, 240, 245));
        top.add(search);
        top.add(searchBtn);

        listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.setBackground(new Color(255, 240, 245));

        JScrollPane scroll = new JScrollPane(listPanel);
        scroll.setBorder(null);

        searchBtn.addActionListener(e -> refresh(search.getText()));

        container.add(top, BorderLayout.NORTH);
        container.add(scroll, BorderLayout.CENTER);

        add(container);
        refresh("");
        setVisible(true);
    }

    private void loadData(String cat) {
        if (cat.equals("Hair")) {
            data.add(new Treatment(cat,"Hair Spa",150000));
            data.add(new Treatment(cat,"Creambath",120000));
            data.add(new Treatment(cat,"Hair Mask",180000));
            data.add(new Treatment(cat,"Hair Coloring",350000));
        } else {
            data.add(new Treatment(cat,"Facial Basic",150000));
            data.add(new Treatment(cat,"Facial Acne",200000));
            data.add(new Treatment(cat,"Facial Brightening",220000));
            data.add(new Treatment(cat,"Body Whitening",350000));
        }
    }

    private void refresh(String key) {
        listPanel.removeAll();

        for (Treatment t : data) {
            if (t.getName().toLowerCase().contains(key.toLowerCase())) {
                listPanel.add(createCard(t));
                listPanel.add(Box.createVerticalStrut(15));
            }
        }

        listPanel.revalidate();
        listPanel.repaint();
    }

    private JPanel createCard(Treatment t) {
        JPanel card = new JPanel();
        card.setLayout(new BorderLayout());
        card.setMaximumSize(new Dimension(400, 80));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createEmptyBorder(10,15,10,15));

        JLabel name = new JLabel(t.getName());
        name.setFont(new Font("Arial", Font.BOLD, 16));
        name.setForeground(new Color(160, 100, 190));

        JLabel price = new JLabel("Rp " + (int)t.getPrice());

        RoundedButton book = new RoundedButton("Reservasi");
        book.setPreferredSize(new Dimension(110,35));

        book.addActionListener(e ->
                new ReservationForm(t.getName(), t.getPrice())
        );

        JPanel right = new JPanel();
        right.setBackground(Color.WHITE);
        right.add(book);

        card.add(name, BorderLayout.NORTH);
        card.add(price, BorderLayout.CENTER);
        card.add(right, BorderLayout.EAST);

        return card;
    }
}
