package com.JDevRohanY.VendingMachine.dtos;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class AddProductRequest {
    String name;
    BigDecimal price;
    int stock;
}
