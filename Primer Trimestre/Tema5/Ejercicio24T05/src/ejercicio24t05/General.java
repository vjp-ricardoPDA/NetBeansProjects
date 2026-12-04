package ejercicio24t05;

/**
 *
 * @author alumno
 */
public class General {
    //Atributos
    private String caducidad;
    private int lote;
    
    //Contructor 
    public General(){
        caducidad = "";
        lote = 0;
    }
    public General(String caducidad, int lote){
        this.caducidad = caducidad;
        this.lote = lote;
    }
    
    //Getter y Setter
    public String getCaducidad (){
        return caducidad;
    } 
    public void setCaducidad (String caducidad){
        this.caducidad = caducidad;
    }
    
    public int getLote(){
        return lote;
    }
    public void setLote(int lote){
        this.lote = lote;
    }
    
    //Metodos
    
    //toString
    @Override
    public String toString(){
        return "\n\tFecha de caducidad: " + caducidad
                + "\n\tNumero de lote: " + lote;
    }
    
    
    
}
