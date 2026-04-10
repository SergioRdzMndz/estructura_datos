public class MyStack {
    private Node top; // El "tope" de la pila, es decir, el último pedido que se registró

    public MyStack() {
        this.top = null; // Al principio la pila está vacía, no hay historial
    }

    // Para revisar si no hay ningún pedido en el historial
    public boolean isEmpty() {
        return top == null;
    }

    // Método para "apilar" (meter) un pedido hasta arriba de la pila
    public void push(Person person) {
        Node newNode = new Node(person);
        if (isEmpty()) {
            top = newNode; // Si es el primero, él se convierte en el tope
        } else {
            // El nuevo nodo apunta hacia abajo, al que antes era el tope
            newNode.next = top;
            // Ahora el nuevo nodo es el que queda hasta arriba
            top = newNode;
        }
    }

    // Método para sacar el último pedido (el que está arriba de todo)
    public Person pop() {
        if (isEmpty()) return null; // Si está vacía, no hay nada que sacar
        
        Person person = top.data; // Guardamos los datos del que vamos a quitar
        top = top.next;           // El que estaba abajo ahora pasa a ser el nuevo tope
        return person;            // Devolvemos a la persona que quitamos (útil para "Deshacer")
    }

    // Sirve para ver quién está en el tope sin quitarlo de la pila
    public Person peek() {
        if (isEmpty()) return null;
        return top.data;
    }
}