package com.JDevRohanY.VendingMachine.factory;

import com.JDevRohanY.VendingMachine.models.MachineStateEnum;
import com.JDevRohanY.VendingMachine.repositories.InMemoryProductRepository;
import com.JDevRohanY.VendingMachine.repositories.InMemoryTransactionRepository;
import com.JDevRohanY.VendingMachine.state.HasCoinState;
import com.JDevRohanY.VendingMachine.state.IdleState;
import com.JDevRohanY.VendingMachine.state.MachineState;
import com.JDevRohanY.VendingMachine.state.OutOfStockState;
import org.springframework.stereotype.Component;


@Component
public class StateFactory {
    private final InMemoryProductRepository productRepository;
    private final InMemoryTransactionRepository transactionRepository;

    public StateFactory(InMemoryProductRepository productRepository, InMemoryTransactionRepository transactionRepository) {
        this.productRepository = productRepository;
        this.transactionRepository = transactionRepository;
    }

    public MachineState getState(MachineStateEnum stateEnum) {
        return switch (stateEnum) {
            case IDLE -> new IdleState();
            case HAS_COIN -> new HasCoinState(productRepository, transactionRepository);
            case OUT_OF_STOCK -> new OutOfStockState(transactionRepository);
        };
    }
}
