public class Product {
    private int id;
    private String name;
    private double price;

    // Constructor
    public Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    // Display product info
    public void display() {
        System.out.println("ID: " + id +
                           " | Name: " + name +
                           " | Price: ₱" + price);
    }
}

