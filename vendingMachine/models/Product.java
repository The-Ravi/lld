package lld.vendingMachine.models;

public class Product {
    String code;
    String name;
    int price;

    public Product(String code, String name, int price){
        this.code = code;
        this.name = name;
        this.price = price;
    }

    public String getCode() {return this.code;}
    public String getName() {return this.name;}
    public int getPrice() {return this.price;}
}
