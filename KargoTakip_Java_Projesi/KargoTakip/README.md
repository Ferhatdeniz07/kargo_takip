# Java ile Kargo Takip ve Yönetim Sistemi

Eklenen NYP proje formundaki temel gereksinimleri karşılayan konsol uygulaması ve aynı iş kurallarını kullanan Swing arayüzü. Java 17 veya üstü yeterlidir. Framework, harici bağımlılık ve gerçek kargo şirketi bağlantısı yoktur. 21 üst düzey tür içerir; bunların 18'i sınıf, 2'si enum, 1'i arayüzdür. Swing içinde küçük bir işlevsel arayüz de bulunur.

## Windows üzerinde çalıştırma

1. ZIP dosyasını çıkar. Java 17 kurulu olsun.
2. Arayüz için `arayuz.bat`, zorunlu konsol sürümü için `konsol.bat` dosyasını aç.
3. Arayüzde kullanıcı adını yaz, Kargo görevlisi rolünü seç, Rolü uygula düğmesine bas.
4. Yeni gönderi sekmesinde gönderici, alıcı, içerik, ağırlık ve kabul şubesini doldur.
5. Oluşan takip numarasını sorgu ekranından kopyala. Gönderi yönetiminde bir satır seçip sonraki aşamaya geçir; konum ve açıklama gir.
6. Gönderici veya alıcı rolüne geçerek takip numarasını sorgula. Yönetim sekmeleri bu rollerde kapalıdır; servis de değişiklikleri reddeder.

Terminalden: `java -jar KargoTakip.jar` veya `java -jar KargoTakip.jar --console`.

## IntelliJ IDEA

ZIP'i çıkarıp KargoTakip klasörünü proje olarak aç. Project SDK olarak JDK 17 seç. `src` klasörüne sağ tık → Mark Directory as → Sources Root. `src/kargo/Main.java` içindeki main metodunu çalıştır. Konsol için Run Configuration → Program arguments alanına `--console` yaz. Working directory KargoTakip klasörü olsun. Paket adı `kargo`; klasör yapısını koru. Test klasörünü kullanacaksan Test Sources Root seç.

## Yeniden derleme

JDK gereklidir. Windows'ta `derle.bat` kaynak koddan JAR üretir. Linux/macOS:

```sh
mkdir -p out
javac -encoding UTF-8 -d out src/kargo/*.java
jar cfe KargoTakip.jar kargo.Main -C out .
java -jar KargoTakip.jar --console
```

## OOP prensipleri

- Kapsülleme: alanlar private; dışarıya getter veya işlem metotları sunulur. Geçmiş listesi değiştirilemez.
- Kalıtım: Gonderici, Alici, KargoGorevlisi, soyut Kullanici sınıfını genişletir.
- Çok biçimlilik: Kullanici referansında kayitYetkisiVar/getRol çağrısı gerçek alt sınıfın davranışını çalıştırır. KargoServisi somut dosya sınıfına değil KargoDeposu arayüzüne bağlıdır.
- Soyutlama: Kullanici ortak kullanıcı modelini, KargoDeposu saklama sözleşmesini tanımlar.
- Bileşim: gönderi kargo bilgisi ve hareket geçmişini, müşteri adres nesnesini içerir.
- Tek sorumluluk: ekranlar veri sunar, servis yetki ve iş kurallarını uygular, depo dosya işlemlerini yapar.

## Sınıfları öğrenme sırası

1. Dogrulama, Adres, Musteri: bilgi ve doğrulama.
2. Kullanici, Gonderici, Alici, KargoGorevlisi, Rol: kalıtım ve roller. Musteri iletişim kaydıdır; Kullanici uygulamadaki aktif rol nesnesidir.
3. KargoBilgisi, KargoDurumu, KargoHareketi, Gonderi: gönderi ve değişmez hareket geçmişi.
4. KargoDeposu, DosyaKargoDeposu: arayüz ve kalıcı dosya saklama.
5. KargoServisi: benzersiz takip, yetki kontrolü, sorgulama ve durum güncelleme.
6. GonderiMetni: konsol ve arayüzün ortak detay metni.
7. KonsolUygulamasi: metin menüsü ve veri girişi.
8. MusteriFormu, KargoTabloModeli, SwingUygulamasi: Swing alanları, tablo modeli ve ekran olayları.
9. Main: nesneleri birleştirir, seçilen uygulamayı başlatır.

## Saklama ve iş kuralları

Veriler çalışma klasöründeki `data/kargolar.dat` içinde saklanır. İki arayüz aynı dosyayı kullanır. Aynı klasörde tek uygulama örneği çalıştır: eşzamanlı süreçler için kilitleme yapılmamıştır. Dosya yazımı geçici dosya üzerinden yapılır; başarısız yazım bellekteki kaydı değiştirmez. Bozuk dosya otomatik silinmez. Dosyayı yedekledikten sonra elle taşıyarak temiz başlayabilirsin. Uygulamanın kendi veri dosyasını kullan; dışarıdan gelen dosyalar için bir import aracı değildir. Java serileştirme kullanıldığı için sınıf yapısını değiştirirken eski veri dosyalarını ayrıca ele almak gerekir.

Takip numarası KRG- öneki ve UUID içerir; eklemeden önce çakışma kontrolü yapılır. Ağırlık sıfırdan büyük ve en çok 1000 kg olmalı. Telefon karakter kontrolü bir numaranın gerçekten aktif olduğunu doğrulamaz. Durum sırası: kabul → transfer → varış şubesi → dağıtım → teslim. Aşama atlama, geri gitme ve teslim sonrası değişiklik engellenir. İade ve iptal kapsamda değildir.

## Yetki modelinin kapsamı

Gönderici ve alıcı yalnızca takip numarası üzerinden sorgular; görevli kayıt oluşturur, listeler ve günceller. Eğitim amaçlı rol seçimi vardır; şifreli giriş veya kimlik doğrulama yoktur. Takip numarasını bilen kişi gönderinin iletişim bilgilerini görür. Gerçek müşteri verileriyle kullanılacak bir üretim sistemi değildir.

## Doğrulama

Derleme başarılı. ProjeTesti; rol yetkileri, takip numarası ayrılığı, aşama sırası, geçmişin değişmezliği, kalıcı kaydın yeniden yüklenmesi, boş ad/geçersiz ağırlık, bulunamayan kayıt, bozuk dosyanın korunması ve Swing form/tablo bileşenlerini kontrol eder:

```sh
javac -encoding UTF-8 -cp out -d out test/kargo/ProjeTesti.java
java -Djava.awt.headless=true -cp out kargo.ProjeTesti
```

Swing penceresinin masaüstünde görsel incelemesi bu ortamda yapılamadı. İlk yerel çalıştırmada ekran boyutu, tablo seçimi ve modal formları kontrol et.

## Teslim

Kaynaklar `src/kargo`, test `test/kargo`, UML diyagramı `UML.md` (Mermaid) ve `UML.puml` (PlantUML) içindedir. UML'de Java standart kütüphanesi üst sınıfları da gösterilir. JAR hızlı çalıştırma içindir; kaynakları da teslim et. Grup üyesi ve görev dağılımı alanlarını gerçek katkılara göre kendiniz doldurun. Form, bu bilgilerin teslimden bir hafta önce belirtilen e-posta adresine gönderilmesini istiyor; bu paket e-posta göndermez.

Formda konsol uygulaması istenir; Swing ek arayüzdür. Formdaki ek puan şartı yapay zekâ kullanılmadan geliştirilen özgün özelliklere aittir. Bu hazırlanmış kodu o şartı karşılıyor diye sunmayın. Sunumdan önce tüm sınıfları ve ilişkileri açıklayabilecek düzeyde öğrenin.
