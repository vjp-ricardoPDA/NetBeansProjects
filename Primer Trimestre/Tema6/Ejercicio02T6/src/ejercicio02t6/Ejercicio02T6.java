package ejercicio02t6;

/**
 *
 * @author alumno
 */
public class Ejercicio02T6 {

    /*
    • Ejercicio 2. – Desarrolla un programa en JAVA, orientado a objetos, en el que crees una clase llamada Persona que contenga un atributo nombre y el método abstracto saludar. 
    Crea también las clases Profesor (hereda de Persona y tiene el atributo especialidad) y Alumno (hereda de Persona y tiene el atributo grupo).
    • Dependiendo del tipo de persona (profesor o alumno) el método saludar devolverá un String con un saludo del tipo 
        “Hola, soy el alumno … y estoy en el grupo de …) o bien “Hola, soy el profesor… y soy de la especialidad de …).
    • Crea una clase Test en la que instancies un objeto de cada subclase implementada anteriormente y pruebes el método saludar de cada objeto.
    • Posteriormente, utiliza el polimorfismo para crear cada uno de los objetos a partir de la superclase Persona y prueba los métodos implementados nuevamente.
    */
    public static void main(String[] args) {
        //Objetos como su tipo de dato propio
        System.out.println("Objetos con el tipo de datos propio");
        Profesor p1 = new Profesor("Lengua", "Maria");
        Alumno a1 = new Alumno("1- Bachillerato", "Raul");
        
        System.out.println(p1.saludar());
        System.out.println(a1.saludar());
        
        //Tipos de datos distitnos a la instanciacion
        System.out.println("\n\nObjetos de la super clase con tipo de dato de la hija");
        Persona per1 = new Profesor("Dibujo Tecnico", "Alberto");
        Persona per2 = new Alumno("2- Bachillerato", "Juan");
        
        System.out.println(per1.saludar());
        System.out.println(per2.saludar());
        
        
        
        
    }
    
}
