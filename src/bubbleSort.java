import java.util.Arrays;

public class bubbleSort {
    public static void main(String[] args) {

        int a[] = {6,8,3,5,1};
        System.out.println("Before sort");
        System.out.println(Arrays.toString(a));

        System.out.println("After sort");

        for (int i=0;i<a.length-1;i++){
            for (int j=0;j<a.length-1;j++){
                if (a[j]>a[j+1]){
                    int temp=a[j];
                    a[j]=a[j+1];
                    a[j+1]=temp;
                }
            }
        }
        System.out.println(Arrays.toString(a));


    }
}
