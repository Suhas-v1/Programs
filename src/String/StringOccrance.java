package String;

public class StringOccrance {
    public static void main(String[] args) {
        String s = "suhas hello world hejdk";
        int count = 1;

        //Count of occurance of the string.
//        for (int i=0;i<s.length();i++){
//            count++;
//        }

        //Count of the words in the string
        for (int i=0;i<s.length();i++){
            if (s.charAt(i)==' '){
                count++;
            }

    }
        System.out.println(count);
    }
}
