package kargo;
import java.io.Serializable;
public final class KargoBilgisi implements Serializable {
    private final String icerik;
    private final double agirlik;
    public KargoBilgisi(String icerik, double agirlik) {
        this.icerik=Dogrulama.metin(icerik,"İçerik");
        if (!Double.isFinite(agirlik) || agirlik<=0 || agirlik>1000) throw new IllegalArgumentException("Ağırlık 0–1000 kg aralığında, sıfırdan büyük olmalı.");
        this.agirlik=agirlik;
    }
    public String getIcerik() { return icerik; }
    public double getAgirlik() { return agirlik; }
}