public class BakeryItem {
    private String name;
    private double price;

    public BakeryItem(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    // Dropdown list (ComboBox) mein item ka naam aur price sahi dikhane ke liye
    @Override
    public String toString() {
        return name + " (Rs. " + price + ")";
    }
}