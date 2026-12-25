public class MethodOverloading {
// Multiple methods can have the same name with different parameters
    static void multiply(int x, int y){
        System.out.println(x*y);
    }

    static void multiply(int x, int y, int z){
        System.out.println(x*y*z);
    }

    static void multiply(double x, double y){
        System.out.println(x*y);
    }

// Area finder
    static void area(int side){
        System.out.println(side*side);
    }
    static void area(int length, int breadth){
        System.out.println(length*breadth);
    }
    static void area(double radius){
        System.out.println(Math.PI*radius*radius);
    }


    public static void main(String[] args){
//        System.out.println(Math.PI);
        multiply(3,6);
        multiply(2.3, 2);
        multiply(2,3,5);


    }


}
