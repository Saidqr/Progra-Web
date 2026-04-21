// HERENCIA: clase PADRE
public abstract class FiguraBase implements Figura {
    private String color;  

    public FiguraBase(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}