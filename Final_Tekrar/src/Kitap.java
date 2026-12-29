public class Kitap implements Comparable<Kitap> {
    final String ad;
    final int sayfa;
    Kitap ( String ad, int sayfa)
    {
        this.ad=ad;
        this.sayfa=sayfa;
    }

    @Override
    public int compareTo(Kitap k)
    {
        return Integer.compare(this.sayfa,k.sayfa);
    }

    @Override
    public String toString()
    {
        return ad + " ( "+ sayfa + " )";
    }


}

void main()
{
    Kitap[] urun ={ new Kitap("zAdamı", 458), new Kitap("aPrens", 100), new Kitap("Hürriyet", 230)};

    Arrays.sort(urun);
    System.out.println(" Az dan çoka Sayfaya göre");
    for (Kitap k : urun)
    {
        System.out.println(k);
    }


//    Comparator<Kitap> adaGore = (a, b) -> a.ad.compareTo(b.ad);
//    Arrays.sort(urun, adaGore);     // Comparator: ada göre
//    System.out.println("Ada göre:");
//    for (Kitap k : urun) System.out.println(k);


    Comparator<Kitap> adaGore = (a,b) -> a.ad.compareToIgnoreCase(b.ad); // ıgnore case büyük küçük harf ayrımı olmadan baş harfe göre sıralmaya yarar
    Arrays.sort(urun, adaGore);
    System.out.println("Ada göre");
    for (Kitap k : urun) System.out.println(k);




}
