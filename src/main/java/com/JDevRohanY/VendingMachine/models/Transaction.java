package com.JDevRohanY.VendingMachine.models;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class Transaction extends BaseModel {
    String transactionId;
    String machineId;
    String productId;
    BigDecimal amountPaid;
    TransactionStateEnum state;
    BigDecimal changeReturned;
    //Date purchasedAt; created at
}


