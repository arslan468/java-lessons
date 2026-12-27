# Java Dersleri

Nesne Tabanlı Programlama dersi için yazdığım Java kodları: haftalık lab görevleri, konu tekrarları ve sınav hazırlığı örnekleri.

## İçerik

### Haftalık çalışmalar

| Klasör | Konu | Örnekler |
| --- | --- | --- |
| [`ornekler/Hafta03`](ornekler/Hafta03/src) | OOP ilkeleri: kapsülleme, kalıtım, soyutlama, çok biçimlilik | `Sekil` → `Daire`, `Kare`, `Ucgen`; `Kisi` → `Ogrenci`, `Personel`; `Sensor` |
| [`Hafta_04`](Hafta_04/src) | Sınıf tasarımı ve kapsülleme | `Urun`, `KanBasinci` |
| [`Hafta05`](Hafta05/src) | Yapıcılar, parametre doğrulama, sığ ve derin kopya | `Kitap`, `Personel` |
| [`Hafta07`](Hafta07/Gorev01_YayinDemo/src) | Kalıtım ve metot ezme | `Yayin` → `Kitap`, `Dergi` |
| [`Yayin_ornek_8Hafta`](Yayin_ornek_8Hafta/src) | Statik ve nesne blokları, kopya yapıcı, `AutoCloseable` | `Rapor`, `Yayin` |
| [`Hafta10Lab`](Hafta10Lab/src) | İstisna yönetimi | `Gorev1_GuvenliHesap` |
| [`Hafta13Lab`](Hafta13Lab/src) | Koleksiyonlar, `equals` ve `Comparable` | `Gorev1_StokYonetimi`, `Urun` |
| [`Hafta14Lab`](Hafta14Lab/src) | Singleton tasarım deseni ve `enum` | `Kayitci`, `Gorev1_Kayitci` |

### Tekrar ve sınav hazırlığı

| Klasör | Konu |
| --- | --- |
| [`ornek_calisma`](ornek_calisma/src) | Küçük sınıflarla karışık konu alıştırmaları |
| [`vize_calisma`](vize_calisma/src) | Vize için sınıf ve kalıtım örnekleri |
| [`vize_oncesi_tum_haftalar_tekrar`](vize_oncesi_tum_haftalar_tekrar/src) | Vize öncesi genel tekrar |
| [`Final_Tekrar`](Final_Tekrar/src) | Soyut sınıflar ve arayüzler (kargo gönderisi örneği) |

Ana dizindeki `.java` dosyaları ilk haftalardan kalan tek dosyalık örnekler: sınıf ve nesne, kapsülleme, yapıcılar, banka hesabı.

## Çalıştırma

**Gereken sürüm:** JDK 25 veya üzeri. Bazı dosyalar kısa `void main()` yazımını kullanıyor. Kodları JDK 27 ile derledim.

Depoyu indir:

```bash
git clone https://github.com/arslan468/java-lessons.git
cd java-lessons
```

Bir haftayı derleyip çalıştır:

```bash
javac -encoding UTF-8 -d out/Hafta14Lab Hafta14Lab/src/*.java
java -cp out/Hafta14Lab Gorev1_Kayitci
```

Başka bir hafta için klasör ve sınıf adını değiştirmen yeterli. Her klasörü IntelliJ IDEA'da ayrı bir proje olarak da açabilirsin.

## Notlar

- Aynı sınıf adı (`Kitap`, `Urun`, `Main` gibi) birçok klasörde geçiyor, bu yüzden klasörleri ayrı ayrı derle.
- Bunlar ders çalışırken yazılmış kodlar. `Hafta07`, `ornekler/untitled` ve `switch_case.java` şu an derlenmiyor.
