public class reverseNumber {
    public static void main(String[] args) {
        int num =121, res=0, temp=121;

        while (num!=0) {
            res =   num % 10 + res * 10 ;
            num = num / 10;
        }
        System.out.println(res);
        if(res==num){
            System.out.println("Palindrom");
        }
        else{
            System.out.println("Not a palindrom");
        }
    }
}
