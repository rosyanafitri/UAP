package ui;

import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {

    public Dashboard() {
        setTitle("Salon & Beauty Care");
        setSize(520, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // PANEL UTAMA
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(255, 240, 245)); // soft pink

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.anchor = GridBagConstraints.CENTER;

        // JUDUL
        JLabel title = new JLabel("💖 Salon & Beauty Care 💖");
        title.setFont(new Font("Serif", Font.BOLD, 28));
        title.setForeground(new Color(170, 110, 200));

        gbc.gridy = 0;
        mainPanel.add(title, gbc);

        // BUTTON SIZE
        Dimension btnSize = new Dimension(320, 60);

        // BUTTON HAIR
        RoundedButton hairBtn = new RoundedButton("Hair Treatment");
        hairBtn.setPreferredSize(btnSize);
        hairBtn.addActionListener(e -> new TreatmentList("Hair"));

        gbc.gridy = 1;
        mainPanel.add(hairBtn, gbc);

        // BUTTON SKIN
        RoundedButton skinBtn = new RoundedButton("Skin Treatment");
        skinBtn.setPreferredSize(btnSize);
        skinBtn.addActionListener(e -> new TreatmentList("Skin"));

        gbc.gridy = 2;
        mainPanel.add(skinBtn, gbc);

        // BUTTON HISTORY
        RoundedButton historyBtn = new RoundedButton("History Reservasi");
        historyBtn.setPreferredSize(btnSize);
        historyBtn.addActionListener(e -> new HistoryPage());

        gbc.gridy = 3;
        mainPanel.add(historyBtn, gbc);

        add(mainPanel);
        setVisible(true);
    }
}
