package modul;

import java.util.ArrayList;

public interface CRUDLaundry_Akhir {
    public void simpan(Laundry_Akhir laundry);
    public void ubah(Laundry_Akhir laundry);
    public void hapus(int idTransaksi);
    public Laundry_Akhir cari(int idTransaksi);
    public ArrayList<Laundry_Akhir> tampilSemua();
}