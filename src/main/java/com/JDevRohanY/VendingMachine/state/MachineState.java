package com.JDevRohanY.VendingMachine.state;

import com.JDevRohanY.VendingMachine.models.Product;
import com.JDevRohanY.VendingMachine.models.Transaction;
import com.JDevRohanY.VendingMachine.models.VendingMachine;

import java.math.BigDecimal;

public interface MachineState {
    void insertCoin(VendingMachine machine, BigDecimal amount);
    Transaction selectProduct(VendingMachine machine, String productId);
    Transaction ejectCoin(VendingMachine machine);
}
