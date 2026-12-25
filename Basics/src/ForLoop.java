public class ForLoop {
    public static void main(String[] args){
        // Triangle printing

        System.out.println("Triangle Printing");
        int n = 3;


//        for (int i = 0; i <= n; i++){
//            for (int j = n; j >= i; j--){
//                System.out.print("  ");
//            }
//
//            for (int k = 0; k <= i; k++){
//                System.out.print(" #  ");
//            }
//            System.out.println();
//        }
//
//        System.out.println(
//                "hello\n".repeat(5)
//        );

        // Optimized code
        // str.repeat(time)

        for (int i = 0; i <= n; i++){

            System.out.print("  ".repeat(n - i));

            System.out.println(" *  ".repeat(i + 1));
        }

    }
}
