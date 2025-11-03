import java.util.ArrayList;

public class Animals extends StoreItems {
    boolean isAdoptable;
    boolean isDangerous;
    String xaracter;
    private boolean available;
    int age;
    public static ArrayList<Animals> animalsList = new ArrayList<>();

    public Animals(String name, String xaracter, double price, int age){
        super(name, price);
        this.xaracter = xaracter;
        this.age = age;
        this.available = true;
    }

    public void changePrice(double newPrice){
        this.price = newPrice;
    }

    // Повертає true, якщо можна купити
    public boolean isAdoptable() {
        if (age >= 3 && age < 15) {
            isAdoptable = true;
            System.out.println("You can buy it");
        } else if (age >= 15){
            System.out.println("He is going to die very soon");
            isAdoptable = false;
        } else {
            isAdoptable = false;
            System.out.println("Get lost");
        }
        return isAdoptable;
    }

    @Override
    public boolean isInStock() {
        return available;
    }

    public void markAsSold() {
        this.available = false;
    }

    public void markAsAvailable() {
        this.available = true;
    }

    public void isItKills(){
        if (isDangerous) {
            System.out.println("well it can bite your finger off");
        } else {
            System.out.println("No. it`s perfectly safe");
        }
    }

    @Override
    public String toString() {
        return name + " (" + xaracter + ", age=" + age + ") | " + price + "$ | " + (available ? "in stock" : "sold");
    }
}