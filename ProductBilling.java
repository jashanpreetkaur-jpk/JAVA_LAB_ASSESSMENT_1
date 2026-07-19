package DAY_13;

class Product {

    void calculateBill(double price) {
        System.out.println("Bill Amount : ₹" + price);
    }

    void calculateBill(double price, int quantity) {
        System.out.println("Bill Amount : ₹" + (price * quantity));
    }
}

public class ProductBilling {

    public static void main(String[] args) {

        Product p = new Product();

        System.out.println("===== PRODUCT BILLING =====");

        p.calculateBill(250);
        p.calculateBill(250, 4);

    }
}