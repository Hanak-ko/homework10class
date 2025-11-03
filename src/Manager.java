public class Manager extends Employee {
    int age;
    double salary;
    public Manager(String name, int id, int expirience, int age, double salary) {
        super(name, id, expirience);
        this.age = age;
        this.salary = salary;
    }

    public void changeProductPrice(Products product, double newPrice) {
        product.changePrice(newPrice);
        System.out.println(name + " змінив ціну на " + product);
    }

    public void addNewProduct(String name, double price, int quantity) {
        Products.productsList.add(new Products(name, price, quantity));
        System.out.println(name + " додав новий продукт: " + name);
    }
}