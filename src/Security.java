public class Security extends Employee {
    int age;
    double salary;
    public Security(String name, int id, int expirience,  int age, double salary) {
        super(name, id, expirience);
        this.age = age;
        this.salary = salary;
    }

    public void patrol() {
        System.out.println(name + " хоче спати(");
    }
}