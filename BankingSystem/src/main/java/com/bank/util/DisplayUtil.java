package com.bank.util;

import com.bank.module.Account;

public class DisplayUtil {

    public static void show(Account acc) {
        System.out.println("Name: " + acc.getName());
        System.out.println("Account No: " + acc.getAccNo());
        System.out.println("Balance: " + acc.getBalance());
    }
}