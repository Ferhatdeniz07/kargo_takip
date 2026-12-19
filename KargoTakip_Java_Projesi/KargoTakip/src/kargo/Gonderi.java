package kargo;
import java.io.Serializable;
import java.util.*;
public final class Gonderi implements Serializable {
    private final String takipNo;
    private final Musteri gonderici, alici;
    private final KargoBilgisi bilgi;
    private final List<KargoHareketi> hareketler;
    public Gonderi(String takipNo, Musteri gonderici, Musteri alici, KargoBilgisi bilgi, KargoHareketi ilk) {
        this(takipNo,gonderici,alici,bilgi,List.of(ilk));
    }
    private Gonderi(String no, Musteri g, Musteri a, KargoBilgisi b, List<KargoHareketi> h) {
        takipNo=Dogrulama.metin(no,"Takip numarası"); gonderici=Objects.requireNonNull(g); alici=Objects.requireNonNull(a);
        bilgi=Objects.requireNonNull(b); hareketler=List.copyOf(h);
    }
    public String getTakipNo() { return takipNo; }
    public Musteri getGonderici() { return gonderici; }
    public Musteri getAlici() { return alici; }
    public KargoBilgisi getBilgi() { return bilgi; }
    public List<KargoHareketi> getHareketler() { return hareketler; }
    public KargoDurumu getDurum() { return hareketler.get(hareketler.size()-1).getDurum(); }
    public Gonderi ilerlet(KargoHareketi h) {
        if (getDurum().sonraki()!=h.getDurum()) throw new IllegalArgumentException("Durum sırası: kabul → transfer → şube → dağıtım → teslim. Teslim edilen kargo değiştirilemez.");
        List<KargoHareketi> yeni=new ArrayList<>(hareketler); yeni.add(h);
        return new Gonderi(takipNo,gonderici,alici,bilgi,yeni);
    }
}