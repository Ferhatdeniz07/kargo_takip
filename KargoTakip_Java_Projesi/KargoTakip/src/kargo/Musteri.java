package kargo;
import java.io.Serializable;
public final class Musteri implements Serializable {
    private final String ad, telefon;
    private final Adres adres;
    public Musteri(String ad, String telefon, Adres adres) {
        this.ad=Dogrulama.metin(ad,"Ad soyad"); this.telefon=Dogrulama.telefon(telefon);
        this.adres=java.util.Objects.requireNonNull(adres);
    }
    public String getAd() { return ad; }
    public String getTelefon() { return telefon; }
    public Adres getAdres() { return adres; }
}