package ejercicio01t6;

/**
 *
 * @author alumno
 */
/*
• Suma: Tiene un atributo llamado sumando. El método realizarOperacion calcula la
            suma de los atributos sumando y numero y muestra el resultado por pantalla.
*/
public class Suma extends Calculadora{
    //Atributo
    private int sumando;
    
    //Contructores

    public Suma(int numero, int sumando) {
        super(numero);
        this.sumando = sumando;
    }

    public Suma() {
        super();
        sumando = 0;
    }

    public int getSumando() {
        return sumando;
    }

    public void setSumando(int sumando) {
        this.sumando = sumando;
    }
    
    //Metodos 

    @Override
    public int realizarOperacion() {
        return sumando + super.getNumero();
        //return sumando + getNumero();
    }
    
    //toString
    @Override
    public String toString(){
        return super.toString()
                + "sumando: " + sumando;
    }
    
    
    
    
    
    
    
    
    
    
}
