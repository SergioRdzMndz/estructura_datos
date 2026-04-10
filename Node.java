public class Node {
    Person data; // Aquí guardamos toda la información del cliente (nombre, turno y su pedido)
    Node next;   // Este es el "puntero" o flecha que nos dice quién está debajo en la pila

    public Node(Person data) {
        this.data = data;
        this.next = null; // Al crear un nodo nuevo, todavía no apunta a nadie
    }
}