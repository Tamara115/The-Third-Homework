package org.Task1;

import net.datafaker.Faker;

public class Main {


    public static void main(String[] args) {
        Faker faker =new Faker();
        Car car =new Car();

        car.brand =faker.vehicle().manufacturer();
        car.model=faker.vehicle().model();
        car.year=faker.number().numberBetween(2000,2025);

        car.printInfo();
    }


}
