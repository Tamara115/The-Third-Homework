package org.Task7;

import net.datafaker.Faker;

public class Product {
    double price;
    double discount;

    public Product() {
        Faker faker = new Faker();
        this.price = faker.number().randomDouble(2, 5, 1000);
        this.discount = faker.number().randomDouble(2, 0, 100);


    }

    public double getDiscountedPrice() {
        if (discount < price) {
            return price - discount;
        } else {
            return 0;

        }
    }
}
