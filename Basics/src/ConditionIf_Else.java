public class ConditionIf_Else {

    public static void main(String[] args){
        // Student Grade system

        int score = Math.abs(-345);

        if (score > 480){
            System.out.println("Grade A+");
        } else if (score >= 300) {
            System.out.println("Grade A");
        }else if (score >= 250){
            System.out.println("Grade B");
        }else if (score >= 150){
            System.out.println("Grade C");
        }else{
            System.out.println("Fail !");
        }

        // Ternary Operator
        // variable = (condition) ? True : False;
        short age = -13;
        String result = (age <=0) ? "Invalid age"
                : (age >= 18) ? "Eligible" : "Not Eligible";
        System.out.println(result);
    }
}
