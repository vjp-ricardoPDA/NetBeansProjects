package ejercicio25t05;

/**
 *
 * @author alumno
 */

import java.util.Scanner;
import java.util.InputMismatchException;
public class Ejercicio25T05 {

    /*
    Ejercicio 25.- Realiza un programa en JAVA que constará de las siguientes clases:
        Ordenador, Servidor (hereda de Ordenador), Portátil (hereda de Ordenador) y Test contiene el metodo main y otros métodos estáticos.
    • La superclase Ordenador contiene los siguientes atributos: cantidad de memoria RAM, capacidad del disco duro, modelo de procesador,
        modelo de tarjeta gráfica y precio. A la hora de que el usuario cree un objeto, en la clase Test, deberemos controlar que la capacidad del disco duro 
        sea múltiplo de 5, el modelo de procesador lo permitirá elegir entre una lista, y el precio siempre sea mayor que 0.
    • La subclase Servidor contiene los siguientes atributos: tamaño del monitor, modelo de teclado y modelo de ratón. 
        A la hora de que el usuario cree un objeto, en la clase Test, deberemos controlar que el tamaño del monitor sea mayor que 14.
        (en caso de que el usuario no lo cumpla deberemos volvérselo a pedir, tantas veces como sea necesario.)
    • La subclase Portátil contiene los siguientes atributos: marca, tamaño de pantalla y peso.
    • La clase Test contendrá los métodos estáticos necesarios para controlar que el usuario introduzca los datos correctos. Además, contiene el método main 
        donde se crearán 2 objetos de la clase Servidor y 2 de la clase Portátil mediante un constructor que reciba los parámetros.
        También se crearán 1 objetos de la clase Servidor y 1 de la clase Portátil mediante el constructor por defecto, por lo que necesitarás llamar
        posteriormente a los métodos “establecer…” para asignar los valores que te indique el usuario a los atributos del objeto.
    • Por último, muestra los datos de los 6 objetos creados.

    */
    
    public static int pedirNum (){
        Scanner entrada = new Scanner(System.in);
        int valor = 0;
        boolean valido;
        
        do {
            try{
                valor = entrada.nextInt();
                valido = true;
            } catch (InputMismatchException e){
                System.out.println("El tipo de dato introducido no es numerico, vuelva a introducirlo");
                entrada.nextLine();
                valido = false;
            }
        }while (valido == false);
        
        return valor;
    }
    public static void verificarAlmacenamiento(int valor){
        
    }
    public static void main(String[] args) {
        int hola = pedirNum();
        System.out.println("su numero es: " + hola);
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
    }
    
}
