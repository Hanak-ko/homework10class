import java.util.ArrayList;
import java.util.List;

public class Order {
    private Customer customer;
    private List<StoreItems> items;
    private double totalPrice;

    public Order(Customer customer) {
        this.customer = customer;
        this.items = new ArrayList<>();
        this.totalPrice = 0;
    }

    public List<StoreItems> getItems() {
        return new ArrayList<>(items); // повертаємо копію
    }

    public void addProduct(StoreItems item) {
        if (item.isInStock()) {
            items.add(item);
            System.out.println(item.getName() + " додано до замовлення!");

            // Якщо це продукт — зменшуємо кількість
            if (item instanceof Products) {
                ((Products) item).reduceStock(1);
            }
            // Якщо тварина — помічаємо як продану
            if (item instanceof Animals) {
                ((Animals) item).markAsSold();
            }

            totalPrice += item.getPrice();
        } else {
            System.out.println(item.getName() + " зараз немає в наявності!");
        }
    }

    public void removeProduct(StoreItems item) {
        if (items.remove(item)) {
            totalPrice -= item.getPrice();

            // Повертаємо на склад / робимо доступною
            if (item instanceof Products) {
                ((Products) item).addToStock(1);
            } else if (item instanceof Animals) {
                ((Animals) item).markAsAvailable();
            }

            System.out.println(item.getName() + " повернено в наявність");
        } else {
            System.out.println("Товар не знайдено в замовленні: " + item.getName());
        }
    }

    public void printReceipt() {
        System.out.println("Замовлення для клієнта: " + customer.getName());
        for (StoreItems i : items) {
            System.out.println(i);
        }
        System.out.println("Всього: " + totalPrice + "$");
    }
}