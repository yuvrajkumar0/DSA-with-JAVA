// public class missingNumberr {
//     public static void main(String[] args){
//         int arr[] = {3,0,1,2,5};
//         int n = arr.length;
//         int sum = n*(n+1)/2;
//         int sum2=0;
//         for(int i=0; i<n; i++){
//             sum2= sum2+arr[i];
            
//         }
//         int missing = sum-sum2;
//         System.err.println(missing);
//     }
// }
public class missingNumberr {
    public static void main(String[] args){
         int arr[] = {3,1,1,2,5};
         int n = arr.length;
         long sn = (n*(n+1))/2;
         long s = 0;
         long s2=0;
         long s2n = (n*(n+1)*(2 * n+1))/6;
         for(int i=0; i<arr.length; i++){
            s+= arr[i];
            s2+= (long) arr[i] * (long) arr[i];
         }

         long val1= s-sn;
         long val2 = s2-s2n;

         val2 = val2/val1;
         long x = (val1 + val2)/2;
         long y = x-val1;
         System.out.println( "Reapting " + x);
         System.out.println( "Missing " + y);
    }
}