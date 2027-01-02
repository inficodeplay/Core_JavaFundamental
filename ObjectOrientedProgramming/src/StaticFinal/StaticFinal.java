package StaticFinal;

public class StaticFinal extends Main{
    // Static is a method which belong to class itself, and there no need to create object of class to access it
    // static method, field can be access by 'className.field' and method call directly
    static void msg(){
        System.out.println("Static belongs to class.");
    }

    void display(){
        System.out.println("Non static typed method.");
    }

    // final -> can't change or modify
    final void sayHello(){
        System.out.println("Hello, StaticFinal");
    }



    public static void main(String[] args) {
//        ways to call method
//        StaticFinal.msg();
//        msg();

//        non statically type function only access by create object
//       new StaticFinal().display();

        // call name var of Main class
//        System.out.println(Main.name);

//        call override method form Main class
//        new Main().display();

//      call final method
//        new StaticFinal().sayHello();


    }
}
