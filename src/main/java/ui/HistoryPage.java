package ui;

import util.FileManager;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class HistoryPage extends JFrame {

    private JPanel listPanel;

    public HistoryPage() {
        setTitle("History Reservasi");
        setSize(500, 600);
        setLocationRelativeTo(null);

        GradientPanel bg = new GradientPanel();
        bg.setLayout(new BorderLayout());

        JTextField search = new JTextField();
        search.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        RoundedButton searchBtn = new RoundedButton("Search");

        JPanel top = new JPanel(new BorderLayout(10, 10));
        top.setOpaque(false);
        top.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        top.add(search, BorderLayout.CENTER);
        top.add(searchBtn, BorderLayout.EAST);

        listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.setOpaque(false);

        JScrollPane scroll = new JScrollPane(listPanel);
        scroll.setBorder(null);
        scroll.getViewport().setOpaque(false);
        scroll.setOpaque(false);

        searchBtn.addActionListener(e -> loadData(search.getText()));

        bg.add(top, BorderLayout.NORTH);
        bg.add(scroll, BorderLayout.CENTER);

        add(bg);
        loadData("");
        setVisible(true);
    }

    private void loadData(String key) {
        listPanel.removeAll();
        try {
            BufferedReader br = FileManager.read();
            String line;
            while ((line = br.readLine()) != null) {
                if (line.toLowerCase().contains(key.toLowerCase())) {
                    String[] d = line.split(",");
                    listPanel.add(createCard(d, line));
                    listPanel.add(Box.createVerticalStrut(15));
                }
            }
        } catch (Exception e) {
            JLabel empty = new JLabel("Belum ada reservasi 💕", SwingConstants.CENTER);
            empty.setForeground(new Color(160, 100, 190));
            listPanel.add(empty);
        }
        listPanel.revalidate();
        listPanel.repaint();
    }

    private JPanel createCard(String[] d, String rawLine) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        card.setMaximumSize(new Dimension(380, 180));

        JPanel info = new JPanel(new GridLayout(5, 1));
        info.setOpaque(false);

        info.add(label("👩 " + d[0]));
        info.add(label("💆 " + d[1]));
        info.add(label("📅 Tanggal: " + d[2]));
        info.add(label("⏰ Jam: " + d[3]));
        info.add(label("💰 Rp " + d[4]));

        RoundedButton editBtn = new RoundedButton("Edit");
        RoundedButton deleteBtn = new RoundedButton("Hapus");

        editBtn.setPreferredSize(new Dimension(80, 30));
        deleteBtn.setPreferredSize(new Dimension(80, 30));

        editBtn.addActionListener(e -> editData(d, rawLine));
        deleteBtn.addActionListener(e -> deleteData(rawLine));

        JPanel action = new JPanel();
        action.setOpaque(false);
        action.add(editBtn);
        action.add(deleteBtn);

        card.add(info, BorderLayout.CENTER);
        card.add(action, BorderLayout.SOUTH);

        return card;
    }

    private void editData(String[] d, String oldLine) {
        JTextField name = new JTextField(d[0]);
        JTextField date = new JTextField(d[2]);
        JTextField time = new JTextField(d[3]);

        Object[] form = {
                "Nama", name,
                "Tanggal", date,
                "Jam", time
        };

        int result = JOptionPane.showConfirmDialog(
                this, form, "Edit Reservasi", JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION) {
            String newLine = name.getText() + "," + d[1] + "," +
                    date.getText() + "," + time.getText() + "," + d[4];
            replaceLine(oldLine, newLine);
            loadData("");
        }
    }

    private void deleteData(String line) {
        int confirm = JOptionPane.showConfirmDialog(
                this, "Yakin hapus reservasi ini?", "Konfirmasi",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            replaceLine(line, null);
            loadData("");
        }
    }

    private void replaceLine(String oldLine, String newLine) {
        try {
            BufferedReader br = FileManager.read();
            List<String> lines = new ArrayList<>();
            String line;

            while ((line = br.readLine()) != null) {
                if (!line.equals(oldLine)) {
                    lines.add(line);
                } else if (newLine != null) {
                    lines.add(newLine);
                }
            }

            BufferedWriter bw = new BufferedWriter(new FileWriter("reservations.csv"));
            for (String l : lines) {
                bw.write(l);
                bw.newLine();
            }
            bw.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private JLabel label(String text) {
        JLabel lb = new JLabel(text);
        lb.setForeground(new Color(150, 90, 180));
        lb.setFont(new Font("Arial", Font.PLAIN, 14));
        return lb;
    }

    static class GradientPanel extends JPanel {
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            GradientPaint gp = new GradientPaint(
                    0, 0, new Color(255, 230, 240),
                    0, getHeight(), Color.WHITE
            );
            g2.setPaint(gp);
            g2.fillRect(0, 0, getWidth(), getHeight());
        }
    }
}
