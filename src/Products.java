import java.util.ArrayList;

public class Products extends StoreItems {
int quantity;
   public static ArrayList<Products> productsList = new ArrayList<>();

public Products (String name, double price, int quantity){
    super(name, price);
    this.quantity = quantity;
}

    public int getQuantity(){
    return quantity;
}

public void changePrice(double newPrice) {
    this.price = newPrice;
}

public void addToStock(int newQuantity){
    this.quantity = quantity + newQuantity;
}

public void reduceStock(int amount) {
        if (quantity >= amount) {
            this.quantity -= amount;
        } else {
            System.out.println("We don`t have enough of this in our storage(");
        }
    }

@Override
    public boolean isInStock() {
        return quantity > 0;
    }


@Override
    public String toString(){
    return "Product: " + name + " " + price + " $| qty=" + quantity;
}


}
