
package ejercicio01t6;

/**
 *
 * @author alumno
 */
/*
• Potencia: Tiene un atributo llamado exponente. El método realizarOperacion calcula la
            potenica de numero elevado a exponente y muestra el resultado por pantalla.
*/
public class Potencia extends Calculadora{
    //Atributos
    private int exponente;
    
    //Contrucotres
    public Potencia(){
        
    }
    
    public Potencia (int numero,  int exponente){
        super(numero);
        this.exponente = exponente;
    }
    
    //getter setter
    
    public int getExponente(){
        return exponente;
    }
    public void setExponente(int exponente){
        this.exponente = exponente;
    }
    
    
    //Metodos
    @Override
    
    public int realizarOperacion(){
        return (int) Math.pow(getNumero(), exponente);
    }
    
    //To string
    @Override
    public String toString(){
        return super.toString() + 
                "Exponente: " + exponente;
    }
}
