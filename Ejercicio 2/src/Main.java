public class Main {
    public static void main(String[] args){
        Leon l=new Leon("Alex",22);
        l.hacerSonido();
        l.comer();

        Pinguino p=new Pinguino("Skiper", 7);
        p.hacerSonido();
        p.comer();

        Aguila a=new Aguila("Jerjes", 9);
        a.hacerSonido();
        a.volar();
        a.comer();

        Pato pa=new Pato("Donal",12);
        pa.hacerSonido();
        pa.volar();
        pa.nadar();
        pa.comer();

    }


}
