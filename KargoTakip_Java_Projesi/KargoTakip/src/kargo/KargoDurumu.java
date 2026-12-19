package kargo;
public enum KargoDurumu {
    KABUL_EDILDI("Kabul edildi"), TRANSFERDE("Transferde"), SUBEDE("Varış şubesinde"), DAGITIMDA("Dağıtımda"), TESLIM_EDILDI("Teslim edildi");
    private final String etiket;
    KargoDurumu(String etiket) { this.etiket=etiket; }
    public KargoDurumu sonraki() { return ordinal()+1<values().length ? values()[ordinal()+1] : null; }
    @Override public String toString() { return etiket; }
}