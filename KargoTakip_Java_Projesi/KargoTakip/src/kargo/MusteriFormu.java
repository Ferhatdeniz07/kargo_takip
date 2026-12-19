package kargo;
import javax.swing.*;
import java.awt.*;
public final class MusteriFormu extends JPanel {
    private final JTextField ad=new JTextField(), tel=new JTextField(), il=new JTextField(), ilce=new JTextField(), adres=new JTextField();
    public MusteriFormu(String baslik) {
        setLayout(new GridLayout(5,2,10,10)); setBorder(BorderFactory.createTitledBorder(baslik));
        String[] etiket={"Ad soyad","Telefon","İl","İlçe","Açık adres"}; JTextField[] alan={ad,tel,il,ilce,adres};
        for (int i=0;i<alan.length;i++) { add(new JLabel(etiket[i])); add(alan[i]); }
    }
    public Musteri oku() { return new Musteri(ad.getText(),tel.getText(),new Adres(il.getText(),ilce.getText(),adres.getText())); }
    public void temizle() { for (JTextField f:new JTextField[]{ad,tel,il,ilce,adres}) f.setText(""); }
}