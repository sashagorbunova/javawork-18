public class Main {
    public static void main(String[] args) {
        Catalog c = new Catalog();

        c.add(new Product("A1", "Ноутбук", "Техника", 50000, 3));
        c.add(new Product("A2", "Мышь", "Техника", 1500, 10));
        c.add(new Product("A3", "Книга", "Книги", 1200, 0));
        c.add(new Product("A4", "Футболка", "Одежда", 900, 5));
        c.add(new Product("A5", "Клавиатура", "Техника", 3000, 2));

        System.out.println("Все товары:");
        for (Product p : c.getAll()) System.out.println(p);

        System.out.println("Поиск A1: " + c.findBySku("A1").orElse(null));
        System.out.println("Удалить A4: " + c.remove("A4"));
        System.out.println("Удалить NOPE: " + c.remove("NOPE"));

        System.out.println("В наличии Техника: " + c.namesInStock("Техника"));

        System.out.println("По категориям: " + c.groupByCategory());

        try {
            new Product("", "Пусто", "Кат", 100, 1);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        try {
            c.add(new Product("A1", "Дубль", "Техника", 1000, 1));
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}