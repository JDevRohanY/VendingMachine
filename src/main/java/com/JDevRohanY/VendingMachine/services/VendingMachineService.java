package com.JDevRohanY.VendingMachine.services;

import com.JDevRohanY.VendingMachine.exceptions.MachineNotFoundException;
import com.JDevRohanY.VendingMachine.factory.StateFactory;
import com.JDevRohanY.VendingMachine.models.MachineStateEnum;
import com.JDevRohanY.VendingMachine.models.Product;
import com.JDevRohanY.VendingMachine.models.Transaction;
import com.JDevRohanY.VendingMachine.models.VendingMachine;
import com.JDevRohanY.VendingMachine.repositories.InMemoryProductRepository;
import com.JDevRohanY.VendingMachine.repositories.InMemoryTransactionRepository;
import com.JDevRohanY.VendingMachine.repositories.InMemoryVendingMachineRepository;
import com.JDevRohanY.VendingMachine.state.MachineState;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class VendingMachineService {

    private final InMemoryVendingMachineRepository machineRepository;
    private final InMemoryProductRepository productRepository;
    private final InMemoryTransactionRepository transactionRepository;
    private final StateFactory stateFactory;

    public VendingMachine createMachine(String name, String location) {
        VendingMachine machine = new VendingMachine();
        machine.setMachineId(UUID.randomUUID().toString());
        machine.setName(name);
        machine.setLocation(location);
        machine.setState(MachineStateEnum.IDLE);
        machine.setInsertedAmount(BigDecimal.ZERO);
        machineRepository.save(machine.getMachineId(), machine);

        return machine;
    }

    public VendingMachine getMachine(String machineId) {
        return machineRepository.findById(machineId)
                .orElseThrow(() -> new MachineNotFoundException(
                        "Machine not found with id: " + machineId));
    }

    public List<VendingMachine> getAllMachines() {
        return machineRepository.findAll();
    }

    public Product addProduct(String machineId, String name,
                              BigDecimal price, int stock) {
        VendingMachine machine = getMachine(machineId);

        Product product = new Product();
        product.setProductId(UUID.randomUUID().toString());
        product.setMachineId(machineId);
        product.setName(name);
        product.setPrice(price);
        product.setStock(stock);

        productRepository.save(product.getProductId(), product);

        // keep machine's product list in sync
        getProducts(machineId).add(product);

        // if machine was out of stock and we just added stock, bring it back
        if (machine.getState() == MachineStateEnum.OUT_OF_STOCK && stock > 0) {
            machine.setState(MachineStateEnum.IDLE);
        }
        machineRepository.save(machineId, machine);
        return product;
    }

    public List<Product> getProducts(String machineId) {
        getMachine(machineId); // validates machine exists
        return productRepository.findByMachineId(machineId);
    }

    public List<Transaction> getTransactions(String machineId) {
        getMachine(machineId); // validates machine exists
        return transactionRepository
                .findByMachineIdOrderByCreatedAtDesc(machineId);
    }

    public void insertCoin(String machineId, BigDecimal amount) {
        VendingMachine machine = getMachine(machineId);
        MachineState state = stateFactory.getState(machine.getState());
        state.insertCoin(machine, amount);
        machineRepository.save(machineId, machine);
    }

    public Transaction selectProduct(String machineId, String productId) {
        VendingMachine machine = getMachine(machineId);
        MachineState state = stateFactory.getState(machine.getState());
        Transaction transaction = state.selectProduct(machine, productId);
        machineRepository.save(machineId, machine);
        return transaction;
    }

    public Transaction ejectCoin(String machineId) {
        VendingMachine machine = getMachine(machineId);
        MachineState state = stateFactory.getState(machine.getState());
        Transaction transaction = state.ejectCoin(machine);
        machineRepository.save(machineId, machine);
        return transaction;
    }
}
