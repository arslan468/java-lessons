import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class factory_method {
    interface Bildirim { void gonder(String mesaj); }

    static class Sms implements Bildirim {
        public void gonder(String m) { System.out.println("SMS: " + m); }
    }
    static class Eposta implements Bildirim {
        public void gonder(String m) { System.out.println("E-posta: " + m); }
    }
    static class Push implements Bildirim {
        public void gonder(String m) { System.out.println("Push: " + m); }
    }

    static class BildirimFabrikasi {
        static Bildirim olustur(String tur) {
            switch (tur) {
                case "sms":    return new Sms();
                case "eposta": return new Eposta();
                default: throw new IllegalArgumentException("Bilinmeyen tur: " + tur);
            }
        }
    }

    static class switchOlmadanMapIle {
        static final Map<String, Supplier<Bildirim>> kayit = new HashMap<>();

        static {
            kayit.put("sms", Sms::new);       // () -> new Sms() ile aynı
            kayit.put("eposta", Eposta::new);
            kayit.put("push", Push::new);
        }

        static Bildirim olustur(String tur) {
            Supplier<Bildirim> uretici = kayit.get(tur);
            if (uretici == null) {
                throw new IllegalArgumentException("Bilinmeyen tur: " + tur);
            }
            return uretici.get();             // nesne tam bu anda üretilir
        }
    }

    public static void main(String[] args) {  // Java 25+ için static void main() da olur
        Bildirim b1 = BildirimFabrikasi.olustur("sms");
        b1.gonder("Sinav yarin");

        Bildirim b2 = switchOlmadanMapIle.olustur("push");
        b2.gonder("Yeni bildirim");
    }
}
