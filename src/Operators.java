public class Operators {
    public static void main(String[] args) {
        var x = 5;
        var y = 3;
//        System.out.println("Sum is: " + (x + y));
//        System.out.println("Diff is: " + (x - y));
//        System.out.println("Product is: " + (x * y));
//        System.out.println("Division is: " + (x / y));
//        System.out.println("Remainder is: " + (x % y));


        ++x;
        System.out.println("After ++x: " + x);
        System.out.println("test : " + x++);  // still 6;
        --x;
        System.out.println("After --x: " + x);
//      ++x increment first
//      x++ value first

//        x += y --> x = x + y; similarly
//        -=, *=, /=, %=
//        &=, |=, ^=, >>=, <<=
        x += 4;
//        System.out.println(x);

//        comparison operators
        System.out.println("is Hello == Hello: " + ("Hello" == "hello"));
        System.out.println("is x != y: " + (x != y));
        System.out.println("is x > y: " + (x > y));
        System.out.println("is x < y: " + (x < y));
//        similarly >= , <=

//        Logical Operators
//        && -> And(All condition must be true)
//        || -> OR (anyone condition must be true)
//        ! -> NOT (it return reverse result) true -> false

//        Order of Operations Precedence
//        1. ()
//        2. *, /, %
//        3. +, -
//        >, <, >=, <=
//        ==, !=
//        &&
//        ||
//        =





    }
}
