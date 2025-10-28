package hackerExample;

import java.util.Scanner;

public class SeriesMathEx {

    static int indexPower(int c) {
        int res = 1;
        for (int i = 0; i < c; i++) {
            res*=2;
        }
        return res;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        //int t=in.nextInt();
        for (int i = 0; i < 1; i++) {
            int a = in.nextInt();
            int b = in.nextInt();
            int n = in.nextInt();

            int term=a;
            for (int j=0;j<n;j++){
                int ans=b * indexPower(j);
                term +=ans;
                System.out.print(term + " ");
            }
            System.out.println();
        }
        in.close();
    }
}

