// Archivo: NodeProduct.java (Para separar del historial)
class NodeProduct {
    Product data;
    NodeProduct next;
    public NodeProduct(Product data) { this.data = data; this.next = null; }
}

public class MyLinkedList {
    private NodeProduct head;

    public boolean isEmpty() {
        return head == null;
    }

    public void insertAtEnd(Product p) {
        NodeProduct newNode = new NodeProduct(p);
        if (head == null) {
            head = newNode;
            return;
        }
        NodeProduct temp = head;
        while (temp.next != null) { temp = temp.next; }
        temp.next = newNode;
    }

    public boolean deleteByName(String name) {
        if (head == null) return false;
        if (head.data.name.equalsIgnoreCase(name)) {
            head = head.next;
            return true;
        }
        NodeProduct temp = head;
        while (temp.next != null && !temp.next.data.name.equalsIgnoreCase(name)) {
            temp = temp.next;
        }
        if (temp.next != null) {
            temp.next = temp.next.next;
            return true;
        }
        return false;
    }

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

    public Product getByIndex(int index) {
        NodeProduct temp = head;
        int count = 0;
        while (temp != null) {
            if (count == index) return temp.data;
            temp = temp.next;
            count++;
        }
        return null;
    }
}