package com.JDevRohanY.VendingMachine.dtos;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class InsertCoinRequest {
    BigDecimal amount;
}
