package org.Task8;

import net.datafaker.Faker;

public class Address {
    String street;
    String number;
    String city;

    public Address(){
        Faker faker=new Faker();
        this.street =faker.address().streetName();
        this.number=faker.address().streetAddressNumber();
        this.city=faker.address().city();

    }

    public void printAddress(){
        System.out.println("Address: " + street + " "  + number + ", " + city );
    }
}
