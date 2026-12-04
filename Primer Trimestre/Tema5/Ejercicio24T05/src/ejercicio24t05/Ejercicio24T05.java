package ejercicio24t05;

/**
 *
 * @author alumno
 */
public class Ejercicio24T05 {

    /*
    Ejercicio 24.- Se plantea desarrollar un programa Java que permita la gestión de una empresa agroalimentaria que trabaja con 
    tres tipos de productos: productos frescos, productos refrigerados y productos congelados.
    
    • Todos los productos llevan esta información común: fecha de caducidad y número de lote.
    • A su vez, cada tipo de producto lleva alguna información específica:
        • i. Los productos frescos deben llevar la fecha de envasado y el país de origen.
        • ii. Los productos refrigerados deben llevar el código del organismo de supervisión alimentaria.
        • iii.Los productos congelados deben llevar la temperatura de congelación recomendada.
    • Crear el código de las clases Java implementando una relación de herencia desde la superclase
        Producto hasta las subclases ProductoFresco, ProductoRefrigerado y ProductoCongelado.
    • Cada clase debe disponer de constructor y permitir establecer (set) y recuperar (get) el valor de sus atributos y tener un método que 
    permita mostrar la información del objeto.
    • Crear una clase Test con el método main donde se cree un objeto de cada tipo y se muestren los datos de cada uno de los objetos creados.
    */
    public static void main(String[] args) {
        //Creacion de los objetos (los dos primeros atributos que se introducen por parametros pertenecen a General, los heredan y son comunes a los 3 tipos)
        Fresco f1 = new Fresco("05/01/2027", 123579, "03/11/2026", "France");
        Congelado c1 = new Congelado ("08/09/2030", 138951, -5.1);
        Refrigerado r1 = new Refrigerado("03/03/2026", 159634, 18967301);
        
        //Llamada a los toString de los 3 metodos (los 3 llaman internamente al toStringo de su padre)
        System.out.println("Datos del Producto Fresco: " + f1);        
        System.out.println("Datos del Producto Congelado: " + c1);
        System.out.println("Datos del Producto Refrigerado: " + r1);
        
    }
    
}
