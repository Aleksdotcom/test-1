import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

interface Basket {
    void addProduct(String product, int quantity);
    void removeProduct(String product);
    void updateProductQuantity(String product, int quantity);
    void clear();
    List<String>getProducts();
    int getProductQuantity(String product);
}

public class ShoppingBasket implements Basket {
    private final Map<String, Integer> products;

    public ShoppingBasket() {
        this.products = new HashMap<>();
    }

    @Override
    public void addProduct(String product, int quantity) {
        if (product == null || product.trim().isEmpty()) {
            throw new IllegalArgumentException("Product name cannot be null or empty");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }

        // Если товар уже есть в корзине, добавляем к существующему количеству
        products.merge(product, quantity, Integer::sum);
    }

    @Override
    public void removeProduct(String product) {
        if (product == null || product.trim().isEmpty()) {
            throw new IllegalArgumentException("Product name cannot be null or empty");
        }
        if (!products.containsKey(product)) {
            throw new IllegalArgumentException("Product not found in basket: " + product);
        }

        products.remove(product);
    }

    @Override
    public void updateProductQuantity(String product, int quantity) {
        if (product == null || product.trim().isEmpty()) {
            throw new IllegalArgumentException("Product name cannot be null or empty");
        }
        if (!products.containsKey(product)) {
            throw new IllegalArgumentException("Product not found in basket: " + product);
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }

        products.put(product, quantity);
    }

    @Override
    public void clear() {
        products.clear();
    }

    @Override
    public List<String> getProducts() {
        // Возвращаем новый список, чтобы защитить внутренние данные от изменений
        return new ArrayList<>(products.keySet());
    }

    @Override
    public int getProductQuantity(String product) {
        if (product == null || product.trim().isEmpty()) {
            throw new IllegalArgumentException("Product name cannot be null or empty");
        }
        return products.getOrDefault(product, 0);
    }

    public static void main(String[] args) {
        Basket basket = new ShoppingBasket();

        // Добавление товаров
        basket.addProduct("Яблоки", 5);
        basket.addProduct("Бананы", 3);
        basket.addProduct("Молоко", 2);

        // Добавление к существующему товару
        basket.addProduct("Яблоки", 2); // Теперь яблок: 7

        // Получение списка товаров
        System.out.println("Товары в корзине: " + basket.getProducts());

        // Получение количества конкретного товара
        System.out.println("Количество яблок: " + basket.getProductQuantity("Яблоки"));

        // Обновление количества
        basket.updateProductQuantity("Бананы", 10);
        System.out.println("Обновленное количество бананов: " + basket.getProductQuantity("Бананы"));

        // Удаление товара
        basket.removeProduct("Молоко");
        System.out.println("После удаления молока: " + basket.getProducts());

        // Очистка корзины
        basket.clear();
        System.out.println("После очистки: " + basket.getProducts());
    }
}
