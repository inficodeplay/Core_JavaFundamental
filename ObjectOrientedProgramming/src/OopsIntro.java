import com.sun.tools.javac.Main;

public class OopsIntro{

    // Variable declared inside a class are called "attributes" or "fields"
    // attributes can be access by creating an object of the class
//    final int x = 5;   // final prevent to override or modify attributes
    int x = 5;
    public static void main(String[] args){

        // Create object of a class
        // we've to crate object of class to access variable of that class
        OopsIntro myObj = new OopsIntro();
        System.out.println(myObj.x);

        System.out.println("Modify attribute: ");
        myObj.x = 50;
        System.out.println(myObj.x);

        // Multiple Objects
        System.out.println("Multiple Object: ");


        OopsIntro myObj1 = new OopsIntro(); // Object 1
        OopsIntro myObj2 = new OopsIntro(); // Object 2
        myObj1.x = 55;
        // for multiple obj of one class, you can change the attribute values in one object, without affecting the attribute value in the other;

        System.out.println(myObj1.x);
        System.out.println(myObj2.x);

        // Multiple Class
        // both class java file must be in same folder
        OopIntro myOopfile = new OopIntro();
        System.out.println(myOopfile.y);


    }
}