import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Gorev1_StokYonetimi {
    private final List<Urun> urunler = new ArrayList<>();

    public boolean ekle(Urun u) {
        if (urunler.contains(u)) {
            System.out.println("  ! " + u.getKod() + " zaten kayitli, eklenmedi");
            return false;
        }
        urunler.add(u);
        System.out.println("  + eklendi: " + u.getKod());
        return true;
    }

    public Urun bul(String kod) {
        for (Urun u : urunler) {
            if (u.getKod().equals(kod)) {
                return u;
            }
        }
        return null;
    }

    public boolean guncelle(String kod, Urun yeni) {
        if (!yeni.getKod().equals(kod)) {
            return false;
        }
        int i = urunler.indexOf(yeni);   // equals yalnizca koda bakar
        if (i == -1) {
            return false;
        }
        urunler.set(i, yeni);
        return true;
    }

    public boolean sil(String kod) {
        return urunler.removeIf(u -> u.getKod().equals(kod));
    }

    public int stoktaBitenleriTemizle() {
        int once = urunler.size();
        urunler.removeIf(u -> u.getAdet() == 0);
        return once - urunler.size();
    }

    public double toplamDeger() {
        double toplam = 0;
        for (Urun u : urunler) {
            toplam += u.getToplam();
        }
        return toplam;
    }

    public void listele(String baslik) {
        System.out.println("\n" + baslik + "  (kayit sayisi = " + urunler.size() + ")");
        for (int i = 0; i < urunler.size(); i++) {
            System.out.printf("%5d. %s%n", i + 1, urunler.get(i));
        }
    }

    public static void main(String[] args) {
        Gorev1_StokYonetimi stok = new Gorev1_StokYonetimi();
//Burayı ai a yazdırdım
        System.out.println("=== 1. Ekleme (boyut onceden verilmedi) ===");
        stok.ekle(new Urun("K101", "Klavye", "Cevre", 450.00, 12));
        stok.ekle(new Urun("M204", "Mouse", "Cevre", 275.50, 30));
        stok.ekle(new Urun("E330", "Ekran 24", "Goruntu", 3890.00, 4));
        stok.ekle(new Urun("H145", "Kulaklik", "Ses", 690.75, 0));
        stok.ekle(new Urun("K101", "Klavye Pro", "Cevre", 999.00, 5));
        stok.listele("Stok listesi:");

        System.out.println("\n=== 2. Arama ===");
        System.out.println("  bul(\"M204\") -> " + stok.bul("M204"));
        System.out.println("  bul(\"YOK1\") -> " + stok.bul("YOK1"));

        System.out.println("\n=== 3. Guncelleme ===");
        boolean guncellendi = stok.guncelle("K101",
                new Urun("K101", "Klavye", "Cevre", 480.00, 20));
        System.out.println("  guncelle(\"K101\") -> " + guncellendi);
        System.out.println("  yeni kayit: " + stok.bul("K101"));

        System.out.println("\n=== 4. Silme ===");
        System.out.println("  sil(\"M204\") -> " + stok.sil("M204"));
        System.out.println("  sil(\"M204\") -> " + stok.sil("M204"));

        System.out.println("\n=== 5. Stogu bitenleri temizleme ===");
        System.out.println("  silinen kayit sayisi = " + stok.stoktaBitenleriTemizle());
        stok.listele("Son durum:");
        System.out.printf(Locale.US, "%nToplam stok degeri = %.2f%n", stok.toplamDeger());
    }
}
// Kontrol Soruları
//1. add(e) metodu bu sorunu çözer mevcut dizinin 1.5 katı büyüklüğünde yeni dizi oluşturur.
//büyüklüğü manuel olarak bir değişkende tutabiliriz size metodu ile her ekleme ve silme de diziyi günceller
//--
//2.removelf true dönmesi listenin değiştiğini belirtir false ise değişiklik olmadığını ilk seferde true döner çünkü silme işlemi gerçekleşir ve değişiklik olur
//3.indisli olsaydı örneğin 10 elemanlı bir dizide 5. eleman silindiğinde elemanın sağında kalan değerler birer sola kayarlar ve 5. eleman kontrol edildiği için i++ ile bir sonraki adıma geçildiğinde 6. değeri kontrol etmeden atlamış olur