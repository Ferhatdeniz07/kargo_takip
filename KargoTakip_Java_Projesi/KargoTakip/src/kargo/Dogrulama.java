package kargo;
public final class Dogrulama {
    private Dogrulama() {}
    public static String metin(String s, String alan) {
        if (s == null || s.trim().isEmpty()) throw new IllegalArgumentException(alan + " boş bırakılamaz.");
        return s.trim();
    }
    public static String telefon(String s) {
        s = metin(s, "Telefon");
        if (!s.matches("[0-9+ ()-]{10,20}")) throw new IllegalArgumentException("Telefon 10–20 karakter olmalı; rakam, +, boşluk, parantez veya tire kullanın.");
        return s;
    }
}