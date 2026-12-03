package lld.vendingMachine.states;

import lld.vendingMachine.VendingMachine;
import lld.vendingMachine.models.Product;

public class HasMoneyState implements VendingState{
    @Override
    public void insertMoney(VendingMachine machine, int amount) {
                if(amount <= 0){
                    System.out.println("Invalid amount :" + amount);
                    return;
                }
                machine.addBalance(amount);
                System.out.println("Inserted amount : " + amount + " Balance : " + machine.getBalance());
    }

    @Override
    public void selectProcduct(VendingMachine machine, String code) {
        Product product = machine.getInventory().getProduct(code);
        if(product == null){
            System.out.println("Invalid product code");
            return;
        }
        if(!machine.getInventory().isAvalilable(code)){
            System.out.println("Product " + product + " is sold out");
            return;
        }

        if(machine.getBalance() < product.getPrice()){
            System.out.println("Insufficient balance : " + machine.getBalance());
            return;
        }

        //dispense
        machine.getInventory().reduce(code);
        machine.deductBalance(product.getPrice());
        System.out.println("Dispensed : " + product.getName());
        int change  = machine.refundAll();
        if(change > 0) System.out.println("Returned change : " + change);
        machine.setState(new IdleState());

    }

    @Override
    public void cancel(VendingMachine machine) {
        int change = machine.refundAll();
        if(change > 0) System.out.println("Refunded amount : " + change);
        machine.setState(new IdleState());
    }
}
