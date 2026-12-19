package kargo;
public final class KargoGorevlisi extends Kullanici {
    public KargoGorevlisi(String ad) { super(ad); }
    @Override public Rol getRol() { return Rol.GOREVLI; }
    @Override public boolean kayitYetkisiVar() { return true; }
}