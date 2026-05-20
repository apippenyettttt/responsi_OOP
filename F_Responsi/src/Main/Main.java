//123240031 | Muhammad Afif P N | Plug IF-F


package Main;
import View.Karyawan.ViewData;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {
        try{
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        }catch(Exception e){
            System.err.println("Gagal memuat Look and Feel :" + e.getMessage());
        }
        
        SwingUtilities.invokeLater(()->{
        new ViewData().setVisible(true);});
     }
}