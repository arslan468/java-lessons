import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;

public class dosya_yazma {



    static void kaydet(String yol ) throws IOException{
        try(PrintWriter pw = new PrintWriter(new BufferedWriter( // yazıları biriktirip hızlandırır ve print ile kolaylaştırır
                new FileWriter(yol, StandardCharsets.UTF_8) // dosyaya bağlanır
        ))){
            pw.println("Alp");
            pw.printf("%s: %d%n", "Vize", 100);
        }
    }
}
