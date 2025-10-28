package String;

public class StringDifference {

    public static void main(String[] args) {

        String s1 = "jaia";
//        String s2 =new String("java");
//
//        System.out.println(s1==s2);
//        System.out.println(s1.equals(s2));
        char ch = s1.charAt(2);
        System.out.println(ch);

        if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {

            String ch1=String.valueOf(ch);
            String upperCase = ch1.toUpperCase();
            System.out.println(ch);

            System.out.println(upperCase);

            System.out.println();
        }else{
            System.out.println(false);
        }
    }
}
