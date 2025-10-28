public class program1 {
    public static void main(String[] args) {
        int a[]= new int[]{65};
        System.out.println(a.length);

        for (int i=0;i<a.length;i++) {
            String res = "";
            if (a.length < 2) {
                res =  "0" + a[i] ;
            }
            System.out.println(res);
        }
        //System.out.println(res);


    }
}
