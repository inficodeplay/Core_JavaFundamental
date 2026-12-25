public class DoWhileLoop {
    public static void main(String[] args){
        // do while loop execute the code block once before checking condition;
        // it will repeat loop as long as the condition is true

        // it wil execute the code block at least once even condition is false;

        int i = 10;

        do{
            System.out.println("i is " + i);
            i++;
        }while (i < 5);


        do {
            System.out.println(i);
            i--;
        }while (i >= 6);





    }
}
