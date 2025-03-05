package String;

public class PalindromString {
    public static void main(String[] args) {
        String s1="malayalam";
        String res = "";
        for (int i=s1.length()-1;i>=0;i-- ){
            res=res+s1.charAt(i);
        }
        System.out.println(res);
        if(res.equals(s1)){
            System.out.println("Palindorm");
        }
        else {
            System.out.println("Not Palindorm");

        }
    }
}
