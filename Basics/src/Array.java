public class Array {
    public static void main(String[] args){
        // To declare an array, defined the var type with square brackets [];

//        String[] cars;

        // now variable declared which holds an array of string.

        // now value can be place in a comma-separated list , inside {};

        String[] cars = {"Volvo", "BMW", "Ford", "Mazda"};
        short[] score = {34, 65, 23, 89, 22, 35};

        // Access the elements of array
        System.out.println(cars[0]);
        System.out.println(cars[1]);
        System.out.println(cars[2]);

        // Change an array element
        cars[0] = "Opel";

        // Array Length
        System.out.println("Car array's length: " + cars.length);

        // An array can be create by specifying its size with 'new'
        // This make an empty array with fixed No. of elements, which can be fill later;
        String[] animals = new String[4];
        animals[0] = "cat";
        animals[1] = "dog";
        animals[2] = "horse";
        animals[3] = "Lion";

        // With new
        String[] cars1 = new String[] {"Volvo", "BMW", "Ford", "Mazda"};

        // Shortcut (most common)
        String[] cars2 = {"Volvo", "BMW", "Ford", "Mazda"};

        // Loop through an array with for each
        for (String ele : cars2){
            System.out.println(ele);
        }

        // Multidimensional array
        int[][] myNum = {{1,2,3,5}, {4,6,7,2}};

        //access 2d array
        // lets access 7;
        System.out.println("myNum[1][2]: " + myNum[1][2]);

        // let change 3rd index of 2nd array(1 index array)
        System.out.println(myNum[1][3]);
        myNum[1][3] = 8;
        System.out.println(myNum[1][3]);

        // length
        System.out.println("length mynum[0]: " + myNum[0].length);
        System.out.println("length mynum[1]: " + myNum[1].length);

        // for each for 2d array
        int[][] myNumber = {
                {1,4,2},
                {3,6,8,5,2}
        };

        for (int[] row : myNumber){
            for (int num : row){
                System.out.println(num);
            }
        }
    }
}
