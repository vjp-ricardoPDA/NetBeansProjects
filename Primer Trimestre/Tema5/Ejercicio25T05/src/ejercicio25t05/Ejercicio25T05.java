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
    
    public static int pedirInt() {
        //Metodo para la solicitud de un numero entero implementado en otros metodos
        Scanner entrada = new Scanner(System.in);
        int valor = 0;
        boolean valido;
        
        do {
            try {
                valor = entrada.nextInt();
                valido = true;
            } catch (InputMismatchException e) {
                System.out.println("El tipo de dato introducido no es numerico, vuelva a introducirlo");
                entrada.nextLine();
                valido = false;
            }
        } while (!valido);
        return valor;
    }

    public static double pedirDouble() {
        //la solicitud de un tipo de dato double que se utilizara mas adelante en otros metodos concretados
        Scanner entrada = new Scanner(System.in);
        double valor = 0;
        boolean valido;
        
        do {
            try {
                valor = entrada.nextDouble();
                valido = true;
            } catch (InputMismatchException e) {
                System.out.println("El tipo de dato introducido no es numerico, vuelva a introducirlo");
                entrada.nextLine();
                valido = false;
            }
        } while (!valido);
        return valor;
    }

    public static int solicitarAlmacenamiento() {
        //Solicitud concreta del almacenamiento por la condicion de ser multiplo de 5
        System.out.println("Introduzca el almacenamiento (tiene que ser multiplo de 5)");
        int valor = pedirInt();
        do {
            if (valor % 5 != 0) {
                System.out.println("El valor introducido no es multiplo de 5, vuela a itentarlo: ");
                valor = pedirInt();
            } else if (valor % 5 == 0) {
                System.out.println("El dato introducido es valido " + valor);
            }
        } while (valor % 5 != 0);
        
        
        return valor;
    }

    public static double controlMinimo() {
        //Metodo para el control del precio por condicion del minimo
        System.out.println("introduzca el precio (tiene que ser mayor que 0): ");
        double precio = 0;
        do {
            precio = pedirDouble();
            if (precio <= 0) {
                System.out.println("El precio no puede ser menor (o igual) que 0, vuelva a intentarlo");
            }
        } while (precio <= 0);
        return precio;
    }

    public static String seleccionarProcesador() {
        //metood para la seccion del procesador de una lista por defecto
        String seleccion = null;
        System.out.println("Seleccione uno de los siguientes procesadores: ");
        System.out.println("1- Intel core i3 18gen");
        System.out.println("2- AMD Ryzen 5 9600X");
        System.out.println("3- Intel Core Ultra 5 250K Plus");
        do {
            int opcion = pedirInt();

            switch (opcion) {
                case 1:
                    System.out.println("Ha seleccionado: Intel core i3 18gen");
                    seleccion = "Intel core i3 18gen";
                    break;
                case 2:
                    System.out.println("Ha seleccionado: AMD Ryzen 5 9600X");
                    seleccion = "AMD Ryzen 5 9600X";
                    break;
                case 3:
                    System.out.println("Ha seleccionado: Intel Core Ultra 5 250K Plus");
                    seleccion = "Intel Core Ultra 5 250K Plus";
                    break;
                default:
                    System.out.println("La opcion seleccionada no es posible");
            }
        } while (seleccion == null);
        return seleccion;
    }

    public static double pedirMonitor() {
        //Metodo concreto para la solicitud del monitos por condicion de pulgadas
        double monitor;
        System.out.println("Introduzca el tamaño del monitor (no puede ser menor de 14pulgadas: ");
        do {
            monitor = pedirDouble();
            if (monitor <= 14) {
                System.out.println("El tamaño introducido es menor o igual a 14 pulgadas, vuelva a introducirlo");
            }
        } while (monitor <= 14);
        return monitor;
    }

    public static String pedirTexto() {
        //Peticion de texto para los campos como modelo grafica o modelo raton que tiene que meter el usuario
        Scanner entrada = new Scanner(System.in);
        String text;
        System.out.println("Introduzca el texto: ");
        text = entrada.nextLine();
        return text;
    }

     public static Servidor crearServidor(char forma) {
        // Variables para los parametros de ordenador
        int ram;
        int almacenamiento;
        String modeloProcesador;
        String modeloGrafica;
        double precio;

        System.out.println("Introduce la memoria ram: ");
        ram = pedirInt();
        almacenamiento = solicitarAlmacenamiento();
        modeloProcesador = seleccionarProcesador();
        System.out.println("Introduzca el modelo de la Grafica: ");
        modeloGrafica = pedirTexto();
        precio = controlMinimo();

        double tamanioMonitor = pedirMonitor();
        System.out.println("Introduzca el modelo de su raton: ");
        String modeloRaton = pedirTexto();

        if (forma == 'P') { // Servidor Parametrizado
            Servidor s = new Servidor(tamanioMonitor, modeloRaton, ram, almacenamiento, modeloProcesador, modeloGrafica, precio);
            return s;
        } else { // Con el Constructor por defecto ('D')
            Servidor s = new Servidor();
            s.setRam(ram);
            s.setAlmacenamiento(almacenamiento);
            s.setModeloGrafica(modeloGrafica);
            s.setModeloProcesador(modeloProcesador);
            s.setPrecio(precio);
            s.setModeloRaton(modeloRaton);
            s.setTamanioMonitor(tamanioMonitor);
            return s;
        }
    }

    public static Portatil crearPortatil(char forma) {
        // Variables para los parametros de ordenador
        int ram;
        int almacenamiento;
        String modeloProcesador;
        String modeloGrafica;
        double precio;

        System.out.println("Introduce la memoria ram: ");
        ram = pedirInt();
        almacenamiento = solicitarAlmacenamiento();
        modeloProcesador = seleccionarProcesador();
        System.out.println("Introduzca el modelo de la Grafica: ");
        modeloGrafica = pedirTexto();
        precio = controlMinimo();

        System.out.println("Introduzca la marca: ");
        String marca = pedirTexto();
        System.out.println("Introduzca el tamaño de pantalla: ");
        double tamanioPantalla = pedirDouble();
        System.out.println("Introduzca el peso: ");
        double peso = pedirDouble();

        if (forma == 'P') { // Portatil Parametrizado
            Portatil p = new Portatil(marca, tamanioPantalla, peso, ram, almacenamiento, modeloProcesador, modeloGrafica, precio);
            return p;
        } else { // Con el Constructor por defecto ('D')
            Portatil p = new Portatil();
            p.setRam(ram);
            p.setAlmacenamiento(almacenamiento);
            p.setModeloProcesador(modeloProcesador);
            p.setModeloGrafica(modeloGrafica);
            p.setPrecio(precio);
            p.setMarca(marca);
            p.setTamanioPantalla(tamanioPantalla);
            p.setPeso(peso);
            return p;
        }
    }

    public static void main(String[] args) {
        // 2 Servidores con constructor parametrizado
        System.out.println("Servidor1: ");
        Servidor s1 = crearServidor('P');
        System.out.println("\n\nServidor2: ");
        Servidor s2 = crearServidor('P');

        // 2 Portatiles con constructor parametrizado
        System.out.println("\n\nPortatil1: ");
        Portatil p1 = crearPortatil('P');
        System.out.println("\n\nPortatil2: ");
        Portatil p2 = crearPortatil('P');

        // 1 Servidor con constructor por defecto
        System.out.println("\n\nServidor3: ");
        Servidor s3 = crearServidor('D');

        // 1 Portatil con constructor por defecto
        System.out.println("\n\nPortatil3: ");
        Portatil p3 = crearPortatil('D');

        // Mostrar los 6 objetos
        System.out.println("Servidor 1: " + s1);
        System.out.println("Servidor 2: " + s2);
        System.out.println("Servidor 3: " + s3);
        System.out.println("Portatil 1: " + p1);
        System.out.println("Portatil 2: " + p2);
        System.out.println("Portatil 3: " + p3);
    }
}