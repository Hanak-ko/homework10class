import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Працівники
        Manager manager = new Manager("KOTOLUB", 25487, 5, 25, 5200);
        Cashier cashier = new Cashier("KOTOLUB", 25488, 5, 25, 7800);
        Security security = new Security("KOTOLUB", 25489, 5, 25, 5211);

        // Продукти
        Products p1 = new Products("tablin", 2500, 140);
        Products p2 = new Products("tablo", 250, 14);
        Products p3 = new Products("tablinchuk", 255500, 1);
        Products.productsList.add(p1);
        Products.productsList.add(p2);
        Products.productsList.add(p3);

        // Тварини
        Animals a1 = new Animals("Sir LanceKOT", "Very brave", 145, 25);
        Animals a2 = new Animals("KOTenbi the BEST", "yes", 140, 5);
        Animals.animalsList.add(a1);
        Animals.animalsList.add(a2);

        // Введення даних покупця
        System.out.println("Hello there! Our store is the BEST store in the world! Please tell me your name and credit info");
        System.out.print("Name: ");
        String nam = sc.nextLine();
        System.out.print("Surname: ");
        String surname = sc.nextLine();
        System.out.print("Age: ");
        int ag = sc.nextInt();
        sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Your phone number: ");
        int mobnumb = sc.nextInt();
        sc.nextLine();

        Customer customer = new Customer(nam, surname, ag, mobnumb, email);
        Order order = new Order(customer);

        boolean shopping = true;
        while (shopping) {
            System.out.println("\nWelcome to our store " + customer.name + ". What do you need here) \n(Please only use numbers, our budget was short)");
            System.out.println("1.Can you tell what do you sell here? \n2.I`d like to buy something \n3.I`d like to do something with products \n4.Чому не державною? \n5.Tell me about your employee \n6. Піти на вихід(поки що не плативши)");
            char op = sc.next().charAt(0);
            sc.nextLine(); // очищаємо буфер

            switch (op) {
                case '1':
                    System.out.println("----------------New episode----------------");
                    System.out.println("We sell animals and products for animals");
                    break;

                case '2':
                    buyItems(sc, order);
                    break;

                case '3':
                    manageProducts(sc, manager);
                    break;

                case '4':
                    System.out.println("----------------New episode----------------");
                    System.out.println("Тому що мені лінь переключати розкладку кожен раз =(^-^)=");
                    break;

                case '5':
                    System.out.println("----------------New episode----------------");
                    System.out.println("Well, I`m the only employee here.");
                    security.patrol();
                    System.out.println(manager);
                    manager.work();
                    System.out.println("Менеджер може змінювати ціни і таке сяке, але ми вийшли з бюджету тому тут його можливості не будуть показані");
                    break;

                case '6':
                    shopping = false;
                    break;

                default:
                    System.out.println("You speak nonsense. Get out of my store!!!");
                    shopping = false;
                    break;
            }
        }

        System.out.println("Do not come back here again!");
        cashier.checkout(customer, order);
    }

    // Метод для покупки продуктів і тварин
    public static void buyItems(Scanner sc, Order order) {
        System.out.println("----------------New episode----------------");
        System.out.println("Okay. Tell me what you want to buy \n1.Products \n2.Animals");
        int b = sc.nextInt();
        sc.nextLine();

        if (b == 1) {
            boolean buying = true;
            while (buying) {
                System.out.println("Список продуктів в магазині:");
                for (int i = 0; i < Products.productsList.size(); i++) {
                    System.out.println((i + 1) + ". " + Products.productsList.get(i));
                }

                System.out.println("-----------------Список продуктів в кошику-----------------");
                for (StoreItems i : order.getItems()) {
                    System.out.println(i);
                }

                System.out.println("1.Add product\n2.Remove product\n3.Show products\n4.Exit");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1 -> {
                        System.out.println("Enter number of product to add:");
                        int sel = sc.nextInt();
                        sc.nextLine();
                        if (sel >= 1 && sel <= Products.productsList.size()) {
                            Products p = Products.productsList.get(sel - 1);
                            order.addProduct(p);
                        } else System.out.println("Invalid number!");
                    }
                    case 2 -> {
                        System.out.println("Enter number of product to remove:");
                        int sel = sc.nextInt();
                        sc.nextLine();
                        if (sel >= 1 && sel <= Products.productsList.size()) {
                            Products p = Products.productsList.get(sel - 1);
                            order.removeProduct(p);
                        } else System.out.println("Invalid number!");
                    }
                    case 3 -> {
                        System.out.println("------Products in store:------");
                        for (Products p : Products.productsList) System.out.println(p);
                    }
                    case 4 -> buying = false;
                    default -> System.out.println("Invalid choice!");
                }
            }
        } else if (b == 2) {
            boolean buying = true;
            while (buying) {
                System.out.println("Список тваринок:");
                for (int i = 0; i < Animals.animalsList.size(); i++) {
                    System.out.println((i + 1) + ". " + Animals.animalsList.get(i));
                }

                System.out.println("-----------------Список продуктів в кошику-----------------");
                for (StoreItems i : order.getItems()) {
                    System.out.println(i);
                }


                System.out.println("1.Buy animal\n2.Cancel animal\n3.Show animals\n4.Exit");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1 -> {
                        System.out.println("Enter number of animal to buy:");
                        int sel = sc.nextInt();
                        sc.nextLine();
                        if (sel >= 1 && sel <= Animals.animalsList.size()) {
                            Animals a = Animals.animalsList.get(sel - 1);
                            order.addProduct(a);
                        } else System.out.println("Invalid number!");
                    }
                    case 2 -> {
                        System.out.println("Enter number of animal to remove from order:");
                        int sel = sc.nextInt();
                        sc.nextLine();
                        if (sel >= 1 && sel <= Animals.animalsList.size()) {
                            Animals a = Animals.animalsList.get(sel - 1);
                            order.removeProduct(a);
                        } else System.out.println("Invalid number!");
                    }
                    case 3 -> {
                        System.out.println("Animals in store:");
                        for (Animals a : Animals.animalsList) System.out.println(a);
                    }
                    case 4 -> buying = false;
                    default -> System.out.println("Invalid choice!");
                }
            }
        } else System.out.println("ФУ, не то нажав. ФУ ФУ ФУ!");
    }

    // Метод для управління продуктами (можна покращити під менеджера)
    public static void manageProducts(Scanner sc, Manager manager) {
        boolean managing = true;
        while (managing) {
            System.out.println("Well i guess you can do this. What do you want to do? " +
                    "\n1.Change price \n2.Add products \n3.Add stock \n4.Add animals \n5.Change price of an animal \n6.Exit");

            int action = sc.nextInt();
            sc.nextLine(); // очищаємо буфер

            switch (action) {
                case 1 -> { // Змінити ціну продукту
                    System.out.println("Список продуктів: ");
                    for (int i = 0; i < Products.productsList.size(); i++) {
                        System.out.println((i + 1) + ". " + Products.productsList.get(i));
                    }
                    System.out.println("Виберіть продукт для зміни ціни:");
                    int var = sc.nextInt();
                    sc.nextLine();
                    if (var >= 1 && var <= Products.productsList.size()) {
                        Products product = Products.productsList.get(var - 1);
                        System.out.println("Введіть нову ціну:");
                        double newPrice = sc.nextDouble();
                        sc.nextLine();
                        manager.changeProductPrice(product, newPrice);
                    } else {
                        System.out.println("Неправильний номер продукту! (дурне)");
                    }
                }

                case 2 -> { // Додати новий продукт
                    System.out.println("Enter product name:");
                    String name = sc.nextLine();
                    System.out.println("Enter price:");
                    double price = sc.nextDouble();
                    System.out.println("Enter quantity:");
                    int quantity = sc.nextInt();
                    sc.nextLine();
                    manager.addNewProduct(name, price, quantity);

                    System.out.println("Product added! Current list:");
                    for (Products p : Products.productsList) System.out.println(p);
                }

                case 3 -> { // Змінити кількість продукту
                    System.out.println("Список продуктів: ");
                    for (int i = 0; i < Products.productsList.size(); i++) {
                        System.out.println((i + 1) + ". " + Products.productsList.get(i));
                    }
                    System.out.println("Виберіть продукт для зміни quantity:");
                    int var = sc.nextInt();
                    sc.nextLine();
                    if (var >= 1 && var <= Products.productsList.size()) {
                        Products product = Products.productsList.get(var - 1);
                        System.out.println("Введіть нову кількість:");
                        int newQuantity = sc.nextInt();
                        sc.nextLine();
                        product.addToStock(newQuantity);
                        System.out.println("New quantity: " + product);
                    } else System.out.println("Неправильний номер продукту!");
                }

                case 4 -> { // Додати нову тварину
                    System.out.println("Enter animal name:");
                    String name = sc.nextLine();
                    System.out.println("Enter character of animal:");
                    String character = sc.nextLine();
                    System.out.println("Enter price:");
                    double price = sc.nextDouble();
                    System.out.println("Enter age:");
                    int age = sc.nextInt();
                    sc.nextLine();

                    Animals.animalsList.add(new Animals(name, character, price, age));
                    System.out.println("New animal added! Current list:");
                    for (Animals anim : Animals.animalsList) System.out.println(anim);
                }

                case 5 -> { // Змінити ціну тварини
                    System.out.println("Список тварин:");
                    for (int i = 0; i < Animals.animalsList.size(); i++) {
                        System.out.println((i + 1) + ". " + Animals.animalsList.get(i));
                    }
                    System.out.println("Виберіть тварину для зміни ціни:");
                    int var = sc.nextInt();
                    sc.nextLine();
                    if (var >= 1 && var <= Animals.animalsList.size()) {
                        Animals animal = Animals.animalsList.get(var - 1);
                        System.out.println("Введіть нову ціну:");
                        double newPrice = sc.nextDouble();
                        sc.nextLine();
                        animal.changePrice(newPrice);
                        System.out.println("New price: " + animal);
                    } else System.out.println("еправильний номер тварини!");
                }

                case 6 -> managing = false; // Вихід

                default -> System.out.println("Invalid choice! Try again.");
            }
        }
    }

}