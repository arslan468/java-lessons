abstract class Icecek {
    public final void hazirla() {
        System.out.println("su kaynat");
        demle();
        if (sekerli()) System.out.println("seker at");
    }
    protected abstract void demle();
    protected boolean sekerli() { return true; }
}
class Cay extends Icecek {
    protected void demle() { System.out.println("cay demle"); }
}
class Kahve extends Icecek {
    protected void demle() { System.out.println("kahve pisir"); }
    protected boolean sekerli() { return false; }
}

class Urun implements Comparable<Urun> {
    final String ad; final int fiyat;
    Urun(String ad, int fiyat) { this.ad = ad; this.fiyat = fiyat; }
    public int compareTo(Urun o) { return Integer.compare(o.fiyat, this.fiyat); }
    public String toString() { return ad + fiyat; }
}
interface Indirim { double uygula(double t); }



void main ()
{
    Urun[] u = { new Urun("Kalem", 20), new Urun("Defter", 500), new Urun("Canta", 80) };
    Arrays.sort(u);
    System.out.println(Arrays.toString(u));
    Arrays.sort(u, (x, y) -> x.ad.compareTo(y.ad));
    System.out.println(Arrays.toString(u));
    Indirim i = t -> t * 0.5;
    System.out.println(i.uygula(u[0].fiyat));

}
