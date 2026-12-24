import java.util.*;
public class mergeSortedArr {
    public static void main(String[] args) {
         int arr1[] = {1,3,5,7};
         int n = arr1.length;
         int arr2[]={0,2,6,8,9};
         int m = arr2.length;
         int left = n-1;
         int right = 0;
         while(left>= 0 && right<m){
            if(arr1[left]>arr2[right]){
                int temp = arr1[left];
                arr1[left]=arr2[right];
                arr2[right]=temp;
                left--;
                right++;
            }else{
                break;
            }
            Arrays.sort(arr1);
            Arrays.sort(arr2);
            System.out.println("First Array: " + Arrays.toString(arr1));
             System.out.println("Second Array: " + Arrays.toString(arr2));


         }
         
    }
}
