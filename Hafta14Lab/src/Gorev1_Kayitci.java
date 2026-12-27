public class Gorev1_Kayitci {

    private static void veritabaniKatmani(){
        Kayitci.getir().bilgi("Veritabanı bağlantsı açıldı"); // nesneyi bu çağrıda oluşturuyoruz ve bundan sonra üzerine yazıyoruz
    }

    private static void servisKatmani(){
        Kayitci k = Kayitci.getir();
        k.debug("servis katmani basladi");
        k.bilgi("ogrenci listesi sorgulandi");   // debug yazılmaz çünkü bilginin önem seviyesi daha yüksek
        k.uyari("sorgu 1200 ms surdu");  // bilgi yazılmaz uyarı yazılsır çünkü önemi daha yüksetir
    }

    private static void raporKatmani(){
        Kayitci.getir().hata("sablon dosyası bulunamadı ");
    }

    public static void main(String[] args) {
        // çıktı kısımı beklenen çıktıya uygun olması için yapay zekaya yazdırdım

        System.out.println("=== Gorev 1: Singleton Kayitci ===");
        System.out.println("Yapici sayisi (baslangic) = " + Kayitci.getYapiciSayisi()); // 0: henüz kimse getir() demedi, nesne yok.

        System.out.println("\n--- Uc ayri katman ayni kayitciyi kullaniyor ---"); // \n: önce bir boş satır bırak.
        veritabaniKatmani(); // Nesne kurulur + 1 kayıt (toplam 1)
        servisKatmani();     // debug atlanır + 2 kayıt (toplam 3)
        raporKatmani();      // 1 kayıt (toplam 4)

        // ---------- ÖLÇÜM 1: Yapıcı gerçekten bir kez mi çalıştı? ----------
        System.out.println("\n=== Olcum 1: yapici kac kez calisti? ==="); // Ölçüm başlığı.
        System.out.println("Yapici sayisi = " + Kayitci.getYapiciSayisi() + "  (beklenen 1)"); // Üç katman kullandı ama sonuç 1.

        // ---------- ÖLÇÜM 2: İki değişken aynı nesneyi mi gösteriyor? ----------
        Kayitci a = Kayitci.getir(); // a, tek nesnenin adresini alır. (main'in başında alsaydık nesne erken doğar, çıktı föye uymazdı.)
        Kayitci b = Kayitci.getir(); // b de AYNI adresi alır. İki değişken var ama nesne bir tane.
        System.out.println("\n=== Olcum 2: referans kimligi ==="); // Ölçüm başlığı.
        System.out.println("a == b -> " + (a == b)); // == adresleri karşılaştırır. Parantez şart: yoksa önce metin birleştirilir.

        // ---------- ÖLÇÜM 3: Liste paylaşılıyor mu? ----------
        boolean debugVar = false;               // Varsayım: listede DEBUG kaydı yok.
        for (String s : a.getKayitlar()) {      // Kayıtları tek tek gez; her turda s sıradaki kayıttır.
            if (s.startsWith("[DEBUG]")) {      // Kayıt "[DEBUG]" ile mi başlıyor?
                debugVar = true;                // Bulduk: varsayım yanlışmış.
            }                                   // if sonu
        }                                       // for sonu
        System.out.println("\n=== Olcum 3: paylasilan liste ===");        // Ölçüm başlığı.
        System.out.println("a kayit sayisi = " + a.getKayitSayisi());     // 4
        System.out.println("b kayit sayisi = " + b.getKayitSayisi());     // Yine 4: aynı nesne, dolayısıyla aynı liste.
        System.out.println("DEBUG kaydi var mi -> " + debugVar);          // false: süzme çalışıyor, debug listeye hiç girmedi.

        // ---------- SON KANIT: a'dan değiştir, b'den gör ----------
        System.out.println("\n=== Esik DEBUG'a cekildi ==="); // Bölüm başlığı.
        a.setEsik(Kayitci.Seviye.DEBUG);           // Eşiği a üzerinden 0'a indir. Seviye, Kayitci'nin içinde olduğu için Kayitci.Seviye yazılır.
        b.debug("artik debug kaydi da gorunuyor"); // b üzerinden yaz: 0 < 0 yanlış -> atlanmaz. Demek ki b, a'nın değişikliğini görüyor.

        System.out.println("\nBirikmis kayitlar:"); // Liste başlığı.
        for (String s : a.getKayitlar()) {          // Bütün kayıtları sırayla gez.
            System.out.println("  " + s);           // Her kaydı bir satıra yaz.
        }                                           // for sonu
        System.out.println("Toplam kayit = " + a.getKayitSayisi()); // 5 = önceki 4 + yeni debug kaydı.
    } // main sonu
}