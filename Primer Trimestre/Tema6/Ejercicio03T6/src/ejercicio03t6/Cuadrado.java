package ejercicio03t6;

/**
 *
 * @author alumno
 */
public class Cuadrado extends FiguraGeometrica{
    //Atributos 
    private double lado;
    
    //Contructores 
    public Cuadrado(double lado, String color) {
        super(color);
        this.lado = lado;
    }
    public Cuadrado() {
        super();
        this.lado = 0;
    }
    
    //Getter y Setter
    public double getLado1() {
        return lado;
    }

    public void setLado1(double lado) {
        this.lado = lado;
    }
    
    //Metodos
    @Override
    public double calcularArea(){
        return Math.pow(lado, 2);
    }
    
    @Override
    public double calcularPerimetro(){
        return 4 * lado;
    }
    
    //toString
    @Override
    public String toString(){
        return super.toString()
                + "lado: " + lado;
    }
    
    
    
    
    
    
}
