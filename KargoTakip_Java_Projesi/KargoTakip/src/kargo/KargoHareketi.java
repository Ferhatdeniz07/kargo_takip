package kargo;
import java.io.Serializable;
import java.time.LocalDateTime;
public final class KargoHareketi implements Serializable {
    private final LocalDateTime zaman=LocalDateTime.now();
    private final KargoDurumu durum;
    private final String konum, aciklama, gorevli;
    public KargoHareketi(KargoDurumu durum, String konum, String aciklama, String gorevli) {
        this.durum=java.util.Objects.requireNonNull(durum); this.konum=Dogrulama.metin(konum,"Konum");
        this.aciklama=Dogrulama.metin(aciklama,"Açıklama"); this.gorevli=Dogrulama.metin(gorevli,"Görevli");
    }
    public LocalDateTime getZaman() { return zaman; }
    public KargoDurumu getDurum() { return durum; }
    public String getKonum() { return konum; }
    public String getAciklama() { return aciklama; }
    public String getGorevli() { return gorevli; }
}