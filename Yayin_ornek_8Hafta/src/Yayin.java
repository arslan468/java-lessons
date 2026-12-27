public class Yayin {
    public final void oduncVer(){
        System.out.println(oduncSuresi());
    }

    protected int oduncSuresi(){
        return 15;
    }



}

class Kitap extends Yayin{
    @Override
    protected int oduncSuresi(){
        return super.oduncSuresi() +6;
    }
}


