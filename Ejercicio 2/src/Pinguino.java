public class Pinguino extends Animal {

    public Pinguino(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public void hacerSonido() {
        System.out.println("El Pinguino hace gras nido. ");
    }

    @Override
    public void comer() {
        System.out.println("EL Pinguino come");
        System.out.println("*****************");
    }
}
