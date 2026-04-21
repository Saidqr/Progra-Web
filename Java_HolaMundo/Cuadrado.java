// HERENCIA: extiende de FiguraBase
public class Cuadrado extends FiguraBase {
    public Cuadrado(String color) {
        super(color);  
    }

    @Override
    public void esquinas() {  // POLIMORFISMP: implementacimn específica
        System.out.println("El cuadrado " + getColor() + " tiene 4 esquinas");
    }
}