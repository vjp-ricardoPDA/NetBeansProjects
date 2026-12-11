package ejercicio01t6;

/**
 *
 * @author alumno
 */
/*
• Multiplicacion: Tiene un atributo llamado multiplicador. El método realizarOperacion
            calcula la mutliplicación de los atributos multiplicador y numero y muestra el resultado por pantalla.
*/

public class Multiplicacion extends Calculadora{
    //Stributos
    private int multiplicador;
    
    //Contructores

    public Multiplicacion( int numero, int multiplicador) {
        super(numero);
        this.multiplicador = multiplicador;
    }

    public Multiplicacion() {
        super();
        multiplicador = 0;
    }
    
    //Getter Setter

    public int getMultiplicador() {
        return multiplicador;
    }

    public void setMultiplicador(int multiplicador) {
        this.multiplicador = multiplicador;
    }
    
    //Metodos
    @Override
    public int realizarOperacion(){
        return multiplicador * getNumero();
    }
    
    //To String
    @Override
    public String toString(){
        return super.toString()+
                "Multiplicador: " + multiplicador;
    }
    
    
    
    
    
    
    
    
}
