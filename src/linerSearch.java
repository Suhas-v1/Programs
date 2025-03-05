public class linerSearch {
    public static void main(String[] args) {

        int a[] = {1, 2, 3, 4, 5,5};
        int target = 5;
        int flag = 0;
//        for (int i = 0; i < a.length; i++) {
//            if (a[i] == target) {
//                System.out.println("Element found");
//                flag = 1;
//                break;
//            }
//        }

        //Enchanged for loop
        for (int x :a){
            if (x == target) {
                System.out.println("Element found");
                flag = 1;
                break;
            }
        }

        if (flag == 0) {
            System.out.println("elemeent not found");
        }

    }
}

