package ejercicio15t05;

/**
 *
 * @author alumno
 */

//Dirección con los atributos calle, número, piso y ciudad

public class Direccion {
    //Atributos
    private String calle;
    private int numero;
    private int piso;
    private String ciudad;
    
    //Construcitores
    public Direccion(){
        calle = "";
        numero = 0;
        piso = 0;
        ciudad = "";
    }
    
    public Direccion(String calle, int numero, int piso, String ciudad){
        this.calle = calle;
        this.numero = numero;
        this.piso = piso;
        this.ciudad = ciudad;
    }
    
    //getter y setter
    public void setCalle(String calle){
        this.calle = calle;
    }
    public String getCalle(){
        return calle;
    }
    
    public void setNumero(int numero){
        this.numero = numero;
    }
    public int getNumero(){
        return numero;
    }
    
    public void setPiso(int piso){
        this.piso = piso;
    }
    public int getPiso(){
        return piso;
    }
    
    public void setCiudad(String ciudad){
        this.ciudad = ciudad;
    }
    public String getCiudad(){
        return ciudad;
    }
    
    
    
    //Metodos
    
    //toString
    
    @Override
    
    public String toString(){
        return "La direccion es: "
                + "\nCalle: " + calle
                + "\nNumero: " + numero
                + "\nPlanta: " + piso
                + "\nCiudad: " + ciudad;
    }
    
    
    
}
