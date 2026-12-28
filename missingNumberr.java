public class missingNumberr {
    public static void main(String[] args){
        int arr[] = {3,0,1,2,5};
        int n = arr.length;
        int sum = n*(n+1)/2;
        int sum2=0;
        for(int i=0; i<n; i++){
            sum2= sum2+arr[i];
            
        }
        int missing = sum-sum2;
        System.err.println(missing);
    }
}
