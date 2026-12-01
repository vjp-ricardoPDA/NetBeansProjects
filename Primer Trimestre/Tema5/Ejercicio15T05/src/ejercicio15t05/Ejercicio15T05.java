package ejercicio15t05;

/**
 *
 * @author alumno
 */
public class Ejercicio15T05 {

    /*
    Ejercicio 15.- Diseña una clase Dirección con los atributos calle, número, piso y ciudad. A continuación, diseña una clase Empleado con los atributos nombre 
    (de tipo String), salario (de tipo int) y dirección (de tipo Dirección).
    • Para probar la funcionalidad de las clases creadas crea una clase Test donde crees 3 direcciones y luego crea tres empleados, 
    asignándoles una de las direcciones anteriormente creadas. Por último, crea un método que muestre los datos de cada empleado creado:
        EMPLEADO 1:
            Nombre: XXX
            Salario: XXX
            Dirección:
            Calle:XXX
            Número: XXX
            Piso: XXX
            Ciudad: XXX
    */
    
    
    public static void main(String[] args) {
        Direccion d1 = new Direccion("Av los arroces", 7, 3, "Caceres"); //Creamos las 3 direcciones
        Direccion d2 = new Direccion("Plaza del Ahorro", 4, 2, "Plasencia");
        Direccion d3 = new Direccion("Calle pintor Barjola", 10, 1, "Badajoz");
        
        Empleado e1 = new Empleado("Maria", 21000, d1); //creamos los 3 empleados
        Empleado e2 = new Empleado("Pedro", 20000, d2);
        Empleado e3 = new Empleado("Angel", 22000, d3);
        
        System.out.println("Empleado 1: " + e1.toString()); //mostramos los 3 empleados con los toString de cada uno
        System.out.println("\n\n\nEmpleado 2: " + e2.toString());
        System.out.println("\n\n\nEmpleado 3: " + e3.toString());
        
                
        
    }
    
}
