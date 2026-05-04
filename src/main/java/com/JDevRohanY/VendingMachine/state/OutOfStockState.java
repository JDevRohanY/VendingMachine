package com.JDevRohanY.VendingMachine.state;

import com.JDevRohanY.VendingMachine.models.Transaction;
import com.JDevRohanY.VendingMachine.models.TransactionStateEnum;
import com.JDevRohanY.VendingMachine.models.VendingMachine;
import com.JDevRohanY.VendingMachine.repositories.InMemoryTransactionRepository;

import java.math.BigDecimal;
import java.util.UUID;

public class OutOfStockState implements MachineState{
    private final InMemoryTransactionRepository transactionRepository;

    public OutOfStockState(InMemoryTransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Override
    public void insertCoin(VendingMachine machine, BigDecimal amount) {
        // Machine is empty — immediately return the coin
        Transaction transaction = new Transaction();
        transaction.setTransactionId(UUID.randomUUID().toString());
        transaction.setMachineId(machine.getMachineId());
        transaction.setAmountPaid(amount);
        transaction.setChangeReturned(amount);
        transaction.setState(TransactionStateEnum.REFUNDED);
        transactionRepository.save(transaction.getTransactionId(), transaction);
    }

    @Override
    public Transaction selectProduct(VendingMachine machine, String productId) {
        throw new IllegalStateException("Machine is out of stock. Please contact an administrator.");
    }

    @Override
    public Transaction ejectCoin(VendingMachine machine) {
        throw new IllegalStateException("No coin inserted — machine is out of stock.");
    }
}
