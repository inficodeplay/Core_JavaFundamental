public class Recursion {
    static int sum(int x)  {
        if (x == 0) return 0;
        return x + sum(x - 1);
    }


    // we can't do this bcs return type is void
//    static void Sum(int x){
//        if (x == 0) return;
//        System.out.println(x + Sum(x - 1));
//    }

    static void test(int y){
        if (y == 0) return;
        System.out.println("start: " + y);
        test(y - 1);
        System.out.println("End; " + y);

    }

    // count down
    static void countDown(int n){
        if (n == 0) return;
        System.out.println(n);
        countDown(n - 1);
    }

    // count Up
    static void countUp(int num){
        if (num == 0) return;
        countUp(num - 1);
        System.out.println(num);
    }

    // factorial
    static int factorial(int fn){
        if (fn == 0) return 1;
        return fn*factorial(fn - 1);
    }

    static int sumDigit(int n){
        if (n == 0) return 0;
        return (n % 10) + sumDigit(n/10);
    }


    public static void main(String[] args){
//        System.out.println(sum(5));
//        test(5);
//        countDown(5);
//        countUp(5);
//        System.out.println(factorial(5));
        System.out.println(sumDigit(123));
    }
}
