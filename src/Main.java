import java.util.Arrays;
import java.util.Objects;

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

class Product {
    private int id;
    private String name;
    private int price;
    private String category;

    public Product(int id, String name, int price, String category) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
    }

    @Override
    public String toString() {
        return "Товар[артикул=" + id + ", название=" + name + ", цена=" + price + ", категория=" + category + "]";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Product other = (Product) obj;
        if (this.id != other.id) return false;
        return Objects.equals(this.category, other.category);
    }

    public int getId() {
        return id;
    }

    public String getCategory() {
        return category;
    }
}

class Order {
    private String customer;
    private Product[] basket;

    public Order(String customer, Product[] basket) {
        this.customer = customer;
        if (basket == null) {
            this.basket = new Product[0];
        } else {
            this.basket = Arrays.copyOf(basket, basket.length);
        }
    }

    @Override
    public String toString() {
        return "Заказ[клиент=" + customer + ", корзина=" + Arrays.toString(basket) + "]";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Order other = (Order) obj;

        if (!Objects.equals(this.customer, other.customer)) return false;

        Product[] otherBasket = other.basket;
        if (this.basket.length != otherBasket.length) return false;

        for (int i = 0; i < this.basket.length; i++) {
            Product current = this.basket[i];
            Product otherProduct = otherBasket[i];

            if (current == null && otherProduct == null) continue;
            if (current == null || otherProduct == null) return false;
            if (!current.equals(otherProduct)) return false;
        }

        return true;
    }
}
