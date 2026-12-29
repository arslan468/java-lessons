public class try_catch_finally {
    public int bol(int a, int b)
    {
        try{
            System.out.println("try");
            return a/b;
        }catch (ArithmeticException e)
        {
            System.out.println("catch hata oldu");
            return 0;
        }
        finally {
            System.out.println("finally burası her türlü çalışır hata olsa da olmasa da");
        }

    }


    public int sirali(double a,double b)
    {
        try {
            int x = Integer.parseInt(a);
            System.out.println("sayi: " + x);
            System.out.println(x / b);
        } catch (NumberFormatException e) {     // özel  İki hataya aynı cevabı vereceksen tek blok yeter: catch (ArithmeticException | NullPointerException e)
            System.out.println("sayi degil");
        } catch (RuntimeException e) {          // genel
            System.out.println("baska hata");
        }
        System.out.println("bitti");
    }
    void main ()
    {
        System.out.println("1. deneme başarılı : " + bol(10,5));
        System.out.println("2. deneme başarısız: " + bol(5,0));
    }
}


