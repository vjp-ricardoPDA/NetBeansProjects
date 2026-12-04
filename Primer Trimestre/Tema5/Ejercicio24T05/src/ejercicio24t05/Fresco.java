package ejercicio24t05;

/**
 *
 * @author alumno
 */
//i. Los productos frescos deben llevar la fecha de envasado y el país de origen.
public class Fresco extends General{
    
    //Atributos
    private String fechaEnvasado;
    private String paisOrigen;
    
    //Constructores
    public Fresco(){
        super();
        fechaEnvasado = "";
        paisOrigen = "";
    }
    public Fresco (String caducidad, int lote, String fechaEnvasado, String paisOrigen){
        super(caducidad, lote);
        this.fechaEnvasado = fechaEnvasado;
        this.paisOrigen = paisOrigen;
    }
    
    //Getter Setter
    public String getFechaEnvasado(){
        return fechaEnvasado;
    }
    public void setFechaEnvasado(String fechaEnvasado){
        this.fechaEnvasado = fechaEnvasado;
    }
    
    public String getPaisOrigen(){
        return paisOrigen;
    }
    public void setPaisOrigen(String paisOrigen){
        this.paisOrigen = paisOrigen;
    }
    
    //Metodos
    
    //toString
    @Override
    public String toString(){
        return super.toString()
                + "\n\tFecha de envasado: " + fechaEnvasado
                + "\n\tPais de origen: " + paisOrigen;
    }
    
    
    
    
    
    
    
}
