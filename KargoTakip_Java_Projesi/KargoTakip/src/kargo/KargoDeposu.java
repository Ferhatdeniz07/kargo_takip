package kargo;
import java.io.IOException;
import java.util.List;
public interface KargoDeposu {
    Gonderi bul(String no);
    List<Gonderi> hepsi();
    void kaydet(Gonderi gonderi) throws IOException;
}