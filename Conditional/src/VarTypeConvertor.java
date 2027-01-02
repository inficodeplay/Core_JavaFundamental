public class VarTypeConvertor {

    public static void main(String[] args){

        //  Integer to String
        var num = 108;
        var str = String.valueOf(num);
        str = "1";
        System.out.println(str);

        var numStr = Integer.valueOf(str);
        var doubleStr = Double.valueOf(str);

        var boolstr = Boolean.valueOf(str);
        System.out.println(boolstr);
        System.out.println(numStr);
    }
}
