public class abstract_ornekler {
    interface Sms{default String bildir(){return "SMS";}
    default String duyuru(){return "ilan";}}
    interface Eposta{default String bildir(){return "E-posta";}}

    interface HizliSms extends Sms{
        @Override
        default String bildir()
        {
            return "Hizli SMS";
        }


        @Override
        default String duyuru(){return "override duyuru";}
    }

    class Kurye implements HizliSms, Sms{}

    class Musteri implements Sms,Eposta
    {
        @Override
        public String bildir()
        {
            return Sms.super.bildir() + " + " + Eposta.super.bildir();
        }
    }

    void main()
    {
        Kurye k = new Kurye();
        System.out.println(k.bildir() + "/" + k.duyuru()); // hizli sms çıktısı olucak
    }
}