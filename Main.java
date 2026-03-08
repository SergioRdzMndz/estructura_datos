import javax.swing.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {

        Queue<Person> people = new LinkedList<>();

        int op = -1;
        int turnCounter = 101;

        List<Product> products = new ArrayList<>();

        var personServed = new Person();

        //Default products
        var Cafe = new Product("Café", 25, Product.Station.BEBIDAS);
        var Sandwich = new Product("Sandwich", 30, Product.Station.COMIDA_CALIENTE);
        var Doritos = new Product("Doritos", 18, Product.Station.SNACKS);
        var Chetos = new Product("Chetos", 18, Product.Station.SNACKS);


        products.add(Cafe);
        products.add(Sandwich);
        products.add(Doritos);
        products.add(Chetos);

        Queue<Product.Station> stations = new ArrayDeque<>();

        stations.offer(Product.Station.BEBIDAS);
        stations.offer(Product.Station.COMIDA_CALIENTE);
        stations.offer(Product.Station.SNACKS);

        Queue<Person> orders = new LinkedList<>();

        while (op != 0) {

            op = Integer.parseInt(JOptionPane.showInputDialog(// Shows the options
                      """
                      ***** CAFETERÍA UNIVERSITARIA ***** 
                      
                     1. Agregar cliente a turno. 
                     2. Ver cola de clientes. 
                     3. Atender siguiente cliente. 
                     4. Deshacer último pedido. 
                     5. Ver historial de pedidos. 
                     6. Procesar siguiente estación de preparación. 
                     7. Ver catálogo de productos. 8. Agregar producto al catálogo. 
                     8. Eliminar producto del catálogo. 
                     0. Salir.
                                          
                    """
            ));
            switch (op) {

                case 1:
                    Person person = new Person();
                    person.setName(JOptionPane.showInputDialog("Ingresa el nombre del cliente:"));
                    if (person.validar()) {
                        person.setTurn(turnCounter++);
                        people.offer(person);
                    }
                    break;

                case 2:
                    if (!people.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Clientes esperando:\n" + people);
                        if (!people.isEmpty()) {
                            JOptionPane.showMessageDialog(null, "Siguiente cliente a atender: " + people.peek().show());
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "Aún no hay clientes.");
                    }
                    break;

                case 3:

                    int s1 = products.size();

                    if (!people.isEmpty()) {

                        JOptionPane.showMessageDialog(null, "Atendiendo a: " + people.peek().show());
                        personServed = people.poll();

                        if (personServed != null) {
                            if (!people.isEmpty()) {

                                JOptionPane.showMessageDialog(null, "Siguiente cliente a atender: " + people.peek());
                            }

                            StringBuilder message = new StringBuilder("*** Menú ***\n");

                            for (int i = 0; i < s1; i++) {
                                message.append((i + 1)).append(". ").append(products.get(i)).append("\n");
                            }

                            int menuOpt = Integer.parseInt(JOptionPane.showInputDialog(message));

                            if (menuOpt - 1 >= 0 && menuOpt <= s1) {
                                personServed.setOrder(products.get(menuOpt - 1));

                                orders.offer(personServed);

                                JOptionPane.showMessageDialog(null,
                                        personServed.complete() +
                                                "\nPedido enviado a preparación.");
                            } else {
                                JOptionPane.showMessageDialog(null, "Opción no válida");
                            }
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "No hay clientes para atender.");
                    }
                    break;
                case 6:

                    if (orders.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "No hay pedidos para procesar.");
                        break;
                    }

                    Product.Station current = stations.poll();
                    stations.offer(current);

                    Person currentOrder = orders.peek();
                    if (currentOrder != null) {

                        if (currentOrder.getOrder().station == current) {

                            orders.poll();

                            JOptionPane.showMessageDialog(null,
                                    "Procesando estación: " + current +
                                            "\nPedido listo!\n" +
                                            currentOrder.complete());

                        } else {

                            JOptionPane.showMessageDialog(null,
                                    "Procesando estación: " + current +
                                            "\nEl pedido actual es para: " +
                                            currentOrder.getOrder().station);

                        }
                    }

                    break;
            }
        }
    }
}