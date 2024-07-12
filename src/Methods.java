import java.util.Scanner;

public class Methods {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number one ");
        int val1=sc.nextInt();
        System.out.println("Enter the number one ");
        int val2=sc.nextInt();
        int sum=main1(val1,val2);
        System.out.println(sum);

        Methods obj=new Methods();
        double mul=obj.main2(val1,val2);
        System.out.println(mul);
    }
    public static int main1(int a,int b){
        return a + b;
    }
    public double main2(double x ,double y){
        return x * y;
    }
}
