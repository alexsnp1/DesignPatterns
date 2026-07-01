package Builder.first;

public class Main {
    public static void main(String[] args) {
        Shop shop = new Shop();
        Order one = shop.createOrder1();
        System.out.println(one);
    }
}
