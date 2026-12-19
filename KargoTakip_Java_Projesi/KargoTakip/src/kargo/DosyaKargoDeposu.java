package kargo;
import java.io.*;
import java.nio.file.*;
import java.util.*;
public final class DosyaKargoDeposu implements KargoDeposu {
    private final Path dosya;
    private Map<String,Gonderi> kayitlar=new LinkedHashMap<>();
    public DosyaKargoDeposu(Path dosya) throws IOException {
        this.dosya=dosya.toAbsolutePath();
        if (Files.exists(this.dosya)) {
            try (ObjectInputStream in=new ObjectInputStream(Files.newInputStream(this.dosya))) {
                in.setObjectInputFilter(ObjectInputFilter.Config.createFilter("maxdepth=30;maxrefs=100000;maxbytes=20000000;kargo.*;java.base/*;!*"));
                Object raw=in.readObject();
                if (!(raw instanceof Map<?,?> map)) throw new IOException("Geçersiz veri dosyası.");
                for (var e:map.entrySet()) {
                    if (!(e.getKey() instanceof String key) || !(e.getValue() instanceof Gonderi g) || !key.equals(g.getTakipNo())) throw new IOException("Geçersiz kayıt.");
                    kayitlar.put(key,g);
                }
            } catch (ClassNotFoundException | RuntimeException e) { throw new IOException("Veri dosyası okunamadı.",e); }
        }
    }
    public Gonderi bul(String no) { return kayitlar.get(no); }
    public List<Gonderi> hepsi() { return List.copyOf(kayitlar.values()); }
    public synchronized void kaydet(Gonderi g) throws IOException {
        Map<String,Gonderi> yeni=new LinkedHashMap<>(kayitlar); yeni.put(g.getTakipNo(),g);
        Files.createDirectories(dosya.getParent());
        Path tmp=Files.createTempFile(dosya.getParent(),"kargo-",".tmp");
        try {
            try (ObjectOutputStream out=new ObjectOutputStream(Files.newOutputStream(tmp))) { out.writeObject(yeni); }
            try { Files.move(tmp,dosya,StandardCopyOption.REPLACE_EXISTING,StandardCopyOption.ATOMIC_MOVE); }
            catch (AtomicMoveNotSupportedException e) { Files.move(tmp,dosya,StandardCopyOption.REPLACE_EXISTING); }
            kayitlar=yeni;
        } finally { Files.deleteIfExists(tmp); }
    }
}