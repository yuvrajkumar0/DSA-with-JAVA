public class missingAndRepeating {
    public static void main(String[] args) {
        int arr[] = { 4, 3, 1, 6, 2, 1 };
        int n = 6;
        int sum = 0;
        int sum2=0;
        int repeat=0;
        

        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    repeat = arr[i];
                    break;
                }
            }

        }
        
            System.out.println("repeat number " + repeat);
        for(int i=0; i<=n; i++){
            sum = sum+i;
        }
        for(int i=0; i<arr.length; i++){
            sum2 = sum2+arr[i];
        }
        
        int missing =sum - (sum2-repeat);
         System.out.println("missing number " + missing);
    }
}
