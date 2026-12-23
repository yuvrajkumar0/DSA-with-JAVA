import java.util.*;
public class singleNumber {
    public static void main(String[] args) {
        int nums[] = {2,2,3,2};
         
        
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<nums.length; i++){
            int cnt = 0;
            if(map.containsKey(nums[i])){
                cnt = map.get(nums[i]);
            }
            map.put(nums[i],cnt+1);
            
        }
        for (int i = 0; i < nums.length; i++) {
            if (map.get(nums[i]) == 1) {
                 System.out.println(nums[i]);
                 break;
            }
        }
    }
}