package ejercicio02t6;

/**
 *
 * @author alumno
 */
//clases Profesor (hereda de Persona y tiene el atributo especialidad
public class Profesor extends Persona{
    //Atributos
    private String especialidad;
    
    //Constructores

    public Profesor() {
        super();
        especialidad = "";
    }

    public Profesor(String especialidad, String nombre) {
        super(nombre);
        this.especialidad = especialidad;
    }
    
    //Getter Setter

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
    
    //Metodos
    @Override 
    public String saludar(){
        return "Hola, soy el profesor " + getNombre() + " y soy de la especialidad de " + especialidad;
    }
    
    //toString
    @Override
    public String toString(){
        return super.toString() + 
                "\nEspecialidad: " + especialidad;
    }
    
    
    
    
    
}
