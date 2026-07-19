package DAY_13;

class ShoppingCart {

    void updateItem(String itemName) {

        System.out.println("Item Added : " + itemName);
    }

    void updateItem(String itemName, int quantity) {

        System.out.println("Item : " + itemName);
        System.out.println("Quantity : " + quantity);
    }

    void updateItem(String itemName, int quantity, double price) {

        System.out.println("Item : " + itemName);
        System.out.println("Quantity : " + quantity);
        System.out.println("Total Price : ₹" + (quantity * price));
    }
}

public class ShoppingCartItemUpdate {

    public static void main(String[] args) {

        ShoppingCart cart = new ShoppingCart();

        System.out.println("===== SHOPPING CART =====");

        cart.updateItem("Laptop");

        System.out.println();

        cart.updateItem("Laptop", 2);

        System.out.println();

        cart.updateItem("Laptop", 2, 55000);

    }
}