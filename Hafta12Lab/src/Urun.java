public class Urun {
    private int kod;
    private String ad;
    private int adet;
    private double fiyat;

    public Urun(int kod, String ad, int adet, double fiyat) {
        this.kod = kod;
        this.ad = ad;
        this.adet = adet;
        this.fiyat = fiyat;
    }

    // CSV satırını nesneye çeviren statik fabrika metodu
    public static Urun ayristir(String satir) {
        String[] p = satir.split(";");
        if (p.length != 4) {
            throw new IllegalArgumentException("4 alan bekleniyordu, " + p.length + " geldi");
        }
        int kod = Integer.parseInt(p[0].trim());
        String ad = p[1].trim();
        int adet = Integer.parseInt(p[2].trim());
        double fiyat = Double.parseDouble(p[3].trim());
        return new Urun(kod, ad, adet, fiyat);
    }

    // Nesneyi tekrar CSV satırına çevirir
    public String csvSatiri() {
        return kod + ";" + ad + ";" + adet + ";" + fiyat;
    }

    public double tutar() {
        return adet * fiyat;
    }

    public boolean kritikStok() {
        return adet < 10;
    }

    public int getKod() { return kod; }
    public String getAd() { return ad; }
    public int getAdet() { return adet; }
    public double getFiyat() { return fiyat; }
}