package kargo;
import java.io.Serializable;
public abstract class Kullanici implements Serializable {
    private final String ad;
    protected Kullanici(String ad) { this.ad = Dogrulama.metin(ad, "Ad"); }
    public String getAd() { return ad; }
    public abstract Rol getRol();
    public abstract boolean kayitYetkisiVar();
}