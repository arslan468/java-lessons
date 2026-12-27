public class Gorev1_YayinDemo {
    public static void main(String[] args) {

        // BU SAYFAYI İSTENEN ÇIKTIYA UYGUN ŞEKİLDE AI HAZIRLADI
        System.out.println("=== GOREV 1 : Yayin -> Kitap hiyerarsisi ===\n");

        Yayin y = new Yayin("KTU Of Teknoloji Bulteni", 2025);
        System.out.println("1) Ust sinif nesnesi (genel yayin):");
        System.out.println("   " + y.kunye());
        System.out.println("   odunc suresi -> " + y.oduncteGunSayisi() + " gun\n");

        Kitap k1 = new Kitap("Java How to Program", 2018, "Deitel & Deitel", 1024, "978-0134743356");
        Kitap k2 = new Kitap("Effective Java", 2018, "Joshua Bloch", 412, "978-0134685991");
        System.out.println("2) Alt sinif nesnesi (kitap):");
        System.out.println("   " + k1.kunye());
        System.out.println("   " + k2.kunye() + "\n");

        System.out.println("3) Miras alinan uyeler Kitap'ta YAZILMADI:");
        System.out.println("   k1.demirbasNo() -> " + k1.getDemirbasNo());
        System.out.println("   k1.getYil()     -> " + k1.getYil());
        System.out.println("   k1.oduncteMi()  -> " + k1.getOduncteMi() + "\n");

        System.out.println("4) Kitap'a ozgu uyeler:");
        System.out.println("   k1.kalinMi() -> " + k1.kalinMi() + " (" + k1.getSayfaSayisi() + " sayfa)");
        System.out.println("   k2.kalinMi() -> " + k2.kalinMi() + " (" + k2.getSayfaSayisi() + " sayfa)\n");

        System.out.println("5) Ezilen uzatma noktasinin etkisi:");
        System.out.println("   Genel yayin oduncu:");
        y.oduncVer("Elif Demir");
        System.out.println("   Kitap oduncu (21 gun, cunku odunctenGunSayisi ezildi):");
        k1.oduncVer("Elif Demir");
        System.out.println("   Ayni kitap ikinci kez:");
        k1.oduncVer("Elif Demir");
        System.out.println();

        System.out.println("6) Iade ve yeniden odunc:");
        k1.iadeAl();
        k1.iadeAl();
        k1.oduncVer("Mehmet Alp Arslan");

        Yayin[] raf = { y, k1, k2 };
    }
}
