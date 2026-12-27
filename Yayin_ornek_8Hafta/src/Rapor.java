public class Rapor implements AutoCloseable{
    private final int[] notlar;

   private Rapor (int[] notlar){
       this.notlar=notlar.clone();
       System.out.println("paramatreli yapıcı çalıştı");
   }

   public Rapor(Rapor kaynak)
   {
       this(kaynak.notlar);
   }

   public static Rapor notlardan(int ilk, int ikinci){
       return new Rapor(new int[]{ilk, ikinci});
   }

   public int ilkNot(){
       return notlar[0];
   }

   public void ilkNotuDegistir(int yeniNot){
       notlar[0] = yeniNot;
   }









    static {
        System.out.println("Sinif başlatıldı");
    }


    {
        System.out.println("Nesne bloğu çalıştı");
    }

    @Override
    public void close(){
        System.out.println("Kapatıldı close() çalıştı");
    }

}
