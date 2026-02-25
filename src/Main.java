public class Main {
    public static void main(String[] args) {
        // Шаг 2: Тестирование товаров
        Product phone1 = new Product(101, "iPhone 15", 90000, "Смартфоны");
        Product phone2 = new Product(101, "iPhone 15 Pro", 120000, "Смартфоны");
        Product laptop = new Product(102, "MacBook", 150000, "Ноутбуки");

        System.out.println("Тестирование товаров");
        System.out.println(phone1);
        System.out.println(phone2);
        System.out.println("phone1 == phone2 (по id и категории): " + phone1.equals(phone2)); // true
        System.out.println("phone1 == laptop: " + phone1.equals(laptop)); // false

        // Шаг 3: Тестирование заказов
        Product[] basket1 = {phone1, laptop};
        Product[] basket2 = {phone2, laptop}; // phone2 равен phone1 по нашей логике

        Order order1 = new Order("Влад", basket1);
        Order order2 = new Order("Влад", basket2);

        System.out.println("\nТестирование заказов");
        System.out.println(order1);
        System.out.println(order2);
        System.out.println("order1 == order2: " + order1.equals(order2)); // true
    }
}