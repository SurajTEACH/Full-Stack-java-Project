package com.bank.BankingSystem;

import java.util.Scanner;

import com.bank.module.Account;
import com.bank.module.CurrentAccount;
import com.bank.module.SavingAccount;
import com.bank.service.BankService;
import com.bank.util.DisplayUtil;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Account No: ");
        int accNo = sc.nextInt();

        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();

        System.out.print("Type (1-Savings, 2-Current): ");
        int type = sc.nextInt();

        Account acc;

        if (type == 1) {
            acc = new SavingAccount(name, accNo, balance);
        } else {
            acc = new CurrentAccount(name, accNo, balance);
        }

        BankService service = new BankService(acc);

        while (true) {

            System.out.println("\n1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Add Interest");
            System.out.println("5. Exit");

            System.out.print("Choose: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter amount: ");
                    acc.deposit(sc.nextDouble());
                    break;

                case 2:
                    System.out.print("Enter amount: ");
                    acc.withdraw(sc.nextDouble());
                    break;

                case 3:
                    DisplayUtil.show(acc);
                    break;

                case 4:
                    service.addInterest();
                    break;

                case 5:
                    System.out.println("Thank You!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}