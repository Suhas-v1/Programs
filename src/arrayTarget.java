public class arrayTarget {
    public static void main(String[] args) {
        int[] arr={34,5,6,3,45,765,34,23,};
        int target=7659;
        int ans=targetElement(arr,target);
        System.out.println(ans);

    }
    static int targetElement(int[] arr, int number){

        for (int i=0;i<arr.length;i++) {
            if (number == arr[i]) {
                return i;
            }
        }
        return -1;
    }
}
