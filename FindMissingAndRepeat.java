public class FindMissingAndRepeat {
    public static void main(String[] args) {
        int nums[] = {6,4,5,3,1,1};
        int n = nums.length;
        int missing = -1;
        int repeating = -1; 
        int frequent[]= new int[n+1];
        for(int i=0; i<n; i++){
            frequent[nums[i]]++;
        }
        for(int i=0; i<n; i++){
            if(frequent[i]==2)  
              repeating = i;  
            if(frequent[i]==0)  
               missing = i; 
        }
        for(int i=0; i<n; i++){
            if(repeating != -1 &&  missing !=-1 ){
                break;
            }
        }
        System.out.println(" Repeating No " + repeating);
        System.out.println(" missing No " + missing);

    }
}
