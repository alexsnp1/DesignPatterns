package Builder.first;

public class Shop {
    public Order createOrder1() {
        return new OrderBuilder()
                .addProducts("milk")
                .setDiscount(10)
                .setPayMethod("Card")
                .build();
    }
}
