package kargo;
public final class Gonderici extends Kullanici {
    public Gonderici(String ad) { super(ad); }
    @Override public Rol getRol() { return Rol.GONDERICI; }
    @Override public boolean kayitYetkisiVar() { return false; }
}