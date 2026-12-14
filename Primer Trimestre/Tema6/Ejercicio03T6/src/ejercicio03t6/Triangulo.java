package ejercicio03t6;

/**
 *
 * @author alumno
 */
public abstract class Triangulo extends FiguraGeometrica{
    //Atributos
    protected double base;
    protected double altura;
    
    //Constructores
    public Triangulo(){
        super();
        base = 0;
        altura = 0;
    }

    public Triangulo(double base, double altura, String color) {
        super(color);
        this.base = base;
        this.altura = altura;
    }
    
    //Getter Setter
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
        return (base * altura) / 2;
    }
    
    public abstract double calcularHipotenusa();
    
    
    
}
