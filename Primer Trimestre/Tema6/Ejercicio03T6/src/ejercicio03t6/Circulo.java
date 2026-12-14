package ejercicio03t6;

/**
 *
 * @author alumno
 */

public class Circulo extends FiguraGeometrica{
    //Atributos 
    private double radio;
    
    //Constructores
    public Circulo(){
        super();
        radio = 0;
    }
    public Circulo(double radio, String color) {
        super(color);
        this.radio = radio;
    }
    
    //Getter Setter
    public double getRadio() {
        return radio;
    }
    public void setRadio(double radio) {
        this.radio = radio;
    }
    
    //Metodos
    @Override
    public double calcularArea(){
        return Math.PI * Math.pow(radio, 2);
    }
    
    @Override
    public double calcularPerimetro(){
        return 2 * Math.PI * radio;
    }
    
    @Override
    public String toString(){
        return super.toString()
                + "radio. " + radio;
    } 
    
    
    
}
