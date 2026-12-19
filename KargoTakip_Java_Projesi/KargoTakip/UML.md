# Kargo takip sistemi sınıf diyagramı

```mermaid
classDiagram
class Kullanici {
<<abstract>>
}
class Gonderici {
}
class Alici {
}
class KargoGorevlisi {
}
class Rol {
}
class Adres {
}
class Musteri {
}
class KargoBilgisi {
}
class KargoDurumu {
}
class KargoHareketi {
}
class Gonderi {
}
class KargoDeposu {
<<interface>>
}
class DosyaKargoDeposu {
}
class KargoServisi {
}
class GonderiMetni {
}
class KonsolUygulamasi {
}
class SwingUygulamasi {
}
class MusteriFormu {
}
class KargoTabloModeli {
}
class Dogrulama {
}
class Main {
}
Kullanici <|-- Gonderici
Kullanici <|-- Alici
Kullanici <|-- KargoGorevlisi
Kullanici --> Rol
Musteri "1" *-- "1" Adres
Gonderi "1" --> "2" Musteri : gonderici ve alici
Gonderi "1" *-- "1" KargoBilgisi
Gonderi "1" *-- "1..*" KargoHareketi
KargoHareketi --> KargoDurumu
KargoDeposu <|.. DosyaKargoDeposu
DosyaKargoDeposu "1" o-- "0..*" Gonderi
KargoServisi --> KargoDeposu
KargoServisi ..> Kullanici : yetki
KargoServisi ..> Gonderi
KonsolUygulamasi --> KargoServisi
SwingUygulamasi --> KargoServisi
SwingUygulamasi --> Kullanici
SwingUygulamasi *-- MusteriFormu
SwingUygulamasi *-- KargoTabloModeli
KargoTabloModeli --> Gonderi
MusteriFormu ..> Musteri
GonderiMetni ..> Gonderi
KonsolUygulamasi ..> GonderiMetni
SwingUygulamasi ..> GonderiMetni
Main ..> DosyaKargoDeposu
Main ..> KargoServisi
Main ..> KonsolUygulamasi
Main ..> SwingUygulamasi
Musteri ..> Dogrulama
Adres ..> Dogrulama
Kullanici ..> Dogrulama
KargoBilgisi ..> Dogrulama
KargoHareketi ..> Dogrulama
Gonderi ..> Dogrulama
KargoServisi ..> Dogrulama
JFrame <|-- SwingUygulamasi
JPanel <|-- MusteriFormu
AbstractTableModel <|-- KargoTabloModeli
```

Dolu elmas bileşimi, boş elmas toplama ilişkisini, üçgen kalıtımı veya arayüz uygulamasını, kesikli ok bağımlılığı gösterir. Gönderi değişmezdir; güncelleme yeni gönderi nesnesi üretir. Müşteri iki rolde referans edilir.
