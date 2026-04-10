import java.util.*;
import javax.swing.*;

public class Main {
    // Esta función sirve para que el programa no "explote" si el usuario mete letras en vez de números
    private static Integer getValidInt(String mensaje) {
        while (true) {
            String input = JOptionPane.showInputDialog(mensaje);
            if (input == null) return null; // Si el usuario da "Cancelar"
            if (input.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Error: El campo no puede estar vacío.");
                continue;
            }
            try {
                return Integer.parseInt(input.trim()); // Intentamos convertir el texto a número
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Error: Ingrese un número entero válido.");
            }
        }
    }

    // Igual que la anterior, pero para cuando necesitamos decimales (como en los precios)
    private static Double getValidDouble(String mensaje) {
        while (true) {
            String input = JOptionPane.showInputDialog(mensaje);
            if (input == null) return null;
            if (input.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Error: El precio no puede estar vacío.");
                continue;
            }
            try {
                return Double.parseDouble(input.trim());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Error: Ingrese un precio válido (ej: 25.50).");
            }
        }
    }

    public static void main(String[] args) {
        // --- AQUÍ PREPARAMOS NUESTRAS ESTRUCTURAS DE DATOS ---
        
        // La fila de gente que llega a la cafetería (Primero en llegar, primero en ser atendido)
        Queue<Person> waitingQueue = new LinkedList<>();
        // Los pedidos que ya pasaron a la cocina
        Queue<Person> kitchenOrders = new LinkedList<>(); 
        // El menú de comida (una Lista Enlazada)
        MyLinkedList catalog = new MyLinkedList();
        // El historial para poder "deshacer" (una Pila: el último que entra es el primero que sale)
        MyStack history = new MyStack();
        // Las estaciones (Bebidas, Comida, etc.) que van dando vueltas
        CircularQueue stations = new CircularQueue();
        
        int turnCounter = 101; // Para dar tickets (101, 102, 103...)
        int op = -1;

        // Metemos las estaciones a la cola circular
        stations.enqueue(Product.Station.BEBIDAS);
        stations.enqueue(Product.Station.COMIDA_CALIENTE);
        stations.enqueue(Product.Station.SNACKS);

        // Agregamos unos productos por defecto para que el catálogo no esté vacío al inicio
        catalog.insertAtEnd(new Product("Café", 25, Product.Station.BEBIDAS));
        catalog.insertAtEnd(new Product("Sandwich", 35, Product.Station.COMIDA_CALIENTE));
        catalog.insertAtEnd(new Product("Doritos", 18, Product.Station.SNACKS));

        // El bucle principal del menú
        while (op != 0) {
            Integer input = getValidInt("""
                    ***** CAFETERÍA UNIVERSITARIA *****
                    1. Agregar cliente.
                    2. Ver cola de espera.
                    3. Atender cliente (Pedido).
                    4. Deshacer último pedido.
                    5. Ver último pedido.
                    6. Procesar estación (Circular).
                    7. Ver catálogo.
                    8. Agregar producto.
                    9. Eliminar producto.
                    0. Salir.
                    """);

            if (input == null || input == 0) { op = 0; continue; }
            op = input;

            switch (op) {
                case 1: // REGISTRAR CLIENTE
                    String nombreInput = JOptionPane.showInputDialog("Nombre del cliente:");
                    if (nombreInput == null) break; 
                    if (nombreInput.trim().isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Error: El nombre no puede estar vacío.");
                        break; 
                    }
                    Person p = new Person();
                    p.setName(nombreInput.trim());
                    p.setTurn(turnCounter++); // Le asignamos su turno y sumamos 1 al contador
                    waitingQueue.offer(p); // Se va a la cola de espera
                    JOptionPane.showMessageDialog(null, "Cliente " + p.getName() + " agregado con turno " + p.getTurn());
                    break;

                case 2: // VER QUIÉN SIGUE
                    if (!waitingQueue.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Esperando: " + waitingQueue + 
                            "\nSiguiente en la fila: " + waitingQueue.peek().show());
                    } else JOptionPane.showMessageDialog(null, "No hay nadie en la fila.");
                    break;

                case 3: // TOMAR PEDIDO
                    if (waitingQueue.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "No hay clientes por atender.");
                        break;
                    }
                    
                    Person current = waitingQueue.peek(); // Vemos quién es el primero sin sacarlo todavía
                    Product selected = null;

                    // Mostramos el catálogo para que elija algo
                    while (selected == null) {
                        String menu = catalog.showCatalog() + "\n0. Cancelar atención";
                        Integer choice = getValidInt(menu + "\n¿Qué va a llevar " + current.getName() + "?");
                        
                        if (choice == null || choice == 0) break; 
                        
                        selected = catalog.getByIndex(choice - 1); // Buscamos el producto en la lista
                        if (selected == null) {
                            JOptionPane.showMessageDialog(null, "Esa opción no existe.");
                        }
                    }

                    if (selected != null) {
                        current = waitingQueue.poll(); // Ahora sí lo sacamos de la fila de espera
                        current.setOrder(selected); // Le asignamos su comida
                        kitchenOrders.offer(current); // Lo mandamos a la fila de la cocina
                        history.push(current); // Lo guardamos en la Pila por si nos equivocamos y hay que borrarlo
                        JOptionPane.showMessageDialog(null, "Pedido enviado a cocina.");
                    }
                    break;

                case 4: // EL BOTÓN DE "CONTROL + Z" (DESHACER)
                    if (!history.isEmpty()) {
                        // Al usar pop() en la Pila, sacamos el último pedido que se hizo
                        Person removed = history.pop();
                        kitchenOrders.remove(removed); // También lo quitamos de la cocina
                        JOptionPane.showMessageDialog(null, "Se canceló el pedido de: " + removed.getName());
                    } else JOptionPane.showMessageDialog(null, "No hay nada que deshacer.");
                    break;

                case 5: // REVISAR EL TOPE DE LA PILA
                    if (!history.isEmpty()) {
                        // peek() nos deja ver el último sin borrarlo del historial
                        Person lastPerson = history.peek(); 
                        JOptionPane.showMessageDialog(null, "ÚLTIMO PEDIDO:\n" + lastPerson.complete());
                    } else {
                        JOptionPane.showMessageDialog(null, "Historial vacío.");
                    }
                    break;

                case 6: // MOVER LAS ESTACIONES (COLA CIRCULAR)
                    if (kitchenOrders.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "La cocina está libre, no hay pedidos.");
                        break;
                    }
                    // Sacamos la estación de adelante y la pasamos atrás (así gira la cola)
                    Product.Station st = stations.dequeue();
                    stations.enqueue(st);
                    JOptionPane.showMessageDialog(null, "Cambiando a estación: " + st);

                    // Si el pedido que sigue en la cocina es de esta estación, ¡se entrega!
                    if (kitchenOrders.peek().getOrder().station == st) {
                        Person ready = kitchenOrders.poll();
                        JOptionPane.showMessageDialog(null, "¡PEDIDO LISTO!\n" + ready.complete());
                    } else {
                        // Si no coincide, el cliente tiene que seguir esperando a que su estación gire
                        JOptionPane.showMessageDialog(null, "El pedido de " + kitchenOrders.peek().getName() + 
                            " todavía no sale porque está en: " + kitchenOrders.peek().getOrder().station);
                    }
                    break;

                case 7: // VER EL MENÚ
                    JOptionPane.showMessageDialog(null, catalog.showCatalog());
                    break;

                case 8: // AGREGAR COSAS NUEVAS AL MENÚ (LISTA ENLAZADA)
                    String name = JOptionPane.showInputDialog("Nombre del nuevo producto:");
                    if (name == null) break; 
                    if (name.trim().isEmpty()) {
                        JOptionPane.showMessageDialog(null, "El nombre es obligatorio.");
                        break;
                    }

                    Double price = getValidDouble("¿Cuánto va a costar?");
                    if (price == null) break;

                    String[] options = {"BEBIDAS", "COMIDA_CALIENTE", "SNACKS"};
                    int selection = JOptionPane.showOptionDialog(null, "Donde se prepara:", "Estación",
                            JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);
                    
                    if (selection != -1) {
                        Product.Station category = Product.Station.values()[selection];
                        catalog.insertAtEnd(new Product(name, price, category)); // Se va al final de la lista
                        JOptionPane.showMessageDialog(null, "Producto guardado.");
                    }
                    break;

                case 9: // QUITAR PRODUCTOS DEL MENÚ
                    if (catalog.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "No hay nada que borrar.");
                    } else {
                        String del = JOptionPane.showInputDialog("Nombre del producto a borrar:");
                        if (del == null) break; 
                        if (del.trim().isEmpty()) {
                            JOptionPane.showMessageDialog(null, "Operación cancelada.");
                            break;
                        }

                        // Buscamos por nombre en la lista y si existe, lo borramos
                        if (catalog.deleteByName(del.trim())) {
                            JOptionPane.showMessageDialog(null, "Se eliminó correctamente.");
                        } else {
                            JOptionPane.showMessageDialog(null, "No encontré ese producto.");
                        }
                    }
                    break;
                
                default:
                    JOptionPane.showMessageDialog(null, "Opción inválida, intenta de nuevo.");
            }
        }
    }
}