package lld.vendingMachine.models;

import java.util.HashMap;

public class Inventory {
    private final HashMap<String , Product> products = new HashMap<>();
    private final HashMap<String, Integer> stock = new HashMap<>();

    public void addProduct(Product p, int qty){
        products.put(p.getCode(), p);
        stock.merge(p.getCode(), qty, Integer :: sum);
    }

    public Product getProduct(String code){
        return products.get(code);
    }

    public boolean isAvalilable(String code){
        return stock.getOrDefault(code, 0) > 0;
    }

    public void reduce(String code){
        stock.computeIfPresent(code, (k, qty) -> qty -1);
    }
}
