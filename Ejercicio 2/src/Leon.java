public class Leon extends Animal {

    public Leon(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public void hacerSonido() {
        System.out.println("El Leon hace ROar");
    }

    @Override
    public void comer() {
        System.out.println("EL Leon come");
        System.out.println("*****************");
    }
}
