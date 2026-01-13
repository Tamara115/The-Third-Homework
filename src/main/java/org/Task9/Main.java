package org.Task9;

public class Main {
    public static void main(String[] args) {
        Student student1 =new Student();
        Student student2=new Student();
        student1.studentId=student2.studentId;

        System.out.println("S1 ID: "+ student1.getStudentId());
        System.out.println("S2 ID:" +student2.getStudentId());


        System.out.println("Result:" +student1.equals(student2));
    }
}
