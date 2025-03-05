import java.util.Arrays;

public class arryElementRepetation {

    public static void main(String[] args) {

        int repElement = 2;
        int count=0;
        int[] a = {1, 2, 3, 1, 4, 5, 5};
        for (int x: a){

            if (x==repElement){
                count++;
            }

        }
        System.out.println(count);
    }
}
