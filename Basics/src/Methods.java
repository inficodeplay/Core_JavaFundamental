public class Methods {
    // A method must be declared within a class.
    // It is defined with the name of the method followed by parentheses ()
    // Java provides some pre-defined methods, such as System.out.println();

    static void myMethod(){
        System.out.println("myMethod Executed !");
    }

    static void greet(String name){
        System.out.println("Hello, " + name);
    }

    static void check(String name, int age){
        if (age < 0){
            System.out.println("Invalid age.");
        }else if (age >= 18){
            System.out.println(name + "Your're Elegible" + age );
        }
    }


    static int sum(int x, int y){
        return x + y;
    }









    public static void main(String[] args){
        // calling myMethod
        myMethod();
//        myMethod();
//        myMethod();

        greet("Suraj");
        check("Suraj", 23);
        sum(3 , 8);
    }
}
