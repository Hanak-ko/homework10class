public abstract class StoreItems {
    protected String name;
    protected double price;

    public StoreItems(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }
    public double getPrice() {
        return price;
    }

    public abstract boolean isInStock();

    @Override
    public String toString() {
        return name + " (" + price + " $)";
    }
}