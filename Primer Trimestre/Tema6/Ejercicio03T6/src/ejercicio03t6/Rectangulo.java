package ejercicio03t6;

/**
 *
 * @author alumno
 */
public class Rectangulo extends FiguraGeometrica{
    //Atributos
    private double base;
    private double altura;
    
    //Constructores

    public Rectangulo() {
        super();
        base = 0;
        altura = 0;
    }
    public Rectangulo(double base, double altura, String color) {
        super(color);
        this.base = base;
        this.altura = altura;
    }
    
    //Getter y Setter

    public double getBase() {
        return base;
    }
    public double getAltura() {
        return altura;
    }

    public void setBase(double base) {
        this.base = base;
    }
    public void setAltura(double altura) {
        this.altura = altura;
    }
    
    //Metodos
    @Override
    public double calcularArea(){
        return base * altura;
    }
    
    @Override
    public double calcularPerimetro(){
        return (calcularArea()) * 2;
    }
    
    
    
    //toString
    @Override
    public String toString(){
        return super.toString()
                + "base: " + base
                + "altura: " + altura;
    }
    
    
    
    
}
