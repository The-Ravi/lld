package lld.vendingMachine.states;

import lld.vendingMachine.VendingMachine;

public class IdleState implements VendingState{
    @Override
    public void insertMoney(VendingMachine machine, int amount) {
        if(amount <=0){
            System.out.println("Invalid amount");
            return;
        }
        machine.addBalance(amount);
        System.out.println("Inserted amount : " + amount +" Balance : Rs. " + machine.getBalance());
        machine.setState(new HasMoneyState());
    }

    @Override
    public void selectProcduct(VendingMachine machine, String code) {
        System.out.println("Please insert the amount first");
    }

    @Override
    public void cancel(VendingMachine machine) {
        System.out.println("Nothing to refund");
    }
}
