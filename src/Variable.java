public class Variable {
   public static void main(String[] args){
       byte age = 52;
       short distance = 14456;
       int amt = 9856000;
       long reg = 24103425004L;
       float dia = 2.5f;
       double freq = 14.4223002d;

//       System.out.println("Sum of amt & dia: " + amt + dia); // 98560002.5
//       System.out.println("Sum of amt & dia: " + (amt + dia)); // 9856002.0
//       Sentific notation using e or E
       System.out.println(33e3);

//       final boolean isCorrect = true;
//       isCorrect = false;
//       System.out.println(isCorrect);

       final char symbol = 'S'; // It can't reassigned further

       char myVar1 = 65, myVar2 = 66, myVar3 = 67;
//       System.out.println("char of 65: " + myVar1);
//       System.out.println("char of 66: " + myVar2);
//       System.out.println("char of 67: " + myVar3);



//   size taken by primitive 8 data type
//    byte --> 1byte | 8bits
//    short --> 2bytes
//    int --> 4 bytes
//    long --> 8 bytes
//    float --> 4bytes
//    double --> 8 bytes
//    char --> 2 bytes
//    boolean --> JVM dependent

//       var keyword automatically detect the types of variable based on the value you assign
       var leet = .34;
       System.out.println(((Object) leet).getClass().getSimpleName());

   }

}
