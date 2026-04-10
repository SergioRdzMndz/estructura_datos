public class CircularQueue {
    private Product.Station[] stations; // Arreglo para guardar las estaciones (Bebidas, Comida, etc.)
    private int front, rear, size;      // Índices para saber dónde empieza y termina la cola
    private final int capacity = 3;     // Capacidad fija de 3 estaciones

    public CircularQueue() {
        stations = new Product.Station[capacity];
        front = rear = -1; // -1 significa que la cola está totalmente vacía
        size = 0;
    }

    // Método para meter una estación a la cola
    public void enqueue(Product.Station s) {
        if (size == capacity) return; // Si ya está llena, no hacemos nada (evita errores)
        
        if (front == -1) front = 0; // Si es el primer elemento, ponemos el inicio en 0
        
        // El "truco" de la cola circular: el operador % hace que si llegamos al final, salte al inicio
        rear = (rear + 1) % capacity;
        stations[rear] = s;
        size++;
    }

    // Método para sacar la estación que sigue (la que está al frente)
    public Product.Station dequeue() {
        if (size == 0) return null; // Si no hay nada, regresamos null
        
        Product.Station s = stations[front];
        
        // Si solo había un elemento, después de sacarlo reseteamos todo a -1
        if (front == rear) {
            front = rear = -1;
        } else {
            // Movemos el frente a la siguiente posición usando el salto circular (%)
            front = (front + 1) % capacity;
        }
        size--;
        return s;
    }

    // Para saber si nos quedamos sin estaciones
    public boolean isEmpty() {
        return size == 0;
    }

    // Este método sirve para imprimir de forma bonita la cola en los mensajes de pantalla
    @Override
    public String toString() {
        if (size == 0) return "Cola vacía.";
        StringBuilder sb = new StringBuilder("Estado de estaciones: [ ");
        
        // Recorremos desde el frente hasta completar el tamaño actual
        for (int i = 0; i < size; i++) {
            // Usamos % para no salirnos del arreglo mientras recorremos
            sb.append(stations[(front + i) % capacity]).append(" ");
        }
        sb.append("]");
        return sb.toString();
    }
}