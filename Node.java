public class Node {
    Person data; // Ahora guardamos a la persona completa
    Node next;

    public Node(Person data) {
        this.data = data;
        this.next = null;
    }
}