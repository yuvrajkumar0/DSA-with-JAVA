public class firstAndsecond {
    public static int position(int arr[], int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                System.out.println("First Position:" + i);
            }
        }
        return -1;

    }

    public static void main(String[] args) {
        int arr[] = { 5, 7, 7, 8, 8, 10 };
        int target = 8;
        int result= position(arr,target);
        

    }
}
