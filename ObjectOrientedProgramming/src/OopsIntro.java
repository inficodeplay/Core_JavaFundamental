import com.sun.tools.javac.Main;

public class OopsIntro{
    int x = 5;
    public static void main(String[] args){

        // Create object of a class
        // we've to crate object of class to access variable of that class
        OopsIntro myObj = new OopsIntro();
        System.out.println(myObj.x);

        // Multiple Objects
        System.out.println("Multiple Object: ");
        OopsIntro myObj1 = new OopsIntro(); // Object 1
        OopsIntro myObj2 = new OopsIntro(); // Object 2
        System.out.println(myObj1.x);
        System.out.println(myObj2.x);

        // Multiple Class
        // both class java file must be in same folder
        OopIntro myOopfile = new OopIntro();
        System.out.println(myOopfile.y);


    }
}