public class strategy_solid_overloading {


































    interface Indirim { double uygula(double tutar); }     // strateji

    static class OgrenciIndirimi implements Indirim {
        public double uygula(double t) { return t * 0.8; }
    }

    static class Sepet {                                          // bağlam
        private final double tutar;
        private Indirim indirim = t -> t;                  // başta indirim yok
        Sepet(double tutar) { this.tutar = tutar; }
        void setIndirim(Indirim i) { indirim = i; }
        double toplam() { return indirim.uygula(tutar); }
    }

    static void main()
    {
        Sepet s = new Sepet(200);
        System.out.println(s.toplam());                                    // 200.0
        s.setIndirim(new OgrenciIndirimi());
        System.out.println(s.toplam());                                    // 160.0
        s.setIndirim(t -> t - 50);               // lambda ile
        System.out.println(s.toplam());                              // 150.0
    }

}
