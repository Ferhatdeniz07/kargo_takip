package kargo;
import java.time.format.DateTimeFormatter;
public final class GonderiMetni {
    private GonderiMetni() {}
    public static String yaz(Gonderi g) {
        StringBuilder s=new StringBuilder("TAKİP NUMARASI: "+g.getTakipNo()+"\nDURUM: "+g.getDurum()+"\n\n");
        s.append("Gönderici: ").append(g.getGonderici().getAd()).append(" | ").append(g.getGonderici().getTelefon()).append("\n").append(g.getGonderici().getAdres());
        s.append("\n\nAlıcı: ").append(g.getAlici().getAd()).append(" | ").append(g.getAlici().getTelefon()).append("\n").append(g.getAlici().getAdres());
        s.append("\n\nİçerik: ").append(g.getBilgi().getIcerik()).append("\nAğırlık: ").append(g.getBilgi().getAgirlik()).append(" kg\n\nHAREKET GEÇMİŞİ\n");
        for (KargoHareketi h:g.getHareketler()) s.append(h.getZaman().format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss"))).append(" | ").append(h.getDurum()).append(" | ").append(h.getKonum()).append("\n").append(h.getAciklama()).append(" — Görevli: ").append(h.getGorevli()).append("\n\n");
        return s.toString();
    }
}