public class TypeCasting {
    public static void main(String[] args){
//        Widening Casting (automatic) smaller type to larger type size
        int myInt = 90;
        double myDouble = myInt; // Automatic casting: int to double

//        Narrowing Casting (manual)
        double myDob = 9.78d;
        int myNum = (int) myDob; // Manual casting: double to int

        System.out.println("Double type: " + myDob);
        System.out.println("Double to int: " + myNum);
    }
}
