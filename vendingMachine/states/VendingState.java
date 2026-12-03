package lld.vendingMachine.states;

import lld.vendingMachine.VendingMachine;

public interface VendingState {
     void insertMoney(VendingMachine machine, int amount);
     void selectProcduct(VendingMachine machine, String code);
     void cancel(VendingMachine machine);
}
