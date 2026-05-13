public class Pato extends Animal implements Volador,Nadador{

    public Pato(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public void hacerSonido() {
        System.out.println("El Pato hace cuac ");
    }

    @Override
    public boolean nadar() {
        System.out.println("El pato nada");
        return true;
    }

    @Override
    public boolean volar() {
        System.out.println("El pato vuela");
        return true;
    }

    @Override
    public void comer() {
        System.out.println("EL pato come");
        System.out.println("*****************");
    }
}
