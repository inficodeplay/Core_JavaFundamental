// There are four access modifier
// > default
// > public
// > private
// > protected
// Encapsulation is an OOP concept in which data and the methods that operate on it are grouped into a single class,
// and direct access to the data is restricted to control how it is read or modified;

// ek hi class me data/ methods ko directly access dene bazye controlled access dena

class Student{
    private int rollNo;
    private String name;

    // setter
    public void setRollNo(int x){ rollNo = x;}
    public  void setName(String str){ name = str;}

    // getter
    public int getRollNo(){ return rollNo;}
    public String getName(){ return name; }

}


public class Encapsulation {

    public static void main(String[] args){
        //Create two object student1 & student2

        Student student1 = new Student();
        Student student2 = new Student();

        // set Student1
        System.out.println("Student1 details");
        student1.setName("Suraj");
        student1.setRollNo(700457);
        System.out.println(student1.getName());
        System.out.println(student1.getRollNo());

        // set Student2
        System.out.println("Student2 details");
        student2.setName("Kanchan");
        student2.setRollNo(9603856);
        System.out.println(student2.getName());
        System.out.println(student2.getRollNo());
    }
}
