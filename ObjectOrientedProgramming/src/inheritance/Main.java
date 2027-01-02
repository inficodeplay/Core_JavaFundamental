package inheritance;

class Bogatti extends Car{
    private int year = 2027;
    void horn(){
        System.out.println("PEee..");
    }

}

public class Main {
    public static void main(String[] args){
        System.out.println("WelCome to Inheritance session.");

        Bogatti bogaObj  = new Bogatti();
        System.out.println(bogaObj.getModel());
        System.out.println(bogaObj.getModel());
        System.out.println(bogaObj.getColor());

        bogaObj.setMaxSpeed(950);
        System.out.println(bogaObj.getMaxSpeed());
    }
}
