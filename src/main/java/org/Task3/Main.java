package org.Task3;

import net.datafaker.Faker;

public class Main {

    public static void main(String[] args) {
        Faker faker=new Faker();
        Student student =new Student();

        student.setName(faker.name().name());
        student.setAge(faker.number().numberBetween(18,45));
        student.setGrade(faker.number().numberBetween(75,100));

        System.out.println("Name: "+ student.getName());
        System.out.println("Age: "+student.getAge());
        System.out.println("Grade: " + student.getGrade());



    }
}
