public class Circulo extends FiguraBase {
    
    public Circulo(String color) {
        super(color);
    }
    
    @Override
    public void esquinas() {  // POLIMORFISMO: diferente comportamiento
        System.out.println("El círculo " + getColor() + " tiene 0 esquinas");
    }
}