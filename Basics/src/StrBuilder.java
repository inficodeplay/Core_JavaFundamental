public class StrBuilder {

    public static void main(String[] args){
// StringBuilder is string that can be change. (mutable)
        StringBuilder stringBuilder = new StringBuilder("Hello");

        System.out.println(stringBuilder);
// str.append(str)
        stringBuilder.append(" World");
        System.out.println("str.append(): " + stringBuilder);
// str.replace(start, end, text), str.insert(position, text), str.delete(start, end)

        StringBuilder stringBuilder1 = new StringBuilder("I am learning Java, want to become java Developers.");
        // sb.delete(start, end)
        System.out.println(stringBuilder1);
        System.out.println("delete \'s\': ");
        stringBuilder1.delete(stringBuilder1.indexOf("s"), stringBuilder1.length() - 1);
        System.out.println(stringBuilder1);

        // toString() it turn StringBuilder into normal String to use String methods like toUpperCase()...
        var str = stringBuilder1.toString();

        // Reverse();
        System.out.println(stringBuilder.reverse());

        // str.insert(position, text)
        stringBuilder1.insert(18, " Programming Language");
        System.out.println(stringBuilder1);

        // replace(start, end, text)
        stringBuilder1.replace(41,55, "aspiring");
        System.out.println(stringBuilder1);

    }
}
