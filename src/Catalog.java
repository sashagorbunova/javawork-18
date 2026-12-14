import java.util.*;
import java.util.stream.Collectors;

public class Catalog {
    private final Map<String, Product> map = new HashMap<>();

    public void add(Product p) {
        if (map.containsKey(p.getSku())) {
            throw new IllegalArgumentException("Уже есть: " + p.getSku());
        }
        map.put(p.getSku(), p);
    }

    public Optional<Product> findBySku(String sku) {
        return Optional.ofNullable(map.get(sku));
    }

    public boolean remove(String sku) {
        return map.remove(sku) != null;
    }

    public List<Product> getAll() {
        return new ArrayList<>(map.values());
    }

    public List<String> namesInStock(String category) {
        return map.values().stream()
                .filter(p -> p.getCategory().equals(category))
                .filter(p -> p.getCount() > 0)
                .sorted(Comparator.comparingLong(Product::getPrice))
                .map(Product::getName)
                .collect(Collectors.toList());
    }

    public Map<String, List<Product>> groupByCategory() {
        return map.values().stream()
                .collect(Collectors.groupingBy(Product::getCategory));
    }
}