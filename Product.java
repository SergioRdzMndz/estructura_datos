public class Product {

    // Atributos básicos de cualquier producto del menú
    String name;      // El nombre (ej: Café, Sandwich)
    double price;     // El costo
    Station station;  // En qué estación se prepara (Bebidas, Comida, etc.)

    // Constructor vacío (por si acaso se necesita crear un objeto sin datos al inicio)
    public Product(){
    }

    // Constructor principal para llenar los datos de un solo golpe al crear el producto
    public Product(String name, double price, Station station){
        this.name = name;
        this.price = price;
        this.station = station;
    }

    // El toString para que el catálogo se vea ordenado como un recibo real
    @Override
    public String toString(){
        return name + " ...... $" + price;
    }

    // El Enum es como una lista cerrada de opciones. 
    // Esto evita que alguien escriba "bebida" en minúsculas o "jugos", 
    // obligando a usar solo estas tres categorías oficiales.
    public enum Station{
        BEBIDAS,
        COMIDA_CALIENTE,
        SNACKS
    }
}