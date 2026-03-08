import javax.swing.*;

public class Person {

    private String name;
    private int turn;
    private Product order;

    //Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setTurn(int turn) {
        this.turn = turn;
    }

    public void setOrder(Product order) {
        this.order = order;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getTurn() {
        return turn;
    }

    public Product getOrder() {
        return order;
    }

    // Methods
   public String show(){
        return "** Cliente : " + name + " | Turno: " + turn ;
   }

   public String complete(){
       return "** Cliente : " + name + " | Turno: " + turn + " | Pedido: " + getOrder().name ;
   }



    public boolean validar(){
        if (!name.isEmpty()){
            return true;
        }
        JOptionPane.showMessageDialog(null,"Campo vacio");
        return false;
    }

    @Override
    public String toString(){
        return "** Cliente : " + name + " | Turno: " + turn + " **";
    }

}
