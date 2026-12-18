import modul.LaundryDAO_Akhir;
import modul.Laundry_Akhir;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FormLaundry_Akhir extends JFrame {
    JLabel lblId = new JLabel("ID Transaksi");
    JLabel lblNama = new JLabel("Nama Pelanggan");
    JLabel lblHP = new JLabel("No HP");
    JLabel lblJenis = new JLabel("Jenis Laundry");
    JLabel lblBerat = new JLabel("Berat (Kg)");
    JLabel lblHarga = new JLabel("Harga / Kg");
    JLabel lblTotal = new JLabel("Total");

    JTextField txtId = new JTextField();
    JTextField txtNama = new JTextField();
    JTextField txtHP = new JTextField();
    JTextField txtJenis = new JTextField();
    JTextField txtBerat = new JTextField();
    JTextField txtHarga = new JTextField();
    JTextField txtTotal = new JTextField();

    JButton btnSimpan = new JButton("Simpan");
    JButton btnCari = new JButton("Cari");
    JButton btnUbah = new JButton("Ubah");
    JButton btnHapus = new JButton("Hapus");
    JButton btnBersih = new JButton("Bersih");
    JButton btnLihat = new JButton("Lihat Data");
    JButton btnKeluar = new JButton("Keluar");

    LaundryDAO_Akhir dao = new LaundryDAO_Akhir();

    public FormLaundry_Akhir() {
        setTitle("APLIKASI LAUNDRY");
        setSize(500, 450);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        lblId.setBounds(30, 20, 100, 25);     txtId.setBounds(150, 20, 120, 25);
        lblNama.setBounds(30, 60, 100, 25);   txtNama.setBounds(150, 60, 250, 25);
        lblHP.setBounds(30, 100, 100, 25);    txtHP.setBounds(150, 100, 180, 25);
        lblJenis.setBounds(30, 140, 100, 25); txtJenis.setBounds(150, 140, 180, 25);
        lblBerat.setBounds(30, 180, 100, 25); txtBerat.setBounds(150, 180, 100, 25);
        lblHarga.setBounds(30, 220, 100, 25); txtHarga.setBounds(150, 220, 100, 25);
        lblTotal.setBounds(30, 260, 100, 25); txtTotal.setBounds(150, 260, 150, 25);
        txtTotal.setEditable(false);

        btnSimpan.setBounds(30, 310, 100, 30);
        btnCari.setBounds(140, 310, 100, 30);
        btnUbah.setBounds(250, 310, 100, 30);
        btnHapus.setBounds(360, 310, 100, 30);
        btnBersih.setBounds(30, 355, 100, 30);
        btnLihat.setBounds(140, 355, 120, 30);
        btnKeluar.setBounds(270, 355, 100, 30);

        add(lblId); add(txtId);
        add(lblNama); add(txtNama);
        add(lblHP); add(txtHP);
        add(lblJenis); add(txtJenis);
        add(lblBerat); add(txtBerat);
        add(lblHarga); add(txtHarga);
        add(lblTotal); add(txtTotal);
        add(btnSimpan); add(btnCari); add(btnUbah); add(btnHapus);
        add(btnBersih); add(btnLihat); add(btnKeluar);

        btnSimpan.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { simpan(); }
        });
        btnCari.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { cari(); }
        });
        btnUbah.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { ubah(); }
        });
        btnHapus.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { hapus(); }
        });
        btnBersih.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { bersih(); }
        });
        btnLihat.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { new LihatLaundry_Akhir().setVisible(true); }
        });
        btnKeluar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { System.exit(0); }
        });
    }

    private void simpan() {
        try {
            Laundry_Akhir laundry = new Laundry_Akhir();
            laundry.setNamaPelanggan(txtNama.getText());
            laundry.setNoHP(txtHP.getText());
            laundry.setJenisLaundry(txtJenis.getText());
            laundry.setBerat(Double.parseDouble(txtBerat.getText()));
            laundry.setHargaPerKg(Double.parseDouble(txtHarga.getText()));
            dao.simpan(laundry);
            txtTotal.setText(String.valueOf(laundry.hitungTotal()));
            JOptionPane.showMessageDialog(this, "Data berhasil disimpan.");
            bersih();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Data gagal disimpan.");
        }
    }

    private void cari() {
        try {
            int id = Integer.parseInt(txtId.getText());
            Laundry_Akhir laundry = dao.cari(id);
            if (laundry != null) {
                txtNama.setText(laundry.getNamaPelanggan());
                txtHP.setText(laundry.getNoHP());
                txtJenis.setText(laundry.getJenisLaundry());
                txtBerat.setText(String.valueOf(laundry.getBerat()));
                txtHarga.setText(String.valueOf(laundry.getHargaPerKg()));
                txtTotal.setText(String.valueOf(laundry.hitungTotal()));
            } else {
                JOptionPane.showMessageDialog(this, "Data tidak ditemukan.");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Masukkan ID Transaksi.");
        }
    }

    private void ubah() {
        try {
            Laundry_Akhir laundry = new Laundry_Akhir();
            laundry.setIdTransaksi(Integer.parseInt(txtId.getText()));
            laundry.setNamaPelanggan(txtNama.getText());
            laundry.setNoHP(txtHP.getText());
            laundry.setJenisLaundry(txtJenis.getText());
            laundry.setBerat(Double.parseDouble(txtBerat.getText()));
            laundry.setHargaPerKg(Double.parseDouble(txtHarga.getText()));
            dao.ubah(laundry);
            JOptionPane.showMessageDialog(this, "Data berhasil diubah.");
            bersih();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Data gagal diubah.");
        }
    }

    private void hapus() {
        try {
            int id = Integer.parseInt(txtId.getText());
            int jawab = JOptionPane.showConfirmDialog(
                    this, "Yakin akan menghapus data?", "Konfirmasi",
                    JOptionPane.YES_NO_OPTION);
            if (jawab == JOptionPane.YES_OPTION) {
                dao.hapus(id);
                JOptionPane.showMessageDialog(this, "Data berhasil dihapus.");
                bersih();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Masukkan ID Transaksi.");
        }
    }

    private void bersih() {
        txtId.setText("");     txtNama.setText("");   txtHP.setText("");
        txtJenis.setText("");  txtBerat.setText("");  txtHarga.setText("");
        txtTotal.setText("");  txtNama.requestFocus();
    }
}