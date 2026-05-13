public class Aguila extends Animal implements Volador {

    public Aguila(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public void hacerSonido() {
        System.out.println("El Aguila hace Ahhhh  ");
    }


    @Override
    public boolean volar() {
        System.out.println("El aguila vuela");
        return true;
    }

    @Override
    public void comer() {
        System.out.println("EL Aguila come");
        System.out.println("*****************");
    }
}
