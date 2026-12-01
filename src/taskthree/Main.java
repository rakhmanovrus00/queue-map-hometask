package taskthree;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class Main {
    private static final Map<String, Double> map = new LinkedHashMap<>();

    public static void printMap() {
        System.out.println("\n-Map list-");
        for (var product : map.entrySet()) {
            System.out.println("Продукт: " + product.getKey() + " | " + product.getValue() + "сом");
        }
    }

    public static void addProduct(String product, Double cost) {
        if (map.get(product) != null) {
            System.out.printf("Продукт '%s' уже есть в базе\n", product);
            return;
        }
        map.put(product, cost);
        System.out.printf("Продукт '%s' добавлен!\n", product);
    }

    public static void deleteProduct(String product) {
        boolean res = map.remove(product, map.get(product));
        System.out.println(res ? "Продукт '" + product + "' удален" : "Продукт '" + product + "' не найден");
    }

    public static Map.Entry<String, Double> returnCheapestProduct() {
        Map.Entry<String, Double> product = null;
        for (var pr : map.entrySet()) {
            if (product == null || pr.getValue() < product.getValue()) {
                product = pr;
            }
        }
        return product;
    }
    public static void main(String[] args) {
        addProduct("Dirol", 25.5);
        addProduct("Dirol", 25.49);
        addProduct("Yashkino", 90.5);
        addProduct("Pepsi", 100.0);
        printMap();

        System.out.println();
        deleteProduct("Piala");
        deleteProduct("Dirol");
        printMap();

        System.out.println();
        System.out.println("Самый дешевый продукт : " + returnCheapestProduct() + "сом");


    }
}
