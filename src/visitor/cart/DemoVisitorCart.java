package visitor.cart;

import java.util.List;

public class DemoVisitorCart {
    public static void main(String[] args) {
        List<Item> cart = List.of(
            new Book("978-0134685991", 500.0),
            new Fruit("Apple", 80.0, 3.0),
            new Fruit("Banana", 90.0, 2.0)
        );

        PriceVisitor priceVisitor = new PriceVisitor();

        for (Item item : cart) {
            item.accept(priceVisitor);
        }

        System.out.println("=== RECEIPT ===");
        System.out.println("TOTAL = " + priceVisitor.getTotal());
    }
}