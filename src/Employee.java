public class Employee {
    protected String name;
    protected int id;
    protected int expirience;


    public Employee(String name, int id, int expirience) {
        this.name = name;
        this.id = id;
        this.expirience = expirience;
    }

    public void work() {
        System.out.println(name + " is working.");
    }

    @Override
    public String toString() {
        return "Employee: " + name + " (ID: " + id + ") Досвід роботи " + expirience + " years.";
    }
}