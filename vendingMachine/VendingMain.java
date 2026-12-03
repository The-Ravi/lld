package lld.vendingMachine;

import lld.vendingMachine.models.Inventory;
import lld.vendingMachine.models.Product;

public class VendingMain {
        public static void main(String[] args) {
            Inventory inventory = new Inventory();
            inventory.addProduct(new Product("A1", "Coke", 40), 2);
            inventory.addProduct(new Product("A2", "Chips", 20), 1);

            VendingMachine vm = new VendingMachine(inventory);

            vm.selectProduct("A1");   // no money yet
            vm.insertMoney(50);
            vm.selectProduct("A1");   // Coke + ₹10 change

            vm.insertMoney(10);
            vm.selectProduct("A2");   // insufficient
            vm.insertMoney(10);
            vm.selectProduct("A2");   // Chips

            vm.insertMoney(20);
            vm.selectProduct("A2");   // sold out
            vm.cancel();              // refund ₹20
        }
    }
