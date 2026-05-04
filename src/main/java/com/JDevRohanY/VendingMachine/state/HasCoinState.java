package com.JDevRohanY.VendingMachine.state;

import com.JDevRohanY.VendingMachine.exceptions.InsufficentBalanceException;
import com.JDevRohanY.VendingMachine.exceptions.OutOfStockException;
import com.JDevRohanY.VendingMachine.models.*;
import com.JDevRohanY.VendingMachine.repositories.InMemoryProductRepository;
import com.JDevRohanY.VendingMachine.repositories.InMemoryTransactionRepository;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

public class HasCoinState implements MachineState {
    private final InMemoryProductRepository productRepository;
    private final InMemoryTransactionRepository transactionRepository;

    public HasCoinState(InMemoryProductRepository productRepository, InMemoryTransactionRepository transactionRepository) {
        this.productRepository = productRepository;
        this.transactionRepository = transactionRepository;
    }

    @Override
    public void insertCoin(VendingMachine machine, BigDecimal amount) {
        //add more balance
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }
        machine.setInsertedAmount(machine.getInsertedAmount().add(amount));
    }

    @Override
    public Transaction selectProduct(VendingMachine machine, String productId) {
        //get the product
        Optional<Product> product = productRepository.findByIdAndMachineId(productId, machine.getMachineId());
        if (product.isEmpty()) {
            throw new IllegalArgumentException("Product with product id : " + productId + ", not found in machine with machine id : " + machine.getMachineId());
        }
        //If stock is not there
        if (product.get().getStock() == 0) {
            throw new OutOfStockException("Product is out of stock, please select different product");
        }
        //What is inserted amount is less than product
        if (machine.getInsertedAmount().compareTo(product.get().getPrice()) < 0) {
            throw new InsufficentBalanceException("Insufficient balance, please enter more balance to get the product.");
        }

        //Calculate change
        BigDecimal remainingAmount = machine.getInsertedAmount().subtract(product.get().getPrice());
        //decrement stock
        Product p = product.get();
        p.setStock(p.getStock() - 1);
        //save product
        productRepository.save(productId, p);

        //Build and return transaction
        Transaction transaction = new Transaction();
        transaction.setProductId(productId);
        transaction.setTransactionId(UUID.randomUUID().toString());
        transaction.setAmountPaid(p.getPrice());
        transaction.setChangeReturned(remainingAmount);
        transaction.setMachineId(machine.getMachineId());
        transaction.setState(TransactionStateEnum.SUCCESS);

        transactionRepository.save(transaction.getTransactionId(), transaction);

        machine.setInsertedAmount(BigDecimal.ZERO);
        boolean isStockLeft = productRepository.hasAnyStock(machine.getMachineId());
        if(isStockLeft){
            machine.setState(MachineStateEnum.IDLE);
        }else{
            machine.setState(MachineStateEnum.OUT_OF_STOCK);
        }

        return transaction;
    }

    @Override
    public Transaction ejectCoin(VendingMachine machine) {
        Transaction transaction = new Transaction();
        transaction.setTransactionId(UUID.randomUUID().toString());
        transaction.setMachineId(machine.getMachineId());
        transaction.setAmountPaid(BigDecimal.ZERO);
        transaction.setChangeReturned(machine.getInsertedAmount());
        transaction.setState(TransactionStateEnum.REFUNDED);
        transactionRepository.save(transaction.getTransactionId(), transaction);

        machine.setState(MachineStateEnum.IDLE);
        machine.setInsertedAmount(BigDecimal.ZERO);

        return transaction;
    }
}
