package visitor.cart;

public final class PriceVisitor implements ShoppingCartVisitor {
    private double total = 0.0;

    public double getTotal() {
        return total;
    }

    @Override
    public void visit(Book book) {
        total += book.getPrice();
    }

    @Override
    public void visit(Fruit fruit) {
        total += fruit.getPricePerKg() * fruit.getWeightKg();
    }
}
