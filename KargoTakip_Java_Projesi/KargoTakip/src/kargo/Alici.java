package kargo;
public final class Alici extends Kullanici {
    public Alici(String ad) { super(ad); }
    @Override public Rol getRol() { return Rol.ALICI; }
    @Override public boolean kayitYetkisiVar() { return false; }
}