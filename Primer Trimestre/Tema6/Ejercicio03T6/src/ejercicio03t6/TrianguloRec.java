package ejercicio03t6;

/**
 *
 * @author alumno
 */
public class TrianguloRec extends Triangulo{
    //Atributos 
    private double hipotenusa;
    
    //Construcrores
    public TrianguloRec(){
        super();
        hipotenusa = 0;
    }

    public TrianguloRec(double hipotenusa, double base, double altura, String color) {
        super(base, altura, color);
        this.hipotenusa = hipotenusa;
    }

    //Getter setter

    public double getHipotenusa() {
        return hipotenusa;
    }

    public void setHipotenusa(double hipotenusa) {
        this.hipotenusa = hipotenusa;
    }
    
    //Metodos
    //@Override
    public void diferenciarTipos(){
        
    }
    
    @Override
    public double calcularHipotenusa(){
        double resultado = 0;
        
        hipotenusa = Math.sqrt(Math.pow(base, 2) + Math.pow(altura, 2));
        
        this.hipotenusa = resultado;
        return resultado;
    }
    
    
    //toString
    @Override
    public String toString(){
        return super.toString() + "\nHipotenusa: " + hipotenusa;
    }
    
}
