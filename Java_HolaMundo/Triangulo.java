public class Triangulo extends FiguraBase {

    public Triangulo(String color) {
        super(color);
    }

    @Override
    public void esquinas() {  // POLIMORFISMO: diferente comportamiento
        System.out.println("El triángulo " + getColor() + " tiene 3 esquinas");
    }
}