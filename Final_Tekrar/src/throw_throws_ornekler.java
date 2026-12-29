public class throw_throws_ornekler {

    static void dosyaKontrol(int a) throws Exception
    {
        if(a<0) throw new IllegalArgumentException("Dosya kapalı");
        System.out.println("Dosya açık");

    }

    static void main() throws Exception {
        dosyaKontrol(2);
    }


}
