package collections;

import java.util.ArrayList;
import java.util.Iterator;

public class CollectionList {

    public static void main(String[] args) {

        ArrayList list=new ArrayList();
        list.add(100);
        list.add("java");
        list.add('v');

        Iterator it=list.iterator();

        System.out.println(it.next()); //Return the first element of the arraylist

        while (it.hasNext()){
            System.out.println(it.next());
        }



//        for (Object x :list){
//            System.out.println(x);
//        }

    }
}
