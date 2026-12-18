public class subarraysSumEqualK {
     public static void main(String[] args){
        int arr[]= {9,4,20,3,10,5};
        int k = 33;
        int cnt = 0;
        for(int i=0; i<arr.length; i++){
            int sum=0;
            for(int j=i; j<arr.length; j++){
                sum+=arr[j];
                if(sum==k){ 
                    cnt++;
                }
            }
        }
        System.out.print(cnt);
     }
}
