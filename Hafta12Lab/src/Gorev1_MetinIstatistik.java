import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Gorev1_MetinIstatistik {
    static final Path yol = Path.of("veri", "metin.txt"); // yol değişkneine metin dosyasının adresini kaydediyoruz

    static void ornekVeriUret() throws IOException {
        Files.createDirectories(yol.getParent()); // veri adında bir klasör açıyo
        List<String> satirlar = List.of(
                "Nesne yonelimli programlama nesneleri temel alir",
                "Sinif bir kalip nesne ise o kalibin ornegidir",
                "",
                "Kapsulleme veriyi disaridan korur",
                "Kalitim ortak davranisi ust sinifta toplar",
                "Cok bicimlilik ayni cagriyi farkli govdelere yonlendirir",
                "Dosya islemleri veriyi program disinda kalici kilar");
        Files.write(yol, satirlar, StandardCharsets.UTF_8); // metin.txt adında bir dsoya oluşturup içine satıları ekler
    }

    public static void main(String[] args) throws IOException {
        ornekVeriUret();

        int satir = 0, kelime = 0, karakter = 0, bosSatir = 0;
        String enUzun = "";


        try (BufferedReader br = Files.newBufferedReader(yol, StandardCharsets.UTF_8)) { // okuma döngüsü ve hata ayıklama işini ypaar
            String s;
            while ((s = br.readLine()) != null) { // boş değilse şartı ile içeri giriyor
                satir++;
                karakter += s.length();

                if (s.isBlank()) {
                    bosSatir++;
                    continue;
                }

                kelime += s.trim().split("\\s+").length;

                if (s.length() > enUzun.length()) {
                    enUzun = s;
                }
            }
        } catch (IOException e) { // hata durumunda programın çökmesini engeller
            System.out.println("Dosya okunamadi: " + e.getMessage());
            return;
        }

        int doluSatir = satir - bosSatir;
        double ortalama = doluSatir > 0 ? (double) kelime / doluSatir : 0.0;

        System.out.println("Dosya :" + yol);
        System.out.println("Satir sayisi: " + satir);
        System.out.println("Bos satir sayisi: " + bosSatir);
        System.out.println("Kelime sayisi: " + kelime);
        System.out.println("Karakter sayis: " + karakter);
        System.out.printf("Satir basi kelime: %.1f", ortalama);
        System.out.println();
        System.out.println("En uzun satir (" + enUzun.length() + " karakter):");
        System.out.println("  " + enUzun);
    }
}