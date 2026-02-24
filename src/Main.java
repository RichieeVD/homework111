public class Main {
    public static void main(String[] args) {

        Product phone1 = new Product(101, "iPhone 15", 90000, "Смартфоны");
        Product phone2 = new Product(101, "iPhone 15 Pro", 120000, "Смартфоны");
        Product laptop = new Product(102, "MacBook", 150000, "Ноутбуки");

        System.out.println("Список товаров:");
        System.out.println(phone1);
        System.out.println(phone2);
        System.out.println(laptop);

        System.out.println("\nСравнение товаров:");
        System.out.println("phone1 совпадает с phone2? " + phone1.equals(phone2)); // Должно быть true
        System.out.println("phone1 совпадает с laptop? " + phone1.equals(laptop)); // Должно быть false

        Product[] basket1 = {phone1, laptop};
        Product[] basket2 = {phone2, laptop};

        Order order1 = new Order("Влад", basket1);
        Order order2 = new Order("Влад", basket2);

        System.out.println("\nВаши заказы:");
        System.out.println(order1);
        System.out.println(order2);

        System.out.println("\nСравнение заказов:");
        System.out.println("Заказ 1 равен Заказу 2? " + order1.equals(order2));
    }
}