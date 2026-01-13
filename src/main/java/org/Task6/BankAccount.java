package org.Task6;

import net.datafaker.Faker;

public class BankAccount {

    double balance;

    public  BankAccount() {
        Faker faker = new Faker();
        this.balance = faker.number().randomDouble(2, 1, 150);

    }

    public void checkLimit() {
        if (balance < 100) {
            System.out.println("Balance is not enough: " + balance + "$");
        } else {
            System.out.println("Balance is enough: " +balance +"$");
        }

    }
    double getBalance(){
        return balance;
    }
}

