public class arrryevenOdd {
    public static void main(String[] args) {

        int a[]={0,1,2,3,4,5,-1};

        for (int i=0;i<a.length;i++){
            if(a[i]%2==0){
                System.out.println(a[i]+"-"+ "Even Numbers");
            }
            else{
                System.out.println(a[i]+"-"+"ODD Numbers");

            }
        }
    }
}
