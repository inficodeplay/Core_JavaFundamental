public class Construtor {
    private String name;

    private int rollNumber;

    private int age;

    // Parameterize constructor or constumize constructor
    // construtor doesn't have any type
    public Construtor(String name, int rollNo, int age){
        if (name == ""){
            System.out.println("Invaild Name");
            return;
        }else{
            this.name = name;
        }


    }

    public String getName(){ return this.name;}
    public int getrollNumber(){return  this.rollNumber;}
    public int getAge(){return this.age;}

    // Overloaded Contructor


    public static void main(String[] args){
//        Construtor myObj = new Construtor(); // Default constructor

//        System.out.println("Default constractor: ");
//        System.out.println(myObj.name);
//        System.out.println(myObj.rollNumber);
//        System.out.println(myObj.age);

        Construtor myObject = new Construtor("", 700457, 22);
        System.out.println(myObject.getName());
        System.out.println(myObject.getrollNumber());
        System.out.println(myObject.getAge());
        
    }
}
