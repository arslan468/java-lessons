import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
public class comparator_delete {

    class Ogrenci {
        private final String ad;
        private final int puan;

        public Ogrenci(String ad, int puan) {
            this.ad = ad;
            this.puan = puan;
        }

        public String getAd() {
            return ad;
        }

        public int getPuan() {
            return puan;
        }

        @Override
        public String toString() {
            return ad + " " + puan;
        }
    }


    public void main(String[] args) {
        List<Ogrenci> l = new ArrayList<>(List.of( // List.of değiştirilemez liste oluşturur
                new Ogrenci("Can", 70),
                new Ogrenci("Ece", 90),
                new Ogrenci("Ali", 70)
        ));

        l.sort(Comparator.comparing(Ogrenci::getPuan));
        System.out.println(l); // [Can 70, Ali 70, Ece 90]      küçükten büyüğe

        l.sort(Comparator.comparing(Ogrenci::getPuan).reversed());
        System.out.println(l); // [Ece 90, Can 70, Ali 70]      büyükten küçüğe

        l.sort(Comparator.comparing(Ogrenci::getPuan).reversed()
                .thenComparing(Ogrenci::getAd));
        System.out.println(l); // [Ece 90, Ali 70, Can 70]      puan eşitse ada göre


        //p.remove() veri silerken kullanılır




    }






























}
