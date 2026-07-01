package Builder.first;

import java.util.List;

public class Order {
    private List<String> products;
    private double discount;
    private String payMethod;

    public Order(OrderBuilder builder) {
        this.products = builder.getProducts();
        this.discount = builder.getDiscount();
        this.payMethod = builder.getPayMethod();
    }

    @Override
    public String toString() {
        return "Order{" +
                "products=" + products +
                ", discount=" + discount +
                ", payMethod='" + payMethod + '\'' +
                '}';
    }
}
