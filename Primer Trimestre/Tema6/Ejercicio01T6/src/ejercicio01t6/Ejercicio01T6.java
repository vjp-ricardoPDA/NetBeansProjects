package ejercicio01t6;

/**
 *
 * @author alumno
 */
public class Ejercicio01T6 {
    /*
    Ejercicio 1. – Realiza un programa en JAVA, orientado a objetos, en el que crees una clase llamada Calculadora que contenga un
    atributo numero y el método abstracto realizarOperacion.
    • Implementa las siguientes clases, las cuales heredan de Calculadora:
        • Suma: Tiene un atributo llamado sumando. El método realizarOperacion calcula la
            suma de los atributos sumando y numero y muestra el resultado por pantalla.
        • Multiplicacion: Tiene un atributo llamado multiplicador. El método realizarOperacion
            calcula la mutliplicación de los atributos multiplicador y numero y muestra el resultado por pantalla.
        • Potencia: Tiene un atributo llamado exponente. El método realizarOperacion calcula la
            potenica de numero elevado a exponente y muestra el resultado por pantalla.
    Crea una clase Test en la que instancies un objeto de cada subclase implementada anteriormente y pruebes el método
    realizarOperacion de cada objeto.
    • Posteriormente, utiliza el polimorfismo para crear cada uno de los objetos a partir de la superclase 
    Calculadora y prueba los métodos implementados nuevamente.

    */
    public static void main(String[] args) {
        //Variables para modificaciones mas rapidas
        int vCalculadora = 5;
        int vObjetos = 6;
        
        //Objetos como ellos mismos
        System.out.println("Declaracion de los objetos como son (Suma Multiplicacion y potencia)");
        Suma s1 = new Suma(vCalculadora,vObjetos);
        Multiplicacion m1 = new Multiplicacion(vCalculadora, vObjetos);
        Potencia p1 = new Potencia(vCalculadora,vObjetos);
        
        System.out.println("\tLasuma de " + vCalculadora + " y " + vObjetos + " es: " + s1.realizarOperacion());
        System.out.println("\tLamultilplicacion de " + vCalculadora + " y " + vObjetos + " es: " + m1.realizarOperacion());
        System.out.println("\tLapotencia de " + vCalculadora + " y " + vObjetos + " es: " + p1.realizarOperacion());
        
        
        //Polimorfismo
        System.out.println("\n\nDeclaracion de los objetos como Calculadoras no como Suma Multiplicacion o Potencia ");
        Calculadora c1 = new Suma(vCalculadora, vObjetos);
        Calculadora c2 = new Multiplicacion(vCalculadora, vObjetos);
        Calculadora c3 = new Potencia(vCalculadora, vObjetos);
        
        System.out.println("\tLasuma de " + vCalculadora + " y " + vObjetos + " es: " + c1.realizarOperacion());
        System.out.println("\tLamultilplicacion de " + vCalculadora + " y " + vObjetos + " es: " + c2.realizarOperacion());
        System.out.println("\tLapotencia de " + vCalculadora + " y " + vObjetos + " es: " + c3.realizarOperacion());
        
        
        
        
        
        
        
        
        
        
        
    }
    
}
