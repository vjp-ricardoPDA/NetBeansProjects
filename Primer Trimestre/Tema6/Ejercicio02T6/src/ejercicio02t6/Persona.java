package ejercicio02t6;

/**
 *
 * @author alumno
 */
//clase llamada Persona que contenga un atributo nombre y el método abstracto saludar
public abstract class Persona {
    //Atributos
    private String nombre;
    
    //Contructores 
    public Persona (){
        nombre = "";
    }
    
    public Persona(String nombre){
        this.nombre = nombre;
    }
    
    //Getter y Setter
    
    public String getNombre(){
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    
    //Metodos
    
    public abstract String saludar();
    
    //toString
    @Override
    public String toString(){
        return "El nombre es: " + nombre;
    }
    
    
    
    
    
}
