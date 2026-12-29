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
        return Integer.compare(this.sayfa, k.sayfa);
    }

    @Override
    public String toString()
    {
        return ad + " ( "+ sayfa + " )";
    }

}

void main()
{
    Kitap[] urun ={ new Kitap("Dağ Adamı", 458), new Kitap("Küçük Prens", 100), new Kitap("Hürriyet", 230)};
    for (urun : u)
}
