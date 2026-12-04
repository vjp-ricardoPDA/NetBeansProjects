package ejercicio24t05;

/**
 *
 * @author alumno
 */
//ii. Los productos refrigerados deben llevar el código del organismo de supervisión alimentaria.
public class Refrigerado extends General{
    //Atributos
    private int codigoSupervision;
    
    //Construcitres
    public Refrigerado (){
        super();
        codigoSupervision = 0;
    }
    
    public Refrigerado (String caducidad, int lote, int codigoSupervision){
        super(caducidad, lote);
        this.codigoSupervision = codigoSupervision;
    }
    
    //Getter Setter
    public int getCodigoSupervisio(){
        return codigoSupervision;
    }
    
    public void setCodigoSupervisio(int codigoSupervision){
        this.codigoSupervision = codigoSupervision;
    }
    
    //Metodos
    
    //toString
    @Override
    public String toString(){
        return super.toString()
                + "\n\tEl codigo de supervision alimentaria es: " + codigoSupervision;
    }
    
    
    
    
}
