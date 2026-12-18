import javax.swing.SwingUtilities;

public class Main_Akhir {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new FormLaundry_Akhir().setVisible(true);
            }
        });
    }
}