import java.util.*;

public class overLapping {
    public static void main(String[] args){
        int [][] arr = {
            {1,3},
             {2,6},
              {8,10},
               {9,11},
                {15,18}
        };
        Arrays.sort(arr,(a,b)-> Integer.compare(a[0],b[0]));
        int n = arr.length;
        int index = 0;
        for(int i=0; i<n; i++){
            if(index ==0 || arr[i][0]> arr[index-1][1]){
                arr[index][0] = arr[i][0];
                arr[index][1] = arr[i][1];
                index++;
            }
            else{
                arr[index-1][1] = Math.max(
                    arr[index-1][1],
                    arr[i][1]
                );
            }
        }
        System.out.println("Merged Intervals:");
        for(int i=0; i<index; i++){
            System.out.println("[" + arr[i] [0] + ", " + arr[i][1] + "]");
        }
     }
 }

