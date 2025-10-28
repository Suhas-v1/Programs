import java.util.Scanner;

public class Fact {

    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        System.out.println("================================");

        String s = "";
        int num = 0; // Initialize num to avoid errors
        String s2 = "";
        String s1 = "";

        for (int i = 0; i < 3; i++) {
            s = sc.next();
            num = sc.nextInt();

            s1 = Integer.toString(num);
            if (s1.length() < 2) {
                s2 = "0"+ "0" + s1;
            } else if (s1.length()< 3) {
                s2 = "0" + s1;
            } else {
                s2 = s1;
            }
            String plus=" ";
            for (int j=0;j<14-s.length();j++){
                plus= plus +" ";
            }
            //System.out.println(s +"   "+ s2); // Print formatted output
            System.out.println(s+plus+s2);

        }

        System.out.println("================================");
    }
}


