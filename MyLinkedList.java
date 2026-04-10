// Esta clase es como el "eslabón" de una cadena; guarda el producto y apunta al siguiente
class NodeProduct {
    Product data;
    NodeProduct next;
    
    public NodeProduct(Product data) { 
        this.data = data; 
        this.next = null; 
    }
}

public class MyLinkedList {
    private NodeProduct head; // La "cabeza" o el inicio de nuestra lista de productos

    // Para saber si el menú no tiene ni un solo producto
    public boolean isEmpty() {
        return head == null;
    }

    // Método para agregar un producto al final de la lista
    public void insertAtEnd(Product p) {
        NodeProduct newNode = new NodeProduct(p);
        
        // Si la lista está vacía, el nuevo producto se vuelve el primero (la cabeza)
        if (head == null) {
            head = newNode;
            return;
        }
        
        // Si ya hay cosas, recorremos la lista hasta llegar al último eslabón
        NodeProduct temp = head;
        while (temp.next != null) { 
            temp = temp.next; 
        }
        // Cuando encontramos el final, lo conectamos con el nuevo
        temp.next = newNode;
    }

    // Método para borrar un producto buscando su nombre
    public boolean deleteByName(String name) {
        if (head == null) return false;
        
        // Caso especial: si el que queremos borrar es el primero de la lista
        if (head.data.name.equalsIgnoreCase(name)) {
            head = head.next; // Movemos la cabeza al segundo lugar y el primero desaparece
            return true;
        }
        
        // Buscamos el producto en el resto de la lista
        NodeProduct temp = head;
        while (temp.next != null && !temp.next.data.name.equalsIgnoreCase(name)) {
            temp = temp.next;
        }
        
        // Si lo encontramos, "saltamos" el nodo para sacarlo de la cadena
        if (temp.next != null) {
            temp.next = temp.next.next;
            return true;
        }
        return false;
    }

    // Crea un texto largo con todos los productos numerados para mostrar en pantalla
    public String showCatalog() {
        if (head == null) return "El catálogo está vacío.";
        
        StringBuilder sb = new StringBuilder("*** CATÁLOGO DE PRODUCTOS ***\n");
        NodeProduct temp = head;
        int i = 1;
        while (temp != null) {
            sb.append(i).append(". ").append(temp.data.toString()).append("\n");
            temp = temp.next;
            i++;
        }
        return sb.toString();
    }

    // Sirve para obtener un producto sabiendo su posición (ej: el producto número 2)
    public Product getByIndex(int index) {
        NodeProduct temp = head;
        int count = 0;
        // Caminamos por la lista contando pasos hasta llegar al índice que queremos
        while (temp != null) {
            if (count == index) return temp.data;
            temp = temp.next;
            count++;
        }
        return null; // Si no existe esa posición (fuera de rango), mandamos nada
    }
}