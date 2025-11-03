public class Cashier extends Employee {
    double salary;
    int age;
    public Cashier(String name, int id, int expirience, int age, double salary) {
        super(name, id, expirience);
        this.age = age;
        this.salary = salary;
    }

    public void checkout(Customer customer, Order order) {
        System.out.println(name + " обслуговує клієнта " + customer.getName());
        order.printReceipt();
    }
}