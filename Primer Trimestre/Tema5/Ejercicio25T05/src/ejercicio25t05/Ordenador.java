package ejercicio25t05;

/**
 *
 * @author alumno
 */
/*
• La superclase Ordenador contiene los siguientes atributos: cantidad de memoria RAM, capacidad del disco duro, modelo de procesador,
modelo de tarjeta gráfica y precio. A la hora de que el usuario cree un objeto, en la clase Test, deberemos controlar que la capacidad del disco duro 
sea múltiplo de 5, el modelo de procesador lo permitirá elegir entre una lista, y el precio siempre sea mayor que 0.
*/
public class Ordenador {
    //Atributos 
    private int ram;
    private int almacenamiento;
    private String modeloProcesador;
    private String modeloGrafica;
    private double precio;
    
    //Constructores
    public Ordenador(){
        ram = 0;
        almacenamiento = 0;
        modeloProcesador = "";
        modeloGrafica = "";
        precio = 0;
    }
    public Ordenador(int ram, int almacenamiento, String modeloProcesador, String modeloGrafica, double precio){
        this.ram = ram;
        this.almacenamiento = almacenamiento;
        this.modeloProcesador = modeloProcesador;
        this.modeloGrafica = modeloGrafica;
        this.precio = precio;
    }
    
    //Getter Setter
    public int getRam(){
        return ram;
    }
    public void setRam(int ram){
        this.ram = ram;
    }
    
    public int getAlmacenamiento(){
        return almacenamiento;
    }
    public void setAlmacenamiento(int almacenamiento){
        this.almacenamiento = almacenamiento;
    }
    
    public String getModeloProcesador(){
        return modeloProcesador;
    }
    public void setModeloProcesador(String modeloProcesador){
        this.modeloProcesador = modeloProcesador;
    }
    
    public String getModeloGrafica(){
        return modeloGrafica;
    }
    public void setModeloGrafica(String modeloGrafica){
        this.modeloGrafica = modeloGrafica;
    }
    
    public double getPrecio(){
        return precio;
    }
    public void setPrecio(double precio){
        this.precio = precio;
    }
    
    //Metodos
    
    //toString
    @Override
    public String toString(){
        return "Los datos son: "
                + "\n\tMemoria RAM: " + ram
                + "\n\tAlmacenamiento: " + almacenamiento
                + "\n\tModelo del Procesador: " + modeloProcesador
                + "\n\tModelo de la Grafica: " + modeloGrafica
                + "\n\tPrecio: " + precio;
    }
    
    
    
    
}
