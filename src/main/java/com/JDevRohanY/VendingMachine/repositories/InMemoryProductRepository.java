package com.JDevRohanY.VendingMachine.repositories;

import com.JDevRohanY.VendingMachine.models.Product;
import org.springframework.stereotype.Repository;

import javax.swing.text.html.Option;
import java.util.*;
import java.util.stream.Collectors;

@Repository
public class InMemoryProductRepository {
    Map<String, Product> products = new HashMap<>();

    public void save(String id, Product product) {
        products.put(id, product);
    }

    public Optional<Product> findById(String id) {
        return Optional.ofNullable(products.get(id));
    }

    public List<Product> findAll() {
        return new ArrayList<>(products.values());
    }

    public List<Product> findByMachineId(String machineId) {
        return products.values()
                .stream()
                .filter(p -> Objects.equals(p.getMachineId(), machineId))
                .collect(Collectors.toList());
    }

    public Optional<Product> findByIdAndMachineId(String productId, String machineId){
        return Optional.ofNullable(products.get(productId)).filter(p -> Objects.equals(p.getMachineId(), machineId));
    }

    public boolean hasAnyStock(String machineId) {
        return products.values().stream().anyMatch(p -> p.getStock() >0);
    }
}
