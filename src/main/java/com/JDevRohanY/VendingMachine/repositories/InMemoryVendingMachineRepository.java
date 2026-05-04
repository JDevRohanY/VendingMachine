package com.JDevRohanY.VendingMachine.repositories;

import com.JDevRohanY.VendingMachine.models.VendingMachine;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class InMemoryVendingMachineRepository {
    Map<String, VendingMachine> vendingMachineMap = new HashMap<>();

    public void save(String id, VendingMachine vendingMachine){
        vendingMachineMap.put(id, vendingMachine);
    }

    public Optional<VendingMachine> findById(String id){
        return Optional.ofNullable(vendingMachineMap.get(id));
    }

    public List<VendingMachine> findAll(){
        return new ArrayList<>(vendingMachineMap.values());
    }
}
