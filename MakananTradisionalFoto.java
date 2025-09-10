import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.net.URL;

public class MakananTradisionalFoto extends JFrame {

    private JComboBox<String> menuCombo;
    private JTextField jumlahField;
    private JTextArea outputArea;
    private JButton pesanButton, clearButton;
    private JLabel imageLabel;

    public MakananTradisionalFoto() {
        setTitle("🍴 Pemesanan Makanan Tradisional");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel utama dengan background putih
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        mainPanel.setBackground(Color.WHITE);

        // Judul
        JLabel title = new JLabel("🍚 Aplikasi Pemesanan Makanan Tradisional", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(new Color(60, 60, 60));
        mainPanel.add(title, BorderLayout.NORTH);

        // Panel tengah
        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 15, 15));
        centerPanel.setBackground(Color.WHITE);

        // Panel kiri: input form
        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        formPanel.setBackground(new Color(245, 245, 245));
        formPanel.setBorder(BorderFactory.createTitledBorder("Form Pemesanan"));

        JLabel menuLabel = new JLabel("Pilih Menu:");
        menuCombo = new JComboBox<>(new String[]{
                "Pecel",
                "Nasi Jagung",
                "Nasi Kuning"
        });

        JLabel jumlahLabel = new JLabel("Jumlah Pesanan:");
        jumlahField = new JTextField();

        formPanel.add(menuLabel);
        formPanel.add(menuCombo);
        formPanel.add(jumlahLabel);
        formPanel.add(jumlahField);

        centerPanel.add(formPanel);

        // Panel kanan: gambar makanan
        JPanel imagePanel = new JPanel(new BorderLayout());
        imagePanel.setBackground(Color.WHITE);
        imageLabel = new JLabel("", JLabel.CENTER);
        imagePanel.add(imageLabel, BorderLayout.CENTER);
        updateImage("Pecel"); // default

        centerPanel.add(imagePanel);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // Panel bawah: tombol + output
        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));
        bottomPanel.setBackground(Color.WHITE);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBackground(Color.WHITE);

        pesanButton = new JButton("Pesan");
        pesanButton.setBackground(new Color(0, 153, 76));
        pesanButton.setForeground(Color.WHITE);
        pesanButton.setFont(new Font("Segoe UI", Font.BOLD, 15));
        pesanButton.setFocusPainted(false);

        clearButton = new JButton("Bersihkan");
        clearButton.setBackground(new Color(204, 0, 0));
        clearButton.setForeground(Color.WHITE);
        clearButton.setFont(new Font("Segoe UI", Font.BOLD, 15));
        clearButton.setFocusPainted(false);

        buttonPanel.add(pesanButton);
        buttonPanel.add(clearButton);

        outputArea = new JTextArea(7, 20);
        outputArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        outputArea.setEditable(false);
        outputArea.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        JScrollPane scrollPane = new JScrollPane(outputArea);

        bottomPanel.add(buttonPanel, BorderLayout.NORTH);
        bottomPanel.add(scrollPane, BorderLayout.CENTER);

        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // Event: ganti gambar saat pilih menu
        menuCombo.addActionListener(e -> {
            String selected = (String) menuCombo.getSelectedItem();
            updateImage(selected);
        });

        // Event tombol Pesan
        pesanButton.addActionListener(e -> hitungPesanan());

        // Event tombol Bersihkan
        clearButton.addActionListener(e -> {
            jumlahField.setText("");
            outputArea.setText("");
        });
    }

    private void updateImage(String menu) {
        try {
            String url = "";
            if (menu.equals("Pecel")) {
    url = "https://www.masakapahariini.com/wp-content/uploads/2021/10/Nasi-Pecel-Madiun.jpg";
} else if (menu.equals("Nasi Jagung")) {
    url = "https://giritirta-banjarnegara.desa.id/desa/upload/artikel/sedang_1726213144_600a4cbb6a713.jpg";
} else if (menu.equals("Nasi Kuning")) {
    url = "https://asset-2.tribunnews.com/tribunnews/foto/bank/images/nasi-kuning-telur-petai.jpg";
}
            ImageIcon icon = new ImageIcon(new URL(url));
            Image scaledImg = icon.getImage().getScaledInstance(250, 180, Image.SCALE_SMOOTH);
            imageLabel.setIcon(new ImageIcon(scaledImg));
        } catch (Exception e) {
            imageLabel.setText("Gambar tidak tersedia");
        }
    }

    private void hitungPesanan() {
        try {
            String menu = (String) menuCombo.getSelectedItem();
            int jumlah = Integer.parseInt(jumlahField.getText());
            int harga = 0;

            if (menu.equals("Pecel")) {
                harga = 12000;
            } else if (menu.equals("Nasi Jagung")) {
                harga = 10000;
            } else if (menu.equals("Nasi Kuning")) {
                harga = 15000;
            }

            int total = harga * jumlah;

            outputArea.setText("======= STRUK PEMESANAN =======\n");
            outputArea.append("Menu   : " + menu + "\n");
            outputArea.append("Jumlah : " + jumlah + "\n");
            outputArea.append("Total  : Rp " + total + "\n");
            outputArea.append("===============================\n");
            outputArea.append("Terima kasih sudah memesan 🙏");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Masukkan jumlah pesanan yang valid!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MakananTradisionalFoto().setVisible(true);
        });
    }
}
