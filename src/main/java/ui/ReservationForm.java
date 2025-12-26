package ui;

import model.Reservation;
import util.FileManager;

import javax.swing.*;
import java.awt.*;

public class ReservationForm extends JFrame {

    public ReservationForm(String treatment, double price) {
        setTitle("Reservasi Treatment");
        setSize(450, 420);
        setLocationRelativeTo(null);

        // PANEL GRADIENT
        JPanel bg = new GradientPanel();
        bg.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.insets = new Insets(10, 10, 10, 10);

        // CARD FORM
        JPanel card = new RoundedPanel();
        card.setLayout(new GridLayout(6, 1, 10, 10));
        card.setPreferredSize(new Dimension(330, 330));

        JLabel title = new JLabel("💖 Reservasi 💖", SwingConstants.CENTER);
        title.setFont(new Font("Serif", Font.BOLD, 22));
        title.setForeground(new Color(170, 100, 200));

        JTextField nameField = roundedField("Nama Pelanggan");
        JComboBox<String> dateBox = roundedCombo(new String[]{"1","2","3","4","5","6","7","8","9","10","11","12","13","14","15","16","17","18","19","20","21","22","23","24","25","26","27","28","29","30","31"});
        JComboBox<String> timeBox = roundedCombo(new String[]{"10:00","11:00","12:00","13:00","14:00","15:00","16:00","17:00"});

        RoundedButton saveBtn = new RoundedButton("Simpan Reservasi");
        saveBtn.setPreferredSize(new Dimension(200, 40));

        saveBtn.addActionListener(e -> {
            try {
                Reservation r = new Reservation(
                        nameField.getText(),
                        treatment,
                        dateBox.getSelectedItem().toString(),
                        timeBox.getSelectedItem().toString(),
                        price
                );
                FileManager.save(r.toCSV());
                JOptionPane.showMessageDialog(this, "Reservasi berhasil 💕");
                dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Input tidak valid!");
            }
        });

        card.add(title);
        card.add(nameField);
        card.add(dateBox);
        card.add(timeBox);
        card.add(saveBtn);

        bg.add(card, gbc);
        add(bg);
        setVisible(true);
    }

    // INPUT LENGKUNG
    private JTextField roundedField(String placeholder) {
        JTextField tf = new JTextField(placeholder);
        tf.setBorder(BorderFactory.createEmptyBorder(10,15,10,15));
        tf.setBackground(Color.WHITE);
        return tf;
    }

    private JComboBox<String> roundedCombo(String[] data) {
        JComboBox<String> cb = new JComboBox<>(data);
        cb.setBackground(Color.WHITE);
        cb.setBorder(BorderFactory.createEmptyBorder(5,10,5,10));
        return cb;
    }

    // PANEL GRADIENT
    static class GradientPanel extends JPanel {
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            GradientPaint gp = new GradientPaint(
                    0, 0, new Color(255, 220, 235),
                    0, getHeight(), Color.WHITE
            );
            g2.setPaint(gp);
            g2.fillRect(0, 0, getWidth(), getHeight());
        }
    }

    // PANEL MELENGKUNG
    static class RoundedPanel extends JPanel {
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setColor(Color.WHITE);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 40, 40);
        }
    }
}