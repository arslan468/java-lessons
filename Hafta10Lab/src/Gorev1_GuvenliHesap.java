public class Gorev1_GuvenliHesap {
    static int denenen =0;
    static int basarili=0;
    static int basarisiz=0;
    static double hesapla(String islem){
        String[] parcalar = islem.trim().split("\\s+");
        if (parcalar.length != 3){
            throw new IllegalArgumentException("Biçim hatası istenen biçim: a + b = " + islem);
        }

        double a = Double.parseDouble(parcalar[0]);
        String op = parcalar[1];
        double b = Double.parseDouble(parcalar[2]);
        switch (op) {

            case "+":
                return a + b;

            case "-":
                return a - b;

            case "*":
                return a * b;

            case "/":
                if(b==0){
                    throw new ArithmeticException("Bölen sıfır olamaz: " + islem);
                }
                return a / b;

            case "%":
                if(b==0){
                    throw new ArithmeticException("Mod sıfır olamaz: "+ islem);
                }
                return a % b;

            default:
                throw new IllegalArgumentException("Tanınmayan operatör ' " + op + " ' ");
        }
    }
    public static void main(String[] args){
        String[] islemler = {
                "100 / 5",
                "12 + 30",
                "80 / 0",
                "9 ^ 2",
                "abc * 3",
                "45 - 17",
                "7 % 0",
                "144 / 12"
        };

        for(String islem:islemler){
            try{
                double sonuc = hesapla(islem);
                System.out.println(islem + " = "+ sonuc);
                basarili++;

            }

            catch (ArithmeticException e){
                System.out.println(islem + " ! ARITMETIK: " + e.getMessage());
                basarisiz++;
            }

            catch (NumberFormatException e) {

                System.out.println(islem + " ! SAYI BICIM: " + e.getMessage());
                basarisiz++;
            }

            catch (IllegalArgumentException e) {

                System.out.println(islem + " ! GECERSIZ: " + e.getMessage());
                basarisiz++;
            }
            finally {
                denenen++;
            }

        }

        System.out.println("Denenen: " + denenen);
        System.out.println("Basarili: " + basarili);
        System.out.println("Basarisiz: " + basarisiz);
    }
}

/*
Kontrol Soruları
1. hesapla metodu hataları neden kendisi yakalamıyor? Yakalasaydı hangi tasarım ilkesini çiğnemiş
olurdu?
hesapla metodunun amacı matematiksel işlem yapmaktır yakalasaydı tek sorumluluk ilkesini çiğnemiş olurdu ve tek metotta birden fazla görevi gerçekleştirirdi

2. finally bloğunun içine denenen++ yerine return yazsaydınız ne olurdu? Rapor bölümündeki sayılar
nasıl değişirdi?
main metodunu erken sonlandırırdı rapor bölümünde ki sayılar eksik kalırdı çünkü tüm sayırları kontrol etmemiş olurdu
2 başarılı 0 başarısız 2 denenen olurdu

3. 7 % 0 işlemi için ArithmeticException fırlatmasaydınız Java ne yapardı? Çıktı nasıl görünürdü?
java nan dönerdi bu da catch in çalışmamasına sebep olurdu ve program işlemi başarili olarak sayardı. çıktıda 5 başarılı 3 başarısız işlem olurdu x
 */
