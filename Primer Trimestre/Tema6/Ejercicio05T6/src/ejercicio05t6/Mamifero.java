package ejercicio05t6;

/**
 *
 * @author alumno
 */
public class Mamifero {
    //Atributos
    private String nombre;
    private char sexo;
    private String color;
    private int edad;
    
    //Constructores

    public Mamifero(String nombre, char sexo, String color, int edad) {
        this.nombre = nombre;
        this.sexo = sexo;
        this.color = color;
        this.edad = edad;
    }
    public Mamifero(){
        nombre = "";
        sexo = ' ';
        color = "";
        edad = 0;
    }
    
    //Getter y setter
    public String getNombre() {
        return nombre;
    }
    public char getSexo() {
        return sexo;
    }
    public String getColor() {
        return color;
    }
    public int getEdad() {
        return edad;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setSexo(char sexo) {
        this.sexo = sexo;
    }
    public void setColor(String color) {
        this.color = color;
    }
    public void setEdad(int edad) {
        this.edad = edad;
    }
    
    //Metodos
    
    //toString
    @Override
    public String toString(){
        return "Nombre: " + nombre
                + "\nSexo: " + sexo
                + "\nColor: " + color
                + "\nEdad: " + edad;
    }
    
    
    
    
}
