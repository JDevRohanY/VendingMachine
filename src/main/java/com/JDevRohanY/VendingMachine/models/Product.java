package com.JDevRohanY.VendingMachine.models;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class Product extends BaseModel{
    String productId;
    String machineId;
    String name;
    BigDecimal price;
    int stock;
}
