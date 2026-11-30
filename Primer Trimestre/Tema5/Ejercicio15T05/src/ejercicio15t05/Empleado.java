package ejercicio15t05;

/**
 *
 * @author alumno
 */

//A continuación, diseña una clase Empleado con los atributos nombre (de tipo String), salario (de tipo int) y dirección (de tipo Dirección).
public class Empleado {
    //Atributos
    
    private String nombre;
    private float salario;
    private Direccion direccion;
    
    
    //Constructores
    public Empleado(){
        nombre = "";
        salario = 0;
        direccion = new Direccion();
    }
    
    public Empleado(String nombre, float salario, Direccion direccion){
        this.nombre = nombre;
        this.salario = salario;
        this.direccion = direccion;
    }
    
    //Getter / Setter
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public String getNombre(){
        return nombre;
    }
    
    public void setSalario(float salario){
        this.salario = salario;
    }
    public float getSalario(){
        return salario;
    }
    
    public void setDireccion(Direccion direccion){
        this.direccion = direccion;
    }
    public Direccion getDireccion(){
        return direccion;
    }
    
    
    
    //Metodos
    
    //toString
    @Override
    public String toString(){
        return "Los datos de este empleado son: "
                + "\nNombre: " + nombre
                + "\nSalario: " + salario
                + "Direccion: " + direccion;
    }
    
    
    
    
    
}
