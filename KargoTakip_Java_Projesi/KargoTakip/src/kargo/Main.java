package kargo;
import java.nio.file.Path;
import javax.swing.*;
public final class Main {
    public static void main(String[] args) {
        boolean konsol=args.length>0 && args[0].equalsIgnoreCase("--console");
        try {
            KargoServisi servis=new KargoServisi(new DosyaKargoDeposu(Path.of("data","kargolar.dat")));
            if (konsol) new KonsolUygulamasi(servis).baslat();
            else SwingUtilities.invokeLater(()->{
                try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); new SwingUygulamasi(servis).setVisible(true); }
                catch (Exception e) { System.err.println("Arayüz açılamadı: "+e.getMessage()); }
            });
        } catch (Exception e) {
            System.err.println("Başlatılamadı: "+e.getMessage()+". Veri dosyasını yedekleyin; dosya otomatik sıfırlanmadı.");
            if (!konsol && !java.awt.GraphicsEnvironment.isHeadless()) JOptionPane.showMessageDialog(null,e.getMessage(),"Başlatma hatası",JOptionPane.ERROR_MESSAGE);
        }
    }
}