public class Main {
    public static void main(String[] args) {
        Ogrenci asil = new Ogrenci("376201", 70, 80);
        Ogrenci asil2 = new Ogrenci(asil);

        asil2.ilkNotuGuncelle(100);
        asil2.setYas(22);

        System.out.println("Öğrenci no: " + asil.getOgrenciNo());
        System.out.println("Asıl ortalama: " + asil.getNotOrtalamasi());
        System.out.println("asil2 ortalama: " + asil2.getNotOrtalamasi());
        System.out.println("asil2nın yaşı: " + asil2.getYas());
    }
}