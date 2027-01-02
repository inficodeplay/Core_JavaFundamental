public class Student {
    private String name;
    private int age;

    static void call(){
        System.out.println("Ringing...");
    }

    public Student(String name, int age){
        if (!name.matches("[a-zA-Z]+")){
            System.out.println("Invalid Name");
            return;
        }else{
            this.name = name;
            System.out.println(name);
        }

        if (!String.valueOf(age).matches("[1-9]+")){
            this.age = age;
        }
    }

    public static void main(String[] args){

        new Student("Sura%j", 22);

        Student student = new Student("suraj", 144);
        student.call();

    }
}
