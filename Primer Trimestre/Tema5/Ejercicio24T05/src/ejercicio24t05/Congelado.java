package ejercicio24t05;

/**
 *
 * @author alumno
 */
//iii.Los productos congelados deben llevar la temperatura de congelación recomendada.
public class Congelado extends General{
    //Atributos
    private double tempRecomendada;
    
    //Constructores
    public Congelado (){
        super();
        tempRecomendada = 0;
    }
    
    public Congelado (String caducidad, int lote, double tempRecomendada){
        super(caducidad, lote);
        this.tempRecomendada = tempRecomendada;
    }
    
    //Setter y Getter
    public double getTempRecomendada(){
        return tempRecomendada;
    }
    public void setTempRecomendada(double tempRecomendada){
        this.tempRecomendada = tempRecomendada;
    }
    
    //Metodos
    
    //toString
    @Override
    public String toString(){
        return super.toString()
                + "\n\tLa temperatura recomendada es: " + tempRecomendada + " grados";
    }
    
    
    
    
    
    
    
    
}
