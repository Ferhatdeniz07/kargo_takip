package kargo;
import java.nio.file.*;
public final class ProjeTesti {
    private static void kontrol(boolean b) { if (!b) throw new AssertionError(); }
    @FunctionalInterface interface Deneme { void yap() throws Exception; }
    private static void reddet(Deneme d, Class<? extends Exception> tur) throws Exception {
        try { d.yap(); } catch(Exception e) { if(tur.isInstance(e)) return; throw e; } throw new AssertionError("İşlem reddedilmeliydi");
    }
    public static void main(String[] args) throws Exception {
        Path dir=Files.createTempDirectory("kargo-test-"); Path file=dir.resolve("kargolar.dat");
        try {
            KargoServisi s=new KargoServisi(new DosyaKargoDeposu(file));
            Kullanici k=new KargoGorevlisi("Görevli"), g=new Gonderici("Gönderici"), a=new Alici("Alıcı");
            Musteri m=new Musteri("Ferhat","05551234567",new Adres("Mardin","Artuklu","Örnek adres"));
            KargoBilgisi b=new KargoBilgisi("Kitap",2);
            reddet(()->s.olustur(g,m,m,b,"Şube"),SecurityException.class);
            reddet(()->s.listele(a),SecurityException.class);
            Gonderi x=s.olustur(k,m,m,b,"Mardin"), y=s.olustur(k,m,m,b,"Mardin");
            kontrol(!x.getTakipNo().equals(y.getTakipNo()));
            kontrol(s.sorgula(x.getTakipNo().toLowerCase()).getHareketler().size()==1);
            reddet(()->s.guncelle(a,x.getTakipNo(),KargoDurumu.TRANSFERDE,"Malatya","Yolda"),SecurityException.class);
            reddet(()->s.guncelle(k,x.getTakipNo(),KargoDurumu.TESLIM_EDILDI,"Malatya","Teslim"),IllegalArgumentException.class);
            kontrol(s.sorgula(x.getTakipNo()).getDurum()==KargoDurumu.KABUL_EDILDI);
            for(KargoDurumu d:new KargoDurumu[]{KargoDurumu.TRANSFERDE,KargoDurumu.SUBEDE,KargoDurumu.DAGITIMDA,KargoDurumu.TESLIM_EDILDI}) s.guncelle(k,x.getTakipNo(),d,"Malatya","Aşama tamamlandı");
            reddet(()->s.guncelle(k,x.getTakipNo(),KargoDurumu.TRANSFERDE,"Malatya","Geri"),IllegalArgumentException.class);
            KargoServisi tekrar=new KargoServisi(new DosyaKargoDeposu(file));
            kontrol(tekrar.sorgula(x.getTakipNo()).getHareketler().size()==5);
            kontrol(tekrar.listele(k).size()==2);
            reddet(()->tekrar.sorgula("olmayan"),IllegalArgumentException.class);
            reddet(()->new KargoBilgisi("Kitap",Double.NaN),IllegalArgumentException.class);
            reddet(()->new Musteri("","05551234567",m.getAdres()),IllegalArgumentException.class);
            reddet(()->x.getHareketler().clear(),UnsupportedOperationException.class);
            Files.writeString(file,"bozuk veri"); reddet(()->new DosyaKargoDeposu(file),java.io.IOException.class);
            kontrol(Files.readString(file).equals("bozuk veri"));
            javax.swing.SwingUtilities.invokeAndWait(()->{
                kontrol(new MusteriFormu("Test").getComponentCount()==10);
                KargoTabloModeli t=new KargoTabloModeli();t.yenile(java.util.List.of(x));kontrol(t.getRowCount()==1);
            });
            System.out.println("BAŞARILI: yetkiler, benzersiz takip, durum sırası, değişmez geçmiş, dosya yeniden yükleme, doğrulama, bozuk dosya ve Swing bileşenleri.");
        } finally { Files.deleteIfExists(file); Files.deleteIfExists(dir); }
    }
}
