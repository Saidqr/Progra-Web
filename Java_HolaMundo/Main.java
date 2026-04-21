public class Main {
    public static void main(String[] args) {
        // POLIMORFISMO: variable tipo FiguraBase guarda cualquier hija
        FiguraBase cuadrado = new Cuadrado("rojo");
        FiguraBase circulo = new Circulo("azul");
        FiguraBase triangulo = new Triangulo("amarillo");
        
        // ENCAPSULAMIENTO: uso del getter
        System.out.println("Color del cuadrado: " + cuadrado.getColor());
        
        // POLIMORFISMO: mismo método, diferentes resultados
        cuadrado.esquinas();  // "La figura cuadrada, roja tiene 4 esquinas"
        circulo.esquinas();   
        triangulo.esquinas();
        
        // ENCAPSULAMIENTO: uso del setter
        cuadrado.setColor("verde");
        cuadrado.esquinas();  
    }
}