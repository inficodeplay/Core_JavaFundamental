import java.util.Scanner;

public class GuessNumber {
    static void play(){
        int targetNum = (int)(Math.random()*200) + 1;
//        System.out.println(targetNum);

        Scanner scanner = new Scanner(System.in);
//        System.out.print("Enter Number: ");

        int number = 0;
        while(targetNum != number){
            System.out.print("Enter Number: ");
            number = scanner.nextInt();
//            System.out.println("you've entered: " + number);

            if (targetNum == number){
                System.out.println("Congrats, You're Winner.");
            }else if (targetNum > number){
                System.out.println("your number is less than target.");
            }else if (targetNum < number){
                System.out.println("your number is greater than target.");
            }
        }

        scanner.close();
    }

    public static void main(String[] args){
        // method static hai to object banane ki jaruat nhi hai

//        GuessNumber myObj = new GuessNumber();
//        myObj.play();
        System.out.println("Guess Number between 1 - 200");
        play();
    }
}
