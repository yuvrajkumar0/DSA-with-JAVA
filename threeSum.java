import java.util.*;
public class threeSum{
    public static void main(String[] args){
        
        int arr[] = {-1,0,1,2,-1,-4};
        int n=arr.length;
        Set<List<Integer>> set = new HashSet<>();
        for(int i=0; i<n; i++){
            for(int j=i+1; j<n; j++){
                for(int k = j+1; k<n; k++){
                    if(arr[i]+arr[j]+arr[k]==0){
                         List<Integer> temp = new ArrayList<>();
                        temp.add(arr[i]);
                        temp.add(arr[j]);
                        temp.add(arr[k]);
                        Collections.sort(temp);
                        set.add(temp);
                    }
                }
            }
        }
        System.out.print(set);
    }
}
