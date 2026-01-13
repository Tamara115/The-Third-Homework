package org.Task8;

import net.datafaker.Faker;


public class User {
    String name;
    Address address;

    public User(){
        Faker faker=new Faker();
        name=faker.name().fullName();
        this.address =new Address();
    }

    public void printInfo(){
        System.out.println("Name: " +name);
        address.printAddress();
    }


}
