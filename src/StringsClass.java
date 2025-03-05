public class StringsClass {
    public static void main(String[] args) {

        String name= "Suhas";
        String lastNmae= "Suhas";

        //String pool as the string object is same as it will create one memory space to access the string object

//        if (name == lastNmae){
//            System.out.println("true");
//        }
//        else {
//            System.out.println("false");
//        }

        for (int i=0; i<26;i++) {
            String ch = (String) ("a" + i);
            System.out.print(ch);
        }



    }
}
