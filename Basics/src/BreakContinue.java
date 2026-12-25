public class BreakContinue {
    public static void main(String[] args){
        // break -> Immediately exit the loop.
        // continue -> skips the current iteration move to the next iteration

        // Skip even number
        System.out.println("skip even Number: ");
        int n = 20;
        for (int i = 1; i <= n; i++){
            if (i%2 == 0){
                continue;
            }

            System.out.println(i);
        }

        System.out.println();
        System.out.println("Stop at a specific number 12");
        for (int i = 1; i < n; i++){
            if (i == 12){
                break;
            }
            System.out.println(i);
        }


        int[] number = {11, 17, 23, 28, 35, 42, 51};
        for (int num : number){
            if (num%2 == 0 && num%7 == 0){
                System.out.println(num);
                break;
            }

        }

        // skip negative number
        System.out.println("Skip -ve Number: ");
        int[] num = {10, -5, 20, -8, 30, 40, -2};
        int sum = 0;
        for (int number1 : num){
            if (number1 < 0){
                continue;
            }
            sum += number1;
            System.out.println(number1);
        }
            System.out.println("Sum: " + sum);

        // Number Guessing simulation
        System.out.println("Number Guessing simulation");
        int secretNum = 25;
        for (int i = 1; i <= 50; i++){
            if (i != secretNum){
                continue;
            }
            System.out.println("Number Found: " + i);
            break;
        }

        System.out.println();
        System.out.println("Print all prime no. between 1 to 50");
        System.out.println("Prime numbers between 1 to 50:");

        for (int i = 2; i <= 50; i++) {

            boolean isPrime = true;

            for (int j = 2; j * j <= i; j++) {

                if (i % j == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (!isPrime) {
                continue;
            }

            System.out.print(i + " ");
        }
    }
}
