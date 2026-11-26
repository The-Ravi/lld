package lld.stocktracker;


import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class StockTicker {
    private final String symbol;
    private double price;
    private final List<StockObserver> stockObserverList = new CopyOnWriteArrayList<>();

    StockTicker(String symbol, double price){
        this.symbol = symbol;
        this.price = price;
    }

    public void subscribe(StockObserver o){
        stockObserverList.add(o);
    }
    public void unsubscribe(StockObserver o){
        stockObserverList.remove(o);
    }
    public void setPrice(double newPrice){
        if(newPrice == this.price)return;
        this.price = newPrice;
        notifyObservers();
    }

    public void notifyObservers(){
        for(StockObserver o : stockObserverList){
            o.update(symbol,price);
        }
    }
}
