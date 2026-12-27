
import java.util.ArrayList; // array list boyutu kendiliğinde büyüyor biz veri ekledikçe
import java.util.List;

// bizim yapmak istediğimiz şey her seferinde yeni bir nesen oluşmasın biz bir kere nesne oluşturalım dışarıya new kullanımını kapatalım oluşturduğumuz tek kayıt üzerine yazılsın

// programdaki tek kayt defterimiz
public class Kayitci {

    // enum alabilceği değerleri baştan belirliyoruz
    enum Seviye {
        DEBUG,// ÖNEMSİZ BİR SIKINTI
        BILGI,//NORMAL BİLGİ
        UYARI,// DİKKAT EDİLMELİ
        HATA//ÖNEMLİ BİR HATA VAR
        // BURADA VERDİĞİMİZ SIRA ÖNEMLİ SIRAYA GÖRE ÇALIŞIR
    }

    // sınıfa ait bir kerelik static alan
    private static int yapiciSayisi= 0;// yapıcının kaç kez çalıştığını sayıyıoruz tek nesne de kaç kayıt olduğuna bakıyoruz
    private static Kayitci tekOrnek=null; // bir kerelik oluşturlcak yapıcının adresini tutucaz başlangıçta boş durumda

    private final List<String> kayitlar = new ArrayList<>(); // bu değişkenin başka bir listeye çevrilmesini engeller
    private Seviye esik = Seviye.BILGI;          // başlangıçta bilgi yazar debug atlanır

    // yapıcı kısmı
    private Kayitci () // burayı private yaptık çünkü dışardan new yapılmasını istemiyoruz
    {
        yapiciSayisi++;
        System.out.println("Kayitci yapıcısı çalıştı çağrı no : " + yapiciSayisi); // ekranda nesne doğduğunda görebilmek için
        
    }

    public static Kayitci getir(){          // dışardan erişim noktası
        if(tekOrnek== null){
            tekOrnek = new Kayitci();
        }
        return tekOrnek;
    }

    public static int getYapiciSayisi(){
        return yapiciSayisi;                     // dışarıya private olan veriyi okunması için gönderir değişiklik yapılamaz
    }

    public void setEsik(Seviye s){
        this.esik = s;
    }


    // buradaki s kaydın önem sırasını belirtir ileti ise mesajı tutar
    public void yaz(Seviye s, String ileti){
        if(s.ordinal() < esik.ordinal()){ // sıra numarası eşikten küçükse yeterince önemli değildir önemini kontrol ederiz
         return;
        }
        String  satir = String.format("[%-5s] %s", s, ileti); //
        kayitlar.add(satir);
        System.out.println("        " + satir);


    }

    // Hepsi yaz() metodunu çağırır. Böylece süzme kuralı tek yerde durur; kural değişirse yalnızca yaz() değişir.
    public void debug(String m) { yaz(Seviye.DEBUG, m); } // daha kolay kullanabilmek için yapıyoruz
    public void bilgi(String m) { yaz(Seviye.BILGI, m); }
    public void uyari(String m) { yaz(Seviye.UYARI, m); }
    public void hata(String m)  { yaz(Seviye.HATA, m); }

    //okuma
    public List<String> getKayitlar(){
        return List.copyOf(kayitlar); // kayitların kopyasını  yazdırır

    }

    public int getKayitSayisi(){
        return kayitlar.size(); // listedeki eleman sayısından kaç kayıt olduğunu bulur.
    }
}