package visitor.cart;

public interface Item {
    void accept(ShoppingCartVisitor visitor);
}
