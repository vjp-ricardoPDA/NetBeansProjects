package ejercicio02t6;

/**
 *
 * @author alumno
 */
//Alumno (hereda de Persona y tiene el atributo grupo).
public class Alumno extends Persona{
    //Atributos
    private String grupo;
    
    //Constructores

    public Alumno() {
        super();
        grupo = "";
    }

    public Alumno(String grupo, String nombre) {
        super(nombre);
        this.grupo = grupo;
    }
    
    //Getter Setter

    public String getGrupo() {
        return grupo;
    }

    public void setGrupo(String grupo) {
        this.grupo = grupo;
    }
    
    //Metodos
    
    @Override
    public String saludar(){
        return "Hola, soy el alumno " + getNombre() + " y estoy en el grupo de " + grupo;
    }
    
    //toString
    @Override
    public String toString(){
        return super.toString() +
                "\nGrupo: " + grupo;
    }
    
    
    
    
    
    
    
    
    
    
    
    
}
