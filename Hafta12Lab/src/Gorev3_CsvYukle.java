import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Gorev3_CsvYukle {
    static final Path KAYNAK_YOL = Path.of("veri", "urunler.csv");
    static final Path KRITIK_YOL = Path.of("veri", "kritik_stok.csv");

    // Başlık satırı ve 2 bozuk satır içeren örnek CSV'yi üretir
    static void ornekCsvUret() throws IOException {
        Files.createDirectories(KAYNAK_YOL.getParent());
        List<String> satirlar = List.of(
                "kod;ad;adet;fiyat",
                "1;Klavye;12;450.00",
                "2;Fare;30;275.50",
                "3;Monitor;5;5400.00",
                "4;BozukSatir;10",            // 5. satır: eksik alan (3 alan)
                "5;Kulaklik;18;899.90",
                "6;Webkamera;3;1250.00",
                "7;Kablo;abc;50.00"           // 8. satır: geçersiz sayı ("abc")
        );
        Files.write(KAYNAK_YOL, satirlar, StandardCharsets.UTF_8);
    }

    public static void main(String[] args) throws IOException {
        ornekCsvUret();

        List<String> satirlar = Files.readAllLines(KAYNAK_YOL, StandardCharsets.UTF_8);
        List<Urun> urunler = new ArrayList<>();
        List<String> hatalar = new ArrayList<>();

        for (int i = 0; i < satirlar.size(); i++) {
            String satir = satirlar.get(i).trim();
            if (i == 0 || satir.isEmpty()) continue; // Başlık ve boş satırları atla

            try {
                urunler.add(Urun.ayristir(satir));
            } catch (IllegalArgumentException e) {
                hatalar.add("  ! satir " + (i + 1) + ": " + e.getMessage());
            }
        }

        // 1) Yükleme özeti ve hatalar
        System.out.println("=== CSV Yukleme ===");
        System.out.println("Kaynak        : " + KAYNAK_YOL);
        System.out.println("Yuklenen      : " + urunler.size() + " urun");
        System.out.println("Atlanan satir : " + hatalar.size());
        for (String h : hatalar) {
            System.out.println(h);
        }

        // 2) Yüklenen ürünler, toplam değer ve kritik stokları ayırma
        System.out.println("\nYuklenen urunler:");
        double toplamDeger = 0;
        List<String> kritikSatirlar = new ArrayList<>();

        for (Urun u : urunler) {
            toplamDeger += u.tutar();
            String uyari = u.kritikStok() ? "  <-- kritik" : "";
            System.out.printf(Locale.US, "  %-3d %-12s %3d adet   %7.2f TL%s%n",
                    u.getKod(), u.getAd(), u.getAdet(), u.getFiyat(), uyari);

            if (u.kritikStok()) {
                kritikSatirlar.add(u.csvSatiri());
            }
        }

        // 3) Kritik stokları yeni dosyaya yazma
        Files.write(KRITIK_YOL, kritikSatirlar, StandardCharsets.UTF_8);

        System.out.printf(Locale.US, "%nStok toplam degeri: %.2f TL%n", toplamDeger);
        System.out.println("Kritik stok dosyasi: " + KRITIK_YOL + " (" + kritikSatirlar.size() + " satir)");
    }
}