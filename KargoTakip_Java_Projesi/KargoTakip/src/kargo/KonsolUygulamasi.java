package kargo;
import java.util.Scanner;
public final class KonsolUygulamasi {
    private final KargoServisi servis;
    private final Scanner in=new Scanner(System.in);
    public KonsolUygulamasi(KargoServisi servis) { this.servis=servis; }
    private String oku(String soru) { System.out.print(soru+": "); if (!in.hasNextLine()) throw new java.util.NoSuchElementException(); return in.nextLine(); }
    private Musteri musteri(String tur) {
        System.out.println("\n"+tur); String ad=oku("Ad soyad"), tel=oku("Telefon");
        return new Musteri(ad,tel,new Adres(oku("İl"),oku("İlçe"),oku("Açık adres")));
    }
    public void baslat() {
        System.out.println("KARGO TAKİP | Eğitim amaçlı rol seçimi; gerçek kimlik doğrulama yoktur.");
        while (in.hasNextLine()) {
            try {
                String rol=oku("1 Görevli / 2 Gönderici / 3 Alıcı / 0 Çıkış"); if (rol.equals("0")) return;
                if (!rol.matches("[123]")) throw new IllegalArgumentException("Geçersiz rol.");
                String ad=oku("Kullanıcı adı"); Kullanici k=rol.equals("1")?new KargoGorevlisi(ad):rol.equals("2")?new Gonderici(ad):new Alici(ad);
                while (true) {
                    String sec=oku(k.kayitYetkisiVar()?"1 Oluştur / 2 Sorgula / 3 Güncelle / 4 Listele / 0 Rol değiştir":"2 Sorgula / 0 Rol değiştir");
                    if (sec.equals("0")) break;
                    try {
                        switch(sec) {
                            case "1" -> {
                                if (!k.kayitYetkisiVar()) throw new SecurityException("Yetkisiz işlem.");
                                Musteri g=musteri("GÖNDERİCİ"), a=musteri("ALICI");
                                KargoBilgisi b=new KargoBilgisi(oku("İçerik"),Double.parseDouble(oku("Ağırlık kg").replace(',','.')));
                                System.out.println(GonderiMetni.yaz(servis.olustur(k,g,a,b,oku("Kabul şubesi"))));
                            }
                            case "2" -> System.out.println(GonderiMetni.yaz(servis.sorgula(oku("Takip numarası"))));
                            case "3" -> {
                                if (!k.kayitYetkisiVar()) throw new SecurityException("Yetkisiz işlem.");
                                Gonderi g=servis.sorgula(oku("Takip numarası")); KargoDurumu d=g.getDurum().sonraki();
                                if (d==null) throw new IllegalArgumentException("Kargo zaten teslim edildi.");
                                System.out.println("Yeni durum: "+d);
                                System.out.println(GonderiMetni.yaz(servis.guncelle(k,g.getTakipNo(),d,oku("Konum"),oku("Açıklama"))));
                            }
                            case "4" -> servis.listele(k).forEach(g->System.out.println(g.getTakipNo()+" | "+g.getDurum()+" | "+g.getAlici().getAd()));
                            default -> System.out.println("Geçersiz seçim.");
                        }
                    } catch (java.io.IOException | IllegalArgumentException | SecurityException e) { System.out.println("HATA: "+e.getMessage()); }
                }
            } catch (java.util.NoSuchElementException e) { return; }
              catch (IllegalArgumentException e) { System.out.println("HATA: "+e.getMessage()); }
        }
    }
}