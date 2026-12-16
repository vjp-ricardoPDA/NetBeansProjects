package ejercicio05t6;

/**
 *
 * @author alumno
 */
/*
El Ornitorrinco implementa el siguiente comportamiento:
        • obtenerMensajeOviparo. Devuelve el mensaje “El ornitorrinco es un mamífer ovíparo”.
        • ponerHuevo. Aumenta el número de huevos del ornitorrinco en una unidad.
        • incubarHuevo. Disminuye el número de huevos del ornitorrinco en una unidad.
        • mostrarNumHuevos. Muestra el número de huevos del ornitorrinco.
*/
public class Ornitorrinco extends Mamifero implements Oviparo{
    //Atributos
    private int numHuevos;
    
    //Constructores

    public Ornitorrinco(int numHuevos, String nombre, char sexo, String color, int edad) {
        super(nombre, sexo, color, edad);
        this.numHuevos = numHuevos;
    }

    public Ornitorrinco() {
        super();
        this.numHuevos = 0;
    }
    
    //Getter Setter
    public int getNumHuevos() {
        return numHuevos;
    }
    public void setNumHuevos(int numHuevos) {
        this.numHuevos = numHuevos;
    }
    
    //Metodos
    @Override
    public String obtenerMensajeOviparo(){
        return "El ornitorrinco es un mamífer ovíparo";
    }
    
    @Override
    public void ponerHuevo(){
        numHuevos += numHuevos;
    }
    
    @Override
    public void incubarHuevo(){
        numHuevos -= numHuevos;
    }
    
    @Override
    public int mostrarNumHuevos(){
        return getNumHuevos();
    }
    
    //toString
    @Override
    public String toString(){
        return super.toString() 
                + "\nNumero de huevos: " + numHuevos;
    }
    
    
    
}
