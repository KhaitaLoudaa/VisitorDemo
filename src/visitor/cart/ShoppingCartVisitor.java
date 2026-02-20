package visitor.cart;

public interface ShoppingCartVisitor {
    void visit(Book book);
    void visit(Fruit fruit);
}

