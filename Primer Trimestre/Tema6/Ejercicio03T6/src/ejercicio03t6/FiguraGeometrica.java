package ejercicio03t6;

/**
 *
 * @author alumno
 */
public abstract class FiguraGeometrica {
    //Atributos
    private String color;
    
    //Constructores
    public FiguraGeometrica() {
        color = "";
    }
    public FiguraGeometrica(String color) {
        this.color = color;
    }
    
    //Getter Setter
    public String getColor() {
        return color;
    }
    public void setColor(String color) {
        this.color = color;
    }
    
    //Metodos
    
    public abstract double calcularArea();
    public abstract double calcularPerimetro();
    
    
    
    //toString
    @Override
    public String toString(){
        return "Color: " + color;
    }
    
    
    
    
    
    
}
