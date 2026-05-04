package com.JDevRohanY.VendingMachine.state;

import com.JDevRohanY.VendingMachine.models.MachineStateEnum;
import com.JDevRohanY.VendingMachine.models.Transaction;
import com.JDevRohanY.VendingMachine.models.VendingMachine;

import java.math.BigDecimal;

public class IdleState implements MachineState {
    @Override
    public void insertCoin(VendingMachine machine, BigDecimal amount) {
        //Check the amount if positive or not
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Please enter correct amount. Negative amount not accepted");
        }
        machine.setState(MachineStateEnum.HAS_COIN);
        machine.setInsertedAmount(machine.getInsertedAmount().add(amount));
    }

    @Override
    public Transaction selectProduct(VendingMachine machine, String productId) {
        throw new IllegalStateException("Please insert coin first");
    }

    @Override
    public Transaction ejectCoin(VendingMachine machine) {
        throw new IllegalStateException("No coin inserted, please insert coin first");
    }
}
