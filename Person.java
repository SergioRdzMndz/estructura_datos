import javax.swing.*;

public class Person {

    // Atributos: lo que cada cliente "sabe" de sí mismo
    private String name;    // Su nombre
    private int turn;       // El numerito de su ticket
    private Product order;  // El producto que eligió comer

    // --- SETTERS (Para asignar valores) ---
    public void setName(String name) {
        this.name = name;
    }

    public void setTurn(int turn) {
        this.turn = turn;
    }

    public void setOrder(Product order) {
        this.order = order;
    }

    // --- GETTERS (Para obtener o leer los valores) ---
    public String getName() {
        return name;
    }

    public int getTurn() {
        return turn;
    }

    public Product getOrder() {
        return order;
    }

    // --- MÉTODOS ---

    // Muestra una versión corta (solo cliente y turno)
    public String show(){
        return "** Cliente : " + name + " | Turno: " + turn ;
    }

    // Muestra la información completa incluyendo qué pidió
    public String complete(){
        return "** Cliente : " + name + " | Turno: " + turn + " | Pedido: " + getOrder().name ;
    }

    // Revisa que el nombre no esté vacío antes de avanzar
    public boolean validar(){
        if (!name.isEmpty()){
            return true;
        }
        JOptionPane.showMessageDialog(null,"Campo vacio");
        return false;
    }

    // El método toString sirve para que cuando imprimas el objeto, no salgan códigos raros, sino el nombre y turno
    @Override
    public String toString(){
        return "** Cliente : " + name + " | Turno: " + turn + " **";
    }

}