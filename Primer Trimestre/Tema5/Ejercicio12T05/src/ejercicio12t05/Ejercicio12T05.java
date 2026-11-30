package ejercicio12t05;

/**
 *
 * @author ricardo
 */
import java.util.Scanner;
public class Ejercicio12T05 {

    /*
    Ejercicio 12.- Escribe un programa en JAVA orientado a objetos, en el que se le pida al usuario que introduzca la longitud de los catetos
    de un triángulo rectángulo y que posteriormente el programa calcule la longitud de la hipotenusa.
    • Para ello necesitarás una clase Triangulo con 2 atributos: cateto1, cateto2.
    • En una clase Test crearás un objeto de la clase Triangulo donde el tamaño de los catetos se los pedirás al usuario para pasárselos al
    constructor. En esta clase también tendrás un método que calcule la hipotenusa y otro método se encargará de mostrar los resultados por la pantalla.
    */
    
    //implementacion del metodo estandar para la solicitud de un numero a un usuario
    public static float pedirNumero(){
        Scanner entrada = new Scanner(System.in);
        float num;
        num = entrada.nextFloat();
        return num;
    }
    
    
    public static void main(String[] args) {
        Triangulo t1 = new Triangulo(); //creamos un triangulo por defecto
        
        System.out.println("Introduzca el primer cateto del triangulo: "); // solicitamos al usuario que meta los valores de ambos catetos por teclado
        t1.setCateto1(pedirNumero());
        System.out.println("Introduzca el segundo cateto: ");
        t1.setCateto2(pedirNumero());
        
        t1.calcularHipotenusa(); //llamamos al metodo encargado del calculo de la hipotenusa asociado a los datos del objeto t1 (triangulo1)
        
        System.out.println(t1.toString()); // Llamamos al toString para mostrar los datos
        
        
        
        
        
        
        
    }
    
}
