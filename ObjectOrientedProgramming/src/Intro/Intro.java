package Intro;

    // Variable declared inside a class are called "attributes" or "fields"
    // attributes can be access by creating an object of the class

import javax.xml.namespace.QName;

public class Intro {

    //    final int x = 5;           // final prevent to override or modify attributes
    int id;
    String name;
    double price;
    double weight = 0.55;




    public static void main(String[] args){

        // Create object of a class to access variable of that class
        Intro product1 = new Intro();

        product1.id = 10015;
        product1.name = "ChefVegMomos";
        product1.price = 1200.23;

        System.out.printf("Product1 :\nid = %d\nname = %s\nprice = %.2f\n", product1.id, product1.name, product1.price);

        // Multiple Objects
        Intro product2 = new Intro();
        Intro product3 = new Intro();
//        Intro product4 = new Intro();
//        Intro product5 = new Intro();

        System.out.printf("\nproduct2: %.2f\n", product2.weight);

        // for multiple obj of one class, you can change the attribute values in one object, without affecting the attribute value in the other;
        product3.weight = 067d;
        System.out.printf("\nproduct3: %.2f\n", product2.weight);

        // we access another multiple classes both java class file must be in same folder
        Books book = new Books();
        System.out.printf(
                "\nFrom class Books\nSubject: %s\nBranch: %s\nClass: %d\n",
                book.sub, book.branch, book.std
        );

        Fruits  fruits = new Fruits();
        System.out.printf(
                "\nFrom Furits: -\nName: %s\nQuality: %c\nUnits: %d",
                fruits.name, fruits.quality, fruits.units
        );



    }
}