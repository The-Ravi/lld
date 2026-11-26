package lld.stocktracker;

public class EmailAlert implements StockObserver {
    String email;
    EmailAlert(String email){
        this.email = email;
    }
    @Override
    public void update(String symbol, Double price) {

    }
}
