package com.JDevRohanY.VendingMachine.exceptions;

public class InsufficentBalanceException extends RuntimeException{
    public InsufficentBalanceException(String message){
        super(message);
    }
}
