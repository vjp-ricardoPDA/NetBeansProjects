package ejercicio01t6;

/**
 *
 * @author alumno
 */
public abstract class Calculadora {
    //Atributo
    private int numero;
    
    //Constructores
    public Calculadora(int numero) {
        this.numero = numero;
    }

    public Calculadora() {
        numero = 0;
    }
    
    //Getter setter

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    //Metodos
    public abstract int realizarOperacion();
    
    
    @Override
    public String toString() {
        return "Numero: " + numero;
    }
    
    
    
    
    
}
