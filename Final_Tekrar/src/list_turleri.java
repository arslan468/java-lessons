import java.util.ArrayList;
import java.util.List;

public class list_turleri {

    static void tekrar() {
        List<String> l = new ArrayList<>();
        l.add("Alp");
        l.add("Can");
        l.add(1, "Ece");       // araya girer: [Ali, Ece, Can]
        System.out.println(l);
        l.set(0, "Elif");      // değiştirir:  [Elif, Ece, Can]
        l.remove("Can");       // siler:       [Elif, Ece]
        System.out.println(l);
    }

    static void tekrarDetay() {
        List<String> l = new ArrayList<>();
        l.add("Ali");
        l.add("Can");
        l.add(1, "Ece");                        // araya girer: [Ali, Ece, Can]

        // Boyu (d.length yerine)
        System.out.println("Boyut: " + l.size());

        // Okuma (d[0] yerine)
        System.out.println("İlk eleman: " + l.get(0));

        // Değiştirme (d[0] = "Elif" yerine)
        String eski = l.set(0, "Elif");         // [Elif, Ece, Can]
        System.out.println("Değişen: " + eski + " -> " + l.get(0));

        // Arama (döngü yerine)
        System.out.println("Ece var mı: " + l.contains("Ece"));

        l.remove("Can");                        // siler: [Elif, Ece]
        System.out.println("Son hâl: " + l);
        System.out.println("Son boyut: " + l.size());
    }


    //farklı veri tipi girersek ne olur?
    static void liste_hatali()
    {
        List ham = new ArrayList();
        ham.add("Ali");
        ham.add(42);                       // itiraz yok
        String s = (String) ham.get(1);    // çalışırken ClassCastException
    }

    //doğrusu nasıldır
    static void liste_uygun_yazimi()
    {
        List<String> l = new ArrayList<>();
        //l.add(58); // burası derlenmicek hata verir
        String s = l.get(0); // dönüşüm yazmaya gerek kalmıyor
        //artık hata program çalıştıktan sonra değil derlenmeden önce çıkar
    }

    // kendi jenerik sınıfımız
    class Kutu<T> { // t yerine daha sonra bir şey gelebilir string veya Integer olabilir  int olmaz Integer olmak zorunda
        private T icerik; //Integer karşılaştırma yaparken == kullanma equals kullan
        void koy(T x) { icerik = x; }
        T al() { return icerik; }
        Integer x = 100,  y = 100;     // x == y  -> true
        Integer p = 1000, q = 1000;    // p == q  -> false
        // Integer varsayılan değeri null olur
    }



    void main() {
        tekrar();
        tekrarDetay();
    }
}
