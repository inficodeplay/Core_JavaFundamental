public class MathMethods {
    public static void main(String[] args){
//        Math.max(x, y) | Math.min(x, y) | Math.sqrt(x) | Math.abs(x) | Math.pow(x,y) | Math.round(x) | Math.random()
        System.out.println("Math Methods");
        short x = 49;
        short y = 45;
        System.out.printf("x = %d, y = %d\n", x, y);
        System.out.println("Math.max(x,y) = " + (Math.max(x,y)));
        System.out.println("Math.min(x,y) = " + (Math.min(x,y)));
        System.out.println("Math.abs(x-y) = " + (Math.abs(x-y)));
        System.out.println("Math.sqrt(x) = " + (Math.sqrt(x)));
        System.out.println("Math.pow(x,2) = " + (Math.pow(x,2)));
        System.out.println("Math.random() = " + (Math.random()));
//        Math.random() returns 0 to 1 value
//        this will return 1 to 100 random number
//        Math.random() returns a double. To get Int you need cast with (int)
        int random = (int) (Math.random() * 101);
        System.out.println("Random Integers: " + random);
        
    }
}
