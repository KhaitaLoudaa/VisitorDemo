package visitor.cart;

public final class Fruit implements Item {
    private final String name;
    private final double pricePerKg;
    private final double weightKg;

    public Fruit(String name, double pricePerKg, double weightKg) {
        this.name = name;
        this.pricePerKg = pricePerKg;
        this.weightKg = weightKg;
    }

    public String getName() {
        return name;
    }

    public double getPricePerKg() {
        return pricePerKg;
    }

    public double getWeightKg() {
        return weightKg;
    }

    @Override
    public void accept(ShoppingCartVisitor visitor) {
        visitor.visit(this);
    }
}

