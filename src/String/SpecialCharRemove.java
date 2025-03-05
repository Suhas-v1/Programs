package String;

public class SpecialCharRemove {

    public static void main(String[] args) {

        String s1= "Suhas$12d";
        char ch;
        String add="";
        for (int i=0;i<s1.length();i++){
            ch=s1.charAt(i);
            if (ch=='$' || ch=='1' || ch=='2'){
                continue;
            }
            System.out.println(ch);
        }
    }
}