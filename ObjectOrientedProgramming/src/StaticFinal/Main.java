package StaticFinal;

public class Main {
    // StaticFinal class inherits form Main class.
    // Main is the parent (superclass), and StaticFinal is the child (subclass)

    static String name = "Suraj";

    void display(){
        // we're override display method
        System.out.println("Non static method form Main class");
    }

//    final void sayHello(){        // Can't change or override
//        System.out.println("Hello Main");
//    }
//




    public static void main(String[] args) {
//        System.out.println(Main.name);
        new Main().display();
    }
}
