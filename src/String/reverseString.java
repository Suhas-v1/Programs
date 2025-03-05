package String;

public class reverseString {
    public static void main(String[] args) {

        String name="Suhas";
        String res="";
        System.out.println(name.length());
        for (int i=name.length()-1; i>=0;i--){
        res=res+name.charAt(i);
        }
        System.out.println(res.toString());
    }
}
