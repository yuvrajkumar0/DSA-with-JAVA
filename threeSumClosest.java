public class threeSumClosest {
    public static void main(String[] args) {
        int nums[]= { -1,2,1,-1};
       int target =1;
        int n= nums.length;
        int close = nums[0]+ nums[1]+ nums[2];
        for(int i=0; i<n-2; i++){
            int p= i+1;
            int q = n-1;

           
            while(p<q){
                long sum = (long) nums[i]+ nums[p]+ nums[q];
               if(Math.abs((long) target-sum)<
                Math.abs((long)target-close)){
                    close= (int)sum;
                }  
           if (sum > target) {
                    q--;
                } else if (sum < target) {
                    p++;
                } else {
                    System.out.println("target equal sum");
                }
            }
        }

        System.out.println(close);
    }
}