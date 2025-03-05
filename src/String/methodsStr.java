package String;

import java.util.Arrays;

public class methodsStr {
    public static void main(String[] args) {
//        String s1,s2;
//        s1="welcome to java";
//        s2="Welcome";
////        System.out.println(s1.contains(s2)); //Contains method
//
////        System.out.println(s1==s2);
////        System.out.println(s1.equals(s2));
////        System.out.println(s1.equalsIgnoreCase(s2));  //ignorecase where ignored the case sentitive of the two string and comparing it
//
//        //replace
//        System.out.println(s1.replace('a','e') );
//        System.out.println(s1.replace("to","have"));
//
//        //Substring
//
//        System.out.println(s2.substring(2,7)); // start index start from 0 and end string start from 1
//
//        //convert toUpperCase and toLowerCase
//        System.out.println(s1.toUpperCase());

        //split

//        String a = "Hello @ 123 com";
//        int count=0;
//      //  String arr[] = a.split(" ");
//        //System.out.println(a.split(" "));
//        for ( int i=0;i<a.length();i++) {
//            if(a.charAt(i)=='l'){
//                count++;
//            }
//        }
//        System.out.println(count);

      //  String s = "Suhas @ hello 123";
//        int count = 0;
//        for (int i = 0; i < s.length(); i++) {
//            char ch=s.charAt(i);
//            char cha;
//            if (ch =='a' || ch =='e' || ch =='i' || ch =='o' || ch =='u') {
//                char c=ch;
//                String s1= String.valueOf(c);
//                String s2=s1.toUpperCase();
//                System.out.println(s2.toUpperCase());
//
//            }
//        String arr1[]=s.split(" ");
//        System.out.println(Arrarr1);
//
//      for (int i=0;i<s.length();i++){
//          char ch=s.charAt(i);
//          if (ch ==' ') {
//
//          }
//          System.out.println(ch);
//      }
        String s = "$15,230 01";
//        String replace = s.replace('$', ' ').replace(',', ' ');
//        System.out.println(replace);
//        String split[] = s.split(",");
//        String split1[] = split[0].split(",");
//        String split2[] = split[0].split(" ");
//        System.out.println(Arrays.toString(split));
//        System.out.print((split1[0]));
//        System.out.print((split2[1]));
        String a[]=s.split(" ");
        System.out.println(Arrays.toString(a));

        String name= "Hello World";
        String lowerc= name.toLowerCase();
        System.out.println(lowerc);
        boolean cont= lowerc.contains("hello");
        System.out.println(cont);

    }

        }
        //System.out.println(count);




