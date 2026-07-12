import java.util.Arrays;
import java.util.Objects;

public class Order {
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
