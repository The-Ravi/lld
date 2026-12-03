package lld.vendingMachine;

import lld.vendingMachine.models.Inventory;
import lld.vendingMachine.models.Product;
import lld.vendingMachine.states.IdleState;
import lld.vendingMachine.states.VendingState;

public class VendingMachine {
    private final Inventory inventory;
    public VendingState state = new IdleState();
    private  int balance;

    public VendingMachine(Inventory inventory){
        this.inventory = inventory;
    }

    public void addBalance(int amount) {
        balance += amount;
    }

    public Inventory getInventory() {
        return this.inventory;
    }

    public int getBalance() {
        return this.balance;
    }

    public void deductBalance(int price) {
            balance -= price;
    }

    public int refundAll() {
        int amount = balance;
        balance = 0;
        return amount;
    }

    public void setState(VendingState state) {
            this.state = state;
    }

    public synchronized void insertMoney(int amount) {state.insertMoney(this,amount);}
    public synchronized void selectProduct(String code) {inventory.getProduct(code);}
    public synchronized void cancel() {state.cancel(this);}
}
