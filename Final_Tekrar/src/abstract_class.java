abstract class abstract_class {

    private final String gonderen;
    protected final double kg;

    protected abstract_class(String gonderen, double kg){
        this.gonderen = gonderen;
        this.kg=kg;
    }

    public abstract double ucret();

    public String fis()
    {
        return gonderen + ": " + ucret() + "TL";
    }


}


class NormalGonderi extends abstract_class
{
    NormalGonderi(String gonderen, double kg){super(gonderen,kg);}
    @Override
    public double ucret()
    {
        return Math.max(60, kg*40);
    }
}

class EkspresGonderi extends NormalGonderi
{
    EkspresGonderi(String gonderen, double kg)
    {
        super(gonderen, kg);
    }

    @Override
    public double ucret()
    {
        return super.ucret()+75;
    }
}


class KoliGonderi extends NormalGonderi
{
    KoliGonderi(String gonderen, double kg) {
        super(gonderen, kg);
    }
    @Override
    public double ucret()
    {
        return Math.max(60, (kg * 25)+30);
    }
}

interface Takipli
{
    int AZAMI_GUN=30;
    String konum();
    default String takipSatiri() {
        return "Konum: " + konum();
    }
}

interface Sigortali
{
    double sigortaBedeli();
}

class DegerliGonderi extends abstract_class implements Takipli, Sigortali
{
    DegerliGonderi(String gonderen, double kg)
    {
        super(gonderen, kg);
    }

    @Override
    public double ucret()
    {
        return (kg*40+ sigortaBedeli());
    }


    @Override
    public String konum()
    {
        return "Sivas";
    }

    @Override
    public double sigortaBedeli() {
        return 150;
    }
}

class KuryeAraci implements Takipli{
    @Override
    public String konum()
    {
        return "İstanbul";
    }
}


interface Iade
{
    int GUN = 14;
    int gecenGun();
    default boolean iadeEdilebilir(){
        return (gecenGun() <= GUN);
    }
}

class Kitap implements Iade
{
    @Override
    public int gecenGun(){
        return 1;
    }
}


void main() {
    Kitap k = new Kitap();
    System.out.println("Çıktı: " + k.iadeEdilebilir());
}