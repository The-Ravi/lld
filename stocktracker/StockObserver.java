package lld.stocktracker;

public interface StockObserver {
    public void update(String symbol, Double price);
}
