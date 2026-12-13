import java.util.*;
public class majorityEleHashmap {
    public static void main(String[] args) {
        int arr[] = {1,1,1,2,2,3,3,3};
        int n= arr.length;
        int mm = (n/3) + 1;
        HashMap<Integer, Integer> map = new HashMap<>();
        List<Integer> is = new ArrayList<>();
        for(int i=0; i<n; i++){

        
        map.put(arr[i],map.getOrDefault(arr[i],0) + 1);
        if(map.get(arr[i])==mm){
            is.add(arr[i]);
        }
        if(is.size() == 2){
            break;
        }
    }
        System.out.println(is);

    }
}
