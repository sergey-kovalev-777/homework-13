public class Main {
    public static void main(String[] args) {
        System.out.println("\nHomework 13");
        System.out.println("=== Тестирование класса Product ===");

        Product p1 = new Product(101, "Смартфон X", 25000, "Электроника");
        Product p2 = new Product(102, "Ноутбук Pro", 60000, "Компьютеры");
        Product p3 = new Product(101, "Смартфон X (б/у)", 18000, "Электроника");
        Product p4 = new Product(103, "Наушники Bass", 5000, null);
        Product p5 = new Product(103, "Наушники Bass", 5000, null);

        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);
        System.out.println(p4);
        System.out.println(p5);

        System.out.println("\nСравнение товаров:");
        System.out.println("p1 equals p3: " + p1.equals(p3));
        System.out.println("p1 equals p2: " + p1.equals(p2));
        System.out.println("p4 equals p5: " + p4.equals(p5));

        System.out.println("\n=== Тестирование класса Order ===");

        Product[] basket1 = {p1, p2};
        Product[] basket2 = {p1, p2};
        Product[] basket3 = {p2, p1};
        Product[] basket4 = {p1, p3};

        Order o1 = new Order("Иван Иванов", basket1);
        Order o2 = new Order("Иван Иванов", basket2);
        Order o3 = new Order("Иван Иванов", basket3);
        Order o4 = new Order("Анна Петрова", basket1);
        Order o5 = new Order("Иван Иванов", basket4);

        System.out.println(o1);
        System.out.println(o2);
        System.out.println(o3);
        System.out.println(o4);
        System.out.println(o5);

        System.out.println("\nСравнение заказов:");
        System.out.println("o1 equals o2: " + o1.equals(o2));
        System.out.println("o1 equals o3: " + o1.equals(o3));
        System.out.println("o1 equals o4: " + o1.equals(o4));
        System.out.println("o1 equals o5: " + o1.equals(o5));
    }
}