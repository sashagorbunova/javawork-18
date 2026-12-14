import java.util.Objects;

public class Product {
    private final String sku;
    private final String name;
    private final String category;
    private final long price;
    private final int count;

    public Product(String sku, String name, String category, long price, int count) {
        if (sku == null || sku.isBlank()) throw new IllegalArgumentException("Пустой sku");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Пустое имя");
        if (category == null || category.isBlank()) throw new IllegalArgumentException("Пустая категория");
        if (price <= 0) throw new IllegalArgumentException("Цена <= 0");
        if (count < 0) throw new IllegalArgumentException("Количество < 0");

        this.sku = sku;
        this.name = name;
        this.category = category;
        this.price = price;
        this.count = count;
    }

    public String getSku() { return sku; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public long getPrice() { return price; }
    public int getCount() { return count; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Product)) return false;
        Product p = (Product) o;
        return Objects.equals(sku, p.sku);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sku);
    }

    @Override
    public String toString() {
        return sku + " " + name + " " + category + " " + price + " " + count;
    }
}