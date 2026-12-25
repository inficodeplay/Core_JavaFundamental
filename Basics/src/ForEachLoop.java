public class ForEachLoop {
    public static void main(String[] args){

// for-each loop exclusively to loop through elements in an array(or other data structure

        // for (type varName : arrayName){..code block}

        String string[] = {"Developer", "Git", "Env"};

        for (String element : string){
            System.out.println(element);
        }


// java does not support array literls using square bracks alone.
// you must declare an array using {} and new.
        for(short num : new short[]{10, 20, 30, 40, 50}){
            System.out.println(num);
        }


    }
}
