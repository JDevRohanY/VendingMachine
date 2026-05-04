package com.JDevRohanY.VendingMachine.models;


import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public abstract class BaseModel {
    Date createdAt;
    Date updatedAt;
}
