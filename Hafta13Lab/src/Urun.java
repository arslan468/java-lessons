import java.util.Locale;
import java.util.Objects;

public class Urun implements Comparable<Urun> {
    private final String kod;
    private final String ad;
    private final String kategori;
    private final double fiyat;
    private final int adet;

    public Urun(String kod, String ad, String kategori, double fiyat, int adet) {
        this.kod = kod;
        this.ad = ad;
        this.kategori = kategori;
        this.fiyat = fiyat;
        this.adet = adet;
    }

    public String getKod()      { return kod; }
    public String getAd()       { return ad; }
    public String getKategori() { return kategori; }
    public double getFiyat()    { return fiyat; }
    public int getAdet()        { return adet; }

    public double getToplam() {
        return fiyat * adet;
    }

    @Override
    public int compareTo(Urun o) {
        return this.kod.compareTo(o.kod);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        return kod.equals(((Urun) o).kod);
    }

    @Override
    public int hashCode() {
        return Objects.hash(kod);
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%-4s  %-16s %-10s %8.2f x %2d = %9.2f",
                kod, ad, kategori, fiyat, adet, getToplam());
    }
}