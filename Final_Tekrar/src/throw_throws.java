public class throw_throws {

    class YetersizBakiyeException extends Exception {
        private final double eksik;

        YetersizBakiyeException(double eksik) {
            super("Eksik tutar: " + eksik);      // getMessage() bunu döndürür
            this.eksik = eksik;
        }
        double getEksik() { return eksik; }
    }

    class Hesap {
        private double bakiye = 100;

        void cek(double tutar) throws YetersizBakiyeException {
            if (tutar <= 0)
                throw new IllegalArgumentException("Tutar pozitif olmali");
            if (tutar > bakiye)
                throw new YetersizBakiyeException(tutar - bakiye);
            bakiye -= tutar;
        }
    }


}
