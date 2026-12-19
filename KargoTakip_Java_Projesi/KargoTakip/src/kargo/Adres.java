package kargo;
import java.io.Serializable;
public final class Adres implements Serializable {
    private final String il, ilce, detay;
    public Adres(String il, String ilce, String detay) {
        this.il=Dogrulama.metin(il,"İl"); this.ilce=Dogrulama.metin(ilce,"İlçe"); this.detay=Dogrulama.metin(detay,"Adres");
    }
    public String getIl() { return il; }
    public String getIlce() { return ilce; }
    public String getDetay() { return detay; }
    @Override public String toString() { return detay + ", " + ilce + "/" + il; }
}