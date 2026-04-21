import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Menu {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Validaciones v = new Validaciones();
        Metodos m = new Metodos();

        Queue<ObjCliente> cola = new LinkedList<>();
        Queue<ObjCliente> atendidos = new LinkedList<>();

        boolean seguir = true;
        int opt = 0;

        while (seguir) {

            System.out.println("----- BANCO: GESTIÓN DE TURNOS -----");
            System.out.println("1. Llegada de cliente");
            System.out.println("2. Atender cliente");
            System.out.println("3. Ver siguiente cliente");
            System.out.println("4. Ver cola actual");
            System.out.println("5. Mostrar turnos");
            System.out.println("6. Salir");
            System.out.println("-------------------------------------");
            System.out.print("Ingrese la opción deseada: ");

            opt = v.ValidarEntero(sc);
            sc.nextLine();

            switch (opt) {
                case 1:
                    cola = m.encolarCliente(cola);
                    break;
                case 2:
                    cola = m.desencolarCliente(cola, atendidos);
                    break;
                case 3:
                    m.verSiguiente(cola);
                    break;
                case 4:
                    m.verCola(cola);
                    break;
                case 5: 
                    m.mostrarTurnos(cola, atendidos);
                    break;
                case 6:
                    seguir = false;
                    System.out.println("-------------------------------------");
                    System.out.println("Saliendo...");
                    System.out.println("-------------------------------------");
                    break;

                default:
                    System.out.println("-------------------------------------");
                    System.out.println("Opción no válida");
                    System.out.println("-------------------------------------");
                    break;
            }
        }

    }

}
