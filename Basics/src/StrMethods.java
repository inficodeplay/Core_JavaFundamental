public class StrMethods {
    public static void main(String[] args){
        String alpha = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";

//        str.length() --> length of string
        System.out.println("Length of alphabets: " + (alpha.length()));

//        str.toUpperCase(), str.toLowerCase()
        String $case = "ballia, begusarai";
        System.out.println("toUpperCase(): " + ($case.toUpperCase()));
        System.out.println("toLowerCase(): " + ($case.toLowerCase()));

//        indexOf(str/char)
        System.out.println("Index of begusarai: " + ($case.indexOf("begusarai")));

//        charAt(index)
        System.out.println("CharAt 8: " + $case.charAt(8));

//        str.equals(Str)
        System.out.println("is Hello.equals(\"hello\"): " + "Hello".equals("hello"));

//        str.trim()
        System.out.println("\"  Hello  \".trim(): " + "   Hello   ".trim());

//        concat(str)
        var a = "Hello, ";
        var b = "World";
        System.out.println("\"Hello, \".concat(\"World\"): ".concat(a.concat(b)));
    }
}
