public class singleton_desen {


































    //Singleton bir sınıftan tek nesne oluşması
    static class Ayarlar{
        private static Ayarlar tek; // tek nesneyi buraya kaydetcez

        private String tema = "acik";
        private Ayarlar() {} //private yaptık dışardan new yaapmaz yasak

        public static Ayarlar getInstance()
        {
            if(tek==null) // nesneyi kaydeiceğimiz adres boş ise oluştur 1 kere giriş yapar buraya
            {
                tek = new Ayarlar();
                return tek;
            }
            return tek;
        }

        public String getTema() { return tema;}
        public void setTema(String t) {tema=t; }



    }


    static void main()
    {
        Ayarlar x = Ayarlar.getInstance();
        Ayarlar y = Ayarlar.getInstance();
        x.setTema("Koyu");
        System.out.println(y.getTema());
        System.out.println(x==y);
    }













}
