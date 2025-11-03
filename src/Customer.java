public class Customer {
    String name;
    int age;
    String surname;
    int mobnubm;
    String email;

    public Customer(String name, String surname, int age, int mobnubm, String email){
        this.name=name;
        this.surname=surname;
        this.age=age;
        this.mobnubm=mobnubm;
        this.email=email;
    }

    public String getName(){
        return name;
    }

    public void infoCustomera(){
      System.out.println("We cannot provide you with our customer`s info(because we lack budget)");
    }

}
