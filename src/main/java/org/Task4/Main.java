package org.Task4;

import net.datafaker.Faker;

public class Main {
    public static void main(String[] args) {
        Faker faker=new Faker();
        Calculator calculator=new Calculator();

        int x =faker.number().randomDigit();
        int y =faker.number().randomDigit();
        double z = faker.number().randomDouble(1,1,10);
        System.out.println("Two digits: " + calculator.multiply(x,y));
        System.out.println("Three digits: " + calculator.multiply(x,y,z));
    }
}
