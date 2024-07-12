public class returnStringPassBoolen {
    public static void main(String[] args) {
        String s="java";
        String methods=m1(false);
        System.out.println(methods);
        int sum=m2("java");
        System.out.println(sum);
    }

    public static String m1(boolean a){
        String s="Java";
        return s;
    }
    public static int m2(String s2){
        int a=20, b=50;
        return a+b;
    }
}