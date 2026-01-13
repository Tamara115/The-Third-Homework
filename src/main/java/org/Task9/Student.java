package org.Task9;

import net.datafaker.Faker;

import java.util.Objects;

public class Student {

    String studentId;

    public Student(){
        Faker faker=new Faker();
        this.studentId=faker.idNumber().valid();
    }


    public String getStudentId(){
        return studentId;
    }

    public boolean equals(Object s){
        if(this == s)
            return true;
        if (s ==null)
            return false;


        Student other =(Student) s;
        return this.studentId.equals(other.studentId);

    }


}



