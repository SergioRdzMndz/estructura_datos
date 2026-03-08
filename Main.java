import java.util.*;
import javax.swing.*;

public class Main {
    // Estructura Circular (Puntos 8-13)
    static class CircularQueue {
        private Product.Station[] stations;
        private int front, rear, size;
        private final int capacity = 3;

        public CircularQueue() {
            stations = new Product.Station[capacity];
            front = rear = -1;
            size = 0;
        }

        public void enqueue(Product.Station s) {
            if (size == capacity) return;
            if (front == -1) front = 0;
            rear = (rear + 1) % capacity;
            stations[rear] = s;
            size++;
        }

        public Product.Station dequeue() {
            if (size == 0) return null;
            Product.Station s = stations[front];
            if (front == rear) { front = rear = -1; } 
            else { front = (front + 1) % capacity; }
            size--;
            return s;
        }

        @Override
        public String toString() {
            if (size == 0) return "Cola vacía.";
            StringBuilder sb = new StringBuilder("Estado de estaciones: [ ");
            for (int i = 0; i < size; i++) {
                sb.append(stations[(front + i) % capacity]).append(" ");
            }
            sb.append("]");
            return sb.toString();
        }
    }

    // MÉTODO REUTILIZABLE PARA VALIDAR ENTRADAS NUMÉRICAS (Punto 36)
    private static Integer getValidInt(String mensaje) {
        while (true) {
            String input = JOptionPane.showInputDialog(mensaje);
            if (input == null) return null; // El usuario canceló
            if (input.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Error: El campo no puede estar vacío.");
                continue;
            }
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Error: Ingrese solo números.");
            }
        }
    }

    public static void main(String[] args) {
        Queue<Person> waitingQueue = new LinkedList<>();
        Queue<Person> kitchenOrders = new LinkedList<>(); // Cola real de la cocina
        MyLinkedList catalog = new MyLinkedList();
        MyStack history = new MyStack();
        CircularQueue stations = new CircularQueue();
        int turnCounter = 101;
        int op = -1;

        // Inicialización original restaurada
        stations.enqueue(Product.Station.BEBIDAS);
        stations.enqueue(Product.Station.COMIDA_CALIENTE);
        stations.enqueue(Product.Station.SNACKS);

        catalog.insertAtEnd(new Product("Café", 25, Product.Station.BEBIDAS));
        catalog.insertAtEnd(new Product("Sandwich", 35, Product.Station.COMIDA_CALIENTE));
        catalog.insertAtEnd(new Product("Doritos", 18, Product.Station.SNACKS));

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
                case 1:
                    Person p = new Person();
                    p.setName(JOptionPane.showInputDialog("Nombre del cliente:"));
                    if (p.validar()) {
                        p.setTurn(turnCounter++);
                        waitingQueue.offer(p);
                    }
                    break;

                case 2:
                    if (!waitingQueue.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Esperando: " + waitingQueue + 
                            "\nSiguiente: " + waitingQueue.peek().show());
                    } else JOptionPane.showMessageDialog(null, "Cola vacía.");
                    break;

                case 3: // ATENDER (Punto 2, 3 y 6 de tus peticiones)
                    if (waitingQueue.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "No hay clientes.");
                        break;
                    }
                    
                    Person current = waitingQueue.peek();
                    Product selected = null;

                    // Ciclo para obligar a elegir producto (Punto 3 y 6)
                    while (selected == null) {
                        String menu = catalog.showCatalog() + "\n0. Cancelar atención";
                        Integer choice = getValidInt(menu + "\nSeleccione producto para: " + current.getName());
                        
                        if (choice == null || choice == 0) break; // El cliente se arrepintió
                        
                        selected = catalog.getByIndex(choice - 1);
                        if (selected == null) {
                            JOptionPane.showMessageDialog(null, "Opción fuera de rango.");
                        }
                    }

                    if (selected != null) {
                        current = waitingQueue.poll(); // Ahora sí lo sacamos de espera
                        current.setOrder(selected);
                        kitchenOrders.offer(current); // A la cocina
                        history.push(current); // Al historial
                        JOptionPane.showMessageDialog(null, "Pedido registrado.");
                    }
                    break;

                case 4: // DESHACER REAL (Punto 1)
                    if (!history.isEmpty()) {
                        Person removed = history.pop();
                        kitchenOrders.remove(removed); // ¡Se elimina de la cocina también!
                        JOptionPane.showMessageDialog(null, "Pedido de " + removed.getName() + " cancelado.");
                    } else JOptionPane.showMessageDialog(null, "Nada que deshacer.");
                    break;
                case 5: // REQUERIMIENTO 3: Consultar tope (Peek)
                    // Verificamos si la pila de historial tiene datos para evitar errores
                    if (!history.isEmpty()) {
                        // Peek nos permite ver los datos de la persona sin sacarla de la pila
                        Person lastPerson = history.peek(); 
                        JOptionPane.showMessageDialog(null, 
                        "ÚLTIMO PEDIDO REGISTRADO:\n" + lastPerson.complete());
                    } else {
                        JOptionPane.showMessageDialog(null, "El historial de pedidos está vacío.");
                    }
                    break;
                case 6: // PROCESAR ESTACIÓN (Punto 1)
                    if (kitchenOrders.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "No hay pedidos en cocina.");
                        break;
                    }
                    Product.Station st = stations.dequeue();
                    stations.enqueue(st);
                    JOptionPane.showMessageDialog(null, "Estación: " + st + "\n" + stations.toString());

                    if (kitchenOrders.peek().getOrder().station == st) {
                        Person ready = kitchenOrders.poll();
                        JOptionPane.showMessageDialog(null, "¡LISTO!\n" + ready.complete());
                    } else {
                        JOptionPane.showMessageDialog(null, "El pedido de " + kitchenOrders.peek().getName() + 
                            " requiere: " + kitchenOrders.peek().getOrder().station);
                    }
                    break;

                case 7: // REQUERIMIENTO 4: Mostrar catálogo
                    JOptionPane.showMessageDialog(null, catalog.showCatalog());
                    break;

                case 8: // REQUERIMIENTO 4: Agregar producto con validación
                    String name = JOptionPane.showInputDialog("Nombre del producto:");
                    if (name == null || name.trim().isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Error: El nombre no puede estar vacío.");
                        break;
                    }

                    String priceInput = JOptionPane.showInputDialog("Precio:");
                    Double price = null;
                    try {
                        price = Double.parseDouble(priceInput);
                    } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(null, "Error: El precio debe ser un número válido.");
                        break;
                    }

                    String[] options = {"BEBIDAS", "COMIDA_CALIENTE", "SNACKS"};
                    int selection = JOptionPane.showOptionDialog(null, "Seleccione categoría:", "Categoría",
                            JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);
                    
                    if (selection != -1) {
                        Product.Station category = Product.Station.values()[selection];
                        catalog.insertAtEnd(new Product(name, price, category));
                        JOptionPane.showMessageDialog(null, "Producto agregado correctamente.");
                    }
                    break;

                case 9: // REQUERIMIENTO 4: Eliminar
                    if (catalog.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "El catálogo ya está vacío.");
                    } else {
                        String del = JOptionPane.showInputDialog("Nombre del producto a eliminar:");
                        if (catalog.deleteByName(del)) {
                            JOptionPane.showMessageDialog(null, "Producto eliminado.");
                        } else {
                            JOptionPane.showMessageDialog(null, "Producto no encontrado.");
                        }
                    }
                    break;
                
                default:
                    JOptionPane.showMessageDialog(null, "Opción no válida.");
            }
        }
    }
}