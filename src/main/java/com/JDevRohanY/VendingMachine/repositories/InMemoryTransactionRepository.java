package com.JDevRohanY.VendingMachine.repositories;

import com.JDevRohanY.VendingMachine.models.Transaction;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.stream.Collectors;

@Repository
public class InMemoryTransactionRepository {
    Map<String, Transaction> transactions = new HashMap<>();

    public void save(String id, Transaction transaction){
        transactions.put(id, transaction);
    }

    public List<Transaction> findByMachineIdOrderByCreatedAtDesc(String machineId){
        List<Transaction> list = new ArrayList<>(transactions.values().stream()
                .filter(t -> Objects.equals(t.getMachineId(), machineId))
                .toList());
        list.sort(new Comparator<Transaction>() {
            @Override
            public int compare(Transaction o1, Transaction o2) {
                return o2.getCreatedAt().compareTo(o1.getCreatedAt());
            }
        });
        return list;
    }
}
