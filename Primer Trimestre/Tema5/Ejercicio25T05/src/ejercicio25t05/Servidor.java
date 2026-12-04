package ejercicio25t05;

/**
 *
 * @author alumno
 */
/*
• La subclase Servidor contiene los siguientes atributos: tamaño del monitor, modelo de teclado y modelo de ratón. 
A la hora de que el usuario cree un objeto, en la clase Test, deberemos controlar que el tamaño del monitor sea mayor que 14.
(en caso de que el usuario no lo cumpla deberemos volvérselo a pedir, tantas veces como sea necesario.)
 */
public class Servidor extends Ordenador {
    //Atributos
    
    private double tamanioMonitor;
    private String modeloRaton;
    
    //Contructores

    public Servidor(double tamanioMonitor, String modeloRaton) {
        this.tamanioMonitor = tamanioMonitor;
        this.modeloRaton = modeloRaton;
    }

    public Servidor(double tamanioMonitor, String modeloRaton, int ram, int almacenamiento, String modeloProcesador, String modeloGrafica, int precio) {
        super(ram, almacenamiento, modeloProcesador, modeloGrafica, precio);
        this.tamanioMonitor = tamanioMonitor;
        this.modeloRaton = modeloRaton;
    }
    
    public Servidor(){
        super();
        tamanioMonitor = 0;
        modeloRaton = "";
    }
    
    //Getter y Setter

    public double getTamanioMonitor() {
        return tamanioMonitor;
    }

    public String getModeloRaton() {
        return modeloRaton;
    }

    public void setTamanioMonitor(double tamanioMonitor) {
        this.tamanioMonitor = tamanioMonitor;
    }

    public void setModeloRaton(String modeloRaton) {
        this.modeloRaton = modeloRaton;
    }
    
    //Metodos
    
    //toString
    @Override
    public String toString(){
        return super.toString()
                + "\n\tTamanio del monitor: " + tamanioMonitor
                + "\n\tModelo del raton: " + modeloRaton;
    }
    
    
    
    
}
