package ejercicio05t6;

/**
 *
 * @author alumno
 */
/*
• El murciélago implementa el siguiente comportamiento:
        • obtenerMensajeVolador: Devuelve el mensaje “El murciélago es un animal volador”.
        • aumentarAlturaVuelo.Aumenta la altura de vuelo del murciélago en 5 metros.
        • bajarAlturaVuelo. Disminuye la altura de vuelo del murciélago en 5 metros.
        • mostrarAlturaVuelo. Muestra los metros de altura a los que está volando el murciélago.
*/
public class Muercielago extends Mamifero implements Volador{
    //Atributos
    private int alturaVuelo;
    
    //Constructores

    public Muercielago(int alturaVuelo, String nombre, char sexo, String color, int edad) {
        super(nombre, sexo, color, edad);
        this.alturaVuelo = alturaVuelo;
    }

    public Muercielago() {
        super();
        this.alturaVuelo = 0;
    }
    
    //Getter Setter

    public int getAlturaVuelo() {
        return alturaVuelo;
    }
    public void setAlturaVuelo(int alturaVuelo) {
        this.alturaVuelo = alturaVuelo;
    }
    
    //Metodos
    
    @Override
    public String obtenerMensajeVolador(){
        return "El murciélago es un animal volador";
    }
    
    @Override
    public void aumentarAlturaVuelo(){
        alturaVuelo += alturaVuelo;
    }
    
    @Override
    public void bajarAlturaVuelo(){
        alturaVuelo -= alturaVuelo;
    }
    
    @Override
    public int mostrarAlturaVuelo(){
        return getAlturaVuelo();
    }
    
    
    //ToString
    
    @Override
    public String toString(){
        return super.toString()
                + "\nAltura de Vuelo: " + alturaVuelo;
    }
    
    
}
