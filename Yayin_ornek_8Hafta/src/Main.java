//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    try(Rapor asil = Rapor.notlardan(60,80);
        Rapor kopya = new Rapor(asil)){
        kopya.ilkNotuDegistir(100);
        System.out.println("Asil: "+ asil.ilkNot());
        System.out.println("Kopya: "+ kopya.ilkNot());
        throw new IllegalStateException("Yazma hatası");
    }catch (IllegalStateException e){
        System.out.println(e.getMessage());
    }

}