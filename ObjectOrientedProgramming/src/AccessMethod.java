public class AccessMethod {
    static void msg(){
        System.out.println("Hello, Message printed");
    }

    static void max(double speed){
        System.out.println("Max speed: " + speed);
    }

    public static void main(String[] args) {
        // Access Method with an object
        AccessMethod.msg();

        System.out.println(">> By Creating object");
        AccessMethod myMethod = new AccessMethod();
        myMethod.msg();
        myMethod.max(250);

        // Multiple Classess
        OopIntro myMsg = new OopIntro();
        myMsg.message();
    }
}
