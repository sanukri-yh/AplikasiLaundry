import modul.LaundryDAO_Akhir;
import modul.Laundry_Akhir;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class LihatLaundry_Akhir extends JFrame {
    JLabel lblJudul = new JLabel("DATA LAUNDRY");
    JTable tabel = new JTable();
    DefaultTableModel model;
    JScrollPane scroll = new JScrollPane(tabel);
    JButton btnRefresh = new JButton("Refresh");
    JButton btnKembali = new JButton("Kembali");

    LaundryDAO_Akhir dao = new LaundryDAO_Akhir();

    public LihatLaundry_Akhir() {
        setTitle("Lihat Data Laundry");
        setSize(750, 450);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        lblJudul.setBounds(300, 10, 150, 25);
        btnRefresh.setBounds(200, 350, 120, 30);
        btnKembali.setBounds(350, 350, 120, 30);
        scroll.setBounds(20, 50, 690, 280);

        add(lblJudul);
        add(scroll);
        add(btnRefresh);
        add(btnKembali);

        model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Nama Pelanggan");
        model.addColumn("No HP");
        model.addColumn("Jenis Laundry");
        model.addColumn("Berat");
        model.addColumn("Harga/Kg");
        model.addColumn("Total");
        tabel.setModel(model);
        tampilData();

        btnRefresh.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                tampilData();
            }
        });
        btnKembali.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
    }

    private void tampilData() {
        model.setRowCount(0);
        ArrayList<Laundry_Akhir> daftar = dao.tampilSemua();
        for (Laundry_Akhir laundry : daftar) {
            Object[] data = {laundry.getIdTransaksi(),
                laundry.getNamaPelanggan(), laundry.getNoHP(),
                laundry.getJenisLaundry(), laundry.getBerat(),
                laundry.getHargaPerKg(), laundry.hitungTotal()};
            model.addRow(data);
        }
    }
}