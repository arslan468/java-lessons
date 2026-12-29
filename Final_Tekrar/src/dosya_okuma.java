import java.io.BufferedReader;
import java.io.FileReader;
import java.nio.charset.StandardCharsets;

public class dosya_okuma {

//    static int say(Reader r) throws IOException {
//        int adet = 0;
//        while (r.read() != -1) adet++;   // -1: veri bitti
//        return adet;
//    }


    // Neden iki ayrı tür var? Dosyada aslında yalnızca baytlar bulunur ve Türkçe harfler UTF-8'de birden fazla bayt tutar. Bir dosyaya Çay yazıp saydım:
    //
    //FileReader ile: 3 karakter
    //FileInputStream ile: 4 bayt, çünkü Ç iki bayt

//    try(BufferedReader br = new BufferedReader(
//            new FileReader("ogrenciler.txt", StandardCharsets.UTF_8)
//    )){
//        String satir;
//        while ((satir = br.readLine()) != null) {System.out.println(satir);} // bir satıır oku ve satir değişkenine kaydet daha sonra satır kalmadığında null döner ve while a girmez
//    }

// BufferedReader her şeyi yazı olarak verir. Sayı lazımsa kendin çevirirsin: Integer.parseInt(satir).
}
