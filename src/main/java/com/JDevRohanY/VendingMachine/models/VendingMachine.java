package com.JDevRohanY.VendingMachine.models;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class VendingMachine extends BaseModel{
    String machineId;
    String name;
    String location;
    MachineStateEnum state;
    BigDecimal insertedAmount;
}
