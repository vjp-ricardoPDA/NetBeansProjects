package ejercicio25t05;

/**
 *
 * @author alumno
 */
// La subclase Portátil contiene los siguientes atributos: marca, tamanio de pantalla y peso.
public class Portatil extends Ordenador{
    //Atributos
    private String marca;
    private double tamanioPantalla;
    private double peso;

    //Constructores
    public Portatil(String marca, double tamanioPantalla, double peso, int ram, int almacenamiento, String modeloProcesador, String modeloGrafica, double precio) {
        super(ram, almacenamiento, modeloProcesador, modeloGrafica, precio);
        this.marca = marca;
        this.tamanioPantalla = tamanioPantalla;
        this.peso = peso;
    }

    public Portatil() {
        super();
        marca = "";
        tamanioPantalla = 0 ;
        peso = 0; 
    }
    
    //Getter Setter

    public String getMarca() {
        return marca;
    }

    public double getTamanioPantalla() {
        return tamanioPantalla;
    }

    public double getPeso() {
        return peso;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setTamanioPantalla(double tamanioPantalla) {
        this.tamanioPantalla = tamanioPantalla;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }
    
    //Metodos
    
    //toString
    @Override
    public String toString (){
        return super.toString()
                + "\n\tMarca: " + marca 
                + "\n\tTamanio de la pantalla: " + tamanioPantalla;
    }
    
    
    
    
}
