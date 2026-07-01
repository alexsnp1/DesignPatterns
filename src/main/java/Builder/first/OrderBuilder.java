package Builder.first;

import java.util.ArrayList;
import java.util.List;

public class OrderBuilder {
    private List<String> products;
    private double discount;
    private String payMethod;

    public List<String> getProducts() {
        return products;
    }

    public double getDiscount() {
        return discount;
    }

    public String getPayMethod() {
        return payMethod;
    }

    public OrderBuilder addProducts(String product) {
        if (products == null) {
            products = new ArrayList<>();
        }
        products.add(product);
        return this;
    }

    public OrderBuilder setDiscount(double discount) {
        this.discount = discount;
        return this;
    }

    public OrderBuilder setPayMethod(String payMethod) {
        this.payMethod = payMethod;
        return this;
    }
    public Order build() {
        return new Order(this);
    }
}
