package kargo;
import java.io.IOException;
import java.util.*;
public final class KargoServisi {
    private final KargoDeposu depo;
    public KargoServisi(KargoDeposu depo) { this.depo=Objects.requireNonNull(depo); }
    private void yetki(Kullanici k) {
        if (k==null || !k.kayitYetkisiVar()) throw new SecurityException("Bu işlem yalnızca kargo görevlisine açıktır.");
    }
    public Gonderi olustur(Kullanici k, Musteri g, Musteri a, KargoBilgisi b, String konum) throws IOException {
        yetki(k); String no;
        do { no="KRG-"+UUID.randomUUID().toString().toUpperCase(Locale.ROOT); } while (depo.bul(no)!=null);
        Gonderi yeni=new Gonderi(no,g,a,b,new KargoHareketi(KargoDurumu.KABUL_EDILDI,konum,"Gönderi kabul edildi",k.getAd()));
        depo.kaydet(yeni); return yeni;
    }
    public Gonderi sorgula(String no) {
        Gonderi g=depo.bul(Dogrulama.metin(no,"Takip numarası").toUpperCase(Locale.ROOT));
        if (g==null) throw new IllegalArgumentException("Bu takip numarasıyla kargo bulunamadı."); return g;
    }
    public List<Gonderi> listele(Kullanici k) { yetki(k); return depo.hepsi(); }
    public Gonderi guncelle(Kullanici k, String no, KargoDurumu durum, String konum, String aciklama) throws IOException {
        yetki(k); Gonderi yeni=sorgula(no).ilerlet(new KargoHareketi(durum,konum,aciklama,k.getAd()));
        depo.kaydet(yeni); return yeni;
    }
}