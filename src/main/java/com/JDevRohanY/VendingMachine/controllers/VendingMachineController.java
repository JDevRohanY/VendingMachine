package com.JDevRohanY.VendingMachine.controllers;

import com.JDevRohanY.VendingMachine.dtos.AddProductRequest;
import com.JDevRohanY.VendingMachine.dtos.CreateMachineRequest;
import com.JDevRohanY.VendingMachine.dtos.InsertCoinRequest;
import com.JDevRohanY.VendingMachine.dtos.SelectProductRequest;
import com.JDevRohanY.VendingMachine.models.Product;
import com.JDevRohanY.VendingMachine.models.Transaction;
import com.JDevRohanY.VendingMachine.models.VendingMachine;
import com.JDevRohanY.VendingMachine.services.VendingMachineService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/machines")
@RequiredArgsConstructor
public class VendingMachineController {
    private final VendingMachineService service;

    // ── Machine endpoints ──────────────────────────

    @GetMapping
    public ResponseEntity<List<VendingMachine>> getAllMachines() {
        return ResponseEntity.ok(service.getAllMachines());
    }

    @GetMapping("/{machineId}")
    public ResponseEntity<VendingMachine> getMachine(@PathVariable String machineId) {
        return ResponseEntity.ok(service.getMachine(machineId));
    }

    @PostMapping
    public ResponseEntity<VendingMachine> createMachine(@RequestBody CreateMachineRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createMachine(request.getName(), request.getLocation()));
    }

    // ── Product endpoints ──────────────────────────

    @GetMapping("/{machineId}/products")
    public ResponseEntity<List<Product>> getProducts(@PathVariable String machineId) {
        return ResponseEntity.ok(service.getProducts(machineId));
    }

    @PostMapping("/{machineId}/products")
    public ResponseEntity<Product> addProduct(@PathVariable String machineId, @RequestBody AddProductRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.addProduct(machineId, request.getName(), request.getPrice(), request.getStock()));
    }

    // ── Transaction endpoints ──────────────────────

    @GetMapping("/{machineId}/transactions")
    public ResponseEntity<List<Transaction>> getTransactions(@PathVariable String machineId) {
        return ResponseEntity.ok(service.getTransactions(machineId));
    }

    // ── State machine actions ──────────────────────

    @PostMapping("/{machineId}/insert-coin")
    public ResponseEntity<VendingMachine> insertCoin(@PathVariable String machineId, @RequestBody InsertCoinRequest request) {
        service.insertCoin(machineId, request.getAmount());
        return ResponseEntity.ok(service.getMachine(machineId));
    }

    @PostMapping("/{machineId}/select-product")
    public ResponseEntity<Transaction> selectProduct(@PathVariable String machineId, @RequestBody SelectProductRequest request) {
        return ResponseEntity.ok(service.selectProduct(machineId, request.getProductId()));
    }

    @PostMapping("/{machineId}/eject-coin")
    public ResponseEntity<Transaction> ejectCoin(@PathVariable String machineId) {
        return ResponseEntity.ok(service.ejectCoin(machineId));
    }
}
