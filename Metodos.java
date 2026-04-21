import java.time.LocalTime;
import java.util.Queue;
import java.util.Scanner;

public class Metodos {

    Scanner sc = new Scanner(System.in);

    // Contador para generar turnos.
    int contador = 1;

    public Queue<ObjCliente> encolarCliente(Queue<ObjCliente> cola) {

        String nombre;
        String tipo;

        System.out.print("Nombre: ");
        nombre = sc.nextLine();

        System.out.print("Tipo de servicio: ");
        tipo = sc.nextLine();

        // Genera un ID único y lo incrementa.
        int id = contador++;
        String hora = LocalTime.now().toString();

        // Crea el objeto cliente (no atendido aún).
        ObjCliente cliente = new ObjCliente(id, nombre, tipo, hora, false);

        cola.offer(cliente);

        System.out.println("-------------------------------------");
        System.out.println("Cliente agregado correctamente.");
        System.out.println("-------------------------------------");

        return cola;

    }

    public Queue<ObjCliente> desencolarCliente(Queue<ObjCliente> cola, Queue<ObjCliente> atendidos) {

        // Validación sino hay más clientes.
        if (cola.isEmpty()) {
            System.out.println("-------------------------------------");
            System.out.println("No hay clientes para atender.");
            System.out.println("-------------------------------------");
            return cola;
        }

        // Extrae el primer cliente
        ObjCliente cliente = cola.poll();

        // Marca como atendido
        cliente.setAtendido(true);

        // Lo pasa a la cola de atendidos
        atendidos.offer(cliente);

        System.out.println("-------------------------------------");
        System.out.println("Atendiendo a: " + cliente.getNombre());
        System.out.println("-------------------------------------");

        return cola;
    }

    public void verSiguiente(Queue<ObjCliente> cola) {

        // Verifica si la cola está vacía.
        if (cola.isEmpty()) {
            System.out.println("-------------------------------------");
            System.out.println("No hay clientes para atender.");
            System.out.println("-------------------------------------");

            // Muestra el primer cliente en la cola sin sacarlo.
        } else {
            System.out.println("-------------------------------------");
            System.out.println("El siguiente es: " + cola.peek().getNombre());
            System.out.println("-------------------------------------");
        }
    }

    public void verCola(Queue<ObjCliente> cola) {

        if (cola.isEmpty()) {
            System.out.println("-------------------------------------");
            System.out.println("Cola vacía.");
            System.out.println("-------------------------------------");
        } else {
            // Recorre la cola y muestra cada cliente.
            for (ObjCliente c : cola) {
                System.out.println(c);

            }
        }
    }

    public void mostrarTurnos(Queue<ObjCliente> cola, Queue<ObjCliente> atendidos) {

        System.out.println("\n-------- ATENDIDOS --------");

        if (atendidos.isEmpty()) {
            System.out.println("No hay clientes atendidos.");
        } else {
            for (ObjCliente c : atendidos) {
                System.out.println(c);
            }
        }

        System.out.println("\n-------- PENDIENTES --------");

        if (cola.isEmpty()) {
            System.out.println("No hay clientes en espera.");
            System.out.println("-------------------------------------");
        } else {
            for (ObjCliente c : cola) {
                System.out.println(c);
            }
        }
    }

}
