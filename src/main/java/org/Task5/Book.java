package org.Task5;

import net.datafaker.Faker;

public class Book {
    String title;
    String author;
    int pages;


    public Book(){
        Faker faker=new Faker();
        this.title =faker.book().title();
        this.author =faker.book().author();
        this.pages=faker.number().numberBetween(100,1000);
    }


    public String toString(){
        return "Book title: " + title + "\n"+"Author: " + author + "\n" +"Pages: " +pages;
    }




}
