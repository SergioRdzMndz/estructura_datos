public class Product {

    String name;
    double price;
    Station station;

    public Product(){
    }

    public Product(String name, double price, Station station){
        this.name = name;
        this.price = price;
        this.station = station;
    }

    @Override
    public String toString(){
        return name + " ...... $" + price;
    }

    public enum Station{
        BEBIDAS,
        COMIDA_CALIENTE,
        SNACKS
    }
}

