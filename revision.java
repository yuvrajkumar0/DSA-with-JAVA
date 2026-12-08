
/*public class revision {
    public static void main(String[] args) {
        // sum of all element in the array:
        int arr[] = {1,2,3,4,5,6,7,8,9,10};
        int sum=0; 
        for(int i=0; i<arr.length; i++){
            sum += arr[i];
        }
        System.out.println(sum);
    }
}
    

 public class revision {
    public static void main(String[] args) {
    
        // find even element in the given array:
         int arr[] = {1,2,3,4,5,6,7,8,9,10};
         for(int i=0; i<arr.length; i++){
            if(arr[i] % 2==0){
                System.out.println(arr[i]);
            }
         }
    }
}
    


 public class revision {
    public static void main(String[] args) {
         // find odd element in the given array:
         int arr[] = {1,2,3,4,5,6,7,8,9,10};
         for(int i=0; i<arr.length; i++){
            if(arr[i] % 2==1){
                System.out.println(arr[i]);
            }
         }
    }

}
    
public class revision {
    public static void main(String[] args) {
        // add two arrays:
         int arr1[] = {1,2,3,4,5};
         int arr2[] = {1,2,3,4,5};
         
         for(int i=0; i<arr1.length; i++){
            
              arr1[i]=  arr1[i] + arr2[i];
            System.out.println(arr1[i]);
         }
          
    }
}
    
public class revision {
    public static void main(String[] args) {
        // subtract arrays:
         int arr1[] = {1,2,3,4,5};
         int arr2[] = {11,21,23,44,55};
          
         for(int i=0; i<arr1.length; i++){
            
              arr1[i]=  arr2[i] - arr1[i];
            System.out.println(arr1[i]);
         }
          
    }
}
    
    
public class revision {
    public static void main(String[] args) {
        // do bobble sort:
        int arr[] = {111,21,223,4,55};
        for(int i=0; i<arr.length-1; i++){
            for(int j=0; j<arr.length-1-i; j++){
                if(arr[j]>arr[j+1]){
                int temp = arr[j];
                arr[j] = arr[j+1];
                arr[j+1] = temp;
                }
                  
            }
            
        }
        for(int i=0; i<arr.length; i++){
            System.out.println(arr[i]);
        }

    }
}


public class revision {
    public static void main(String[] args) {

        // check this array is sorted or not:
        int arr[] = {1,2,3,4,5,6,7,8,9};
        boolean check =true;
        for(int i=0; i<arr.length-1; i++){
            if(arr[i]>arr[i+1]){
                check =false;
                break;
            }
        }
        if(check){
            System.out.println("This array is  sorted:");
        }else{
            System.out.println("This array is not sorted:");
        }
    }
}
    

import  java.util.*;
public class revision {
    public static void main(String[] args) {
        int arr1 [] = {1,9,1,2,3,4,5,7,3};
        int arr2 []= {2,3,4,4,5,6};

        Set<Integer> set = new HashSet<>();
        for(int i=0; i<arr1.length; i++){
            set.add(arr1[i]);

        }
        for(int i=0; i<arr2.length; i++){
            set.add(arr2[i]);

        }
        ArrayList <Integer> union  = new ArrayList<>(set);
         System.out.println(union);
    }
}
    
import  java.util.*;
public class revision {
    public static void main(String[] args) {
        int arr1 [] = {1,2,3,4,5,6,3};
        int arr2 []= {3,4,5,6,7};

        ArrayList<Integer> intersection = new  ArrayList<>();
         int i=0; 
         int j=0;
         while (i<arr1.length && j<arr2.length) {
            if(arr1[i]<arr2[j]){
                i++;
            }else if(arr1[i]>arr2[j]){
                j++;
            }else{
                intersection.add(arr1[i]);
                i++;
                j++;
            }
         }
         System.out.println("Intersection " + intersection);
    }
}
// Find The Missing Number:

public class revision {
    public static void main(String[] args) {
        int num [] = {1,2,4,5};
        int sum1 = 0;
        int sum2 = 0;
        
        for(int i=1; i<=5; i++){
             sum1 = sum1+i;
        }

           for(int i=0; i<num.length; i++){
             sum2 = sum2+num[i];
        }
        int missingNumber = sum1-sum2;
         System.out.println("Missing Number is " + missingNumber);
  

    }
}
    
   // Find Missing Number:
   public class revision {
    public static void main(String[] args) {
        int num []= {1,2,4,5};
        int n = 5;
        int sum = n*(n+1)/2;
        int s2 = 0;
        for(int i=0; i<num.length; i++){
         s2 = s2+num[i];
        }
        System.out.println("Missing Number is: " + (sum-s2));
    }
}
    
   public class  revision{

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 2, 4, 5, 3, 6};

        System.out.print("Duplicate elements: ");

        for (int i = 0; i < arr.length; i++) {

            for (int j = i + 1; j < arr.length; j++) {

                if (arr[i] == arr[j]) {
                    System.out.print(arr[i] + " ");
                    break;
                }
            }
        }
    }
}
    
   public class revision {

    public static void main(String[] args) {

        int[] arr = {1, 2, 2, 3, 1, 4, 2};

        boolean[] visited = new boolean[arr.length];

        for (int i = 0; i < arr.length; i++) {

            if (visited[i]) {
                continue;
            }

            int count = 1;

            for (int j = i + 1; j < arr.length; j++) {

                if (arr[i] == arr[j]) {
                    count++;
                    visited[j] = true;
                }
            }

            System.out.println(arr[i] + " → " + count);
        }
    }
}
    
   import java.util.Scanner;

public class revison{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of terms: ");
        int n = sc.nextInt();

        int a = 0;
        int b = 1;

        System.out.print("Fibonacci Series: ");

        for (int i = 1; i <= n; i++) {

            System.out.print(a + " ");

            int c = a + b;
            a = b;
            b = c;
        }
    }
}

public class revision {

    public static void main(String[] args) {

        int[] arr = {45, 12, 78, 23, 9, 56};

        int max = arr[0];
        int min = arr[0];

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] > max) {
                max = arr[i];
            }

            if (arr[i] < min) {
                min = arr[i];
            }
        }

        System.out.println("Maximum = " + max);
        System.out.println("Minimum = " + min);
    }
}
    

public class revision  {

    public static void main(String[] args) {

        int[] arr = {2, 7, 11, 15};
        int target = 9;

        for (int i = 0; i < arr.length; i++) {

            for (int j = i + 1; j < arr.length; j++) {

                if (arr[i] + arr[j] == target) {
                    System.out.println(
                        arr[i] + " + " + arr[j] + " = " + target
                    );
                }
            }
        }
    }
}
    

public class revison{

    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};

        int start = 0;
        int end = arr.length - 1;

        while (start < end) {

            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }

        System.out.print("Reversed Array: ");

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
    

public class revision {

    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50, 60, 70};

        int target = 50;

        int low = 0;
        int high = arr.length - 1;

        boolean found = false;

        while (low <= high) {

            int mid = (low + high) / 2;

            if (arr[mid] == target) {
                System.out.println("Element found at index: " + mid);
                found = true;
                break;
            }

            else if (arr[mid] < target) {
                low = mid + 1;
            }

            else {
                high = mid - 1;
            }
        }

        if (!found) {
            System.out.println("Element not found");
        }
    }
}
    
// find union of the sorted Array?

import java.util.*;

public class revision {
    public static void main(String[] args) {
        int arr1[] = { 1, 1, 2, 3, 4, 5 };
        int arr2[] = { 2, 3, 4, 4, 5, 6 };

        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < arr1.length; i++) {
            set.add(arr1[i]);
        }
        for (int i = 0; i < arr2.length; i++) {
            set.add(arr2[i]);
        }
        ArrayList<Integer> union = new ArrayList<>(set);
        Collections.sort(union);
        System.out.println(union);

    }
}
    
   // find union of the sorted Array?

import java.util.*;

public class revision {
    public static void main(String[] args) {
        int arr1[] = { 1, 1, 2, 3, 4, 5 };
        int arr2[] = { 2, 3, 4, 4, 5, 6 };
        ArrayList<Integer> intersection = new ArrayList<>();
        for(int i=0; i<arr1.length; i++){
            for(int j=0; j<arr2.length; j++){
                if(arr1[i]==arr2[j]){
                     if(! intersection.contains(arr1[i])){
                        intersection.add(arr1[i]);
                     }
                     break;
                }
                
            }
        }
        System.out.println(intersection);
    }
}
    
// find Missing Number:

public class revision {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 4, 5 };
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] + 1 != arr[i + 1]) {
                System.out.println(arr[i] + 1);
                break;
            }
        }

    }
}
    
   // find Missing Number:

public class revision {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 4, 5 };
        int n=5;
        int sum1=0;
        int sum2 = (n*(n+1))/2;
        for(int i=0; i<arr.length; i++){
            sum1=sum1+arr[i];
        }
        int ans = sum2-sum1;
        System.out.println(ans);
        
    }
}
    
// find the number of that appears once,other, Number is twice.
public class revision {
    public static void main(String[] args) {
        int nums[] = { 1, 2, 3, 3, 4, 5, 6 };
        int ans=0;
        for(int i=0; i<nums.length; i++){
            ans = ans^nums[i];
        }
         System.out.println(ans);
    }
}
    
// two sum 
public class revision {
    public static void main(String[] args) {
        int arr[] = { 1, 6, 5, 8, 11 };
        int target = 14;
         
        for(int i=0; i<arr.length-1; i++){
            for(int j=i+1; j<arr.length; j++){
                if(arr[i]+arr[j]==target){
                    System.out.println(arr[i] +" " + arr[j]);
                    break;
                }  
                 
            }
        }
        
    }
}
    
   // two sum 
   import java.util.*;
public class revision {
    public static void main(String[] args) {
        int arr[] = { 1, 6, 5, 8, 11 };
        int target = 14;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0; i<arr.length; i++){
            int required = target - arr[i];
            if(map.containsKey(required)){
                System.out.println(required + " " + arr[i]);
                break;
            }
            map.put(arr[i],i);
        }

    }
}
    
   public class revision {
    public static void main(String[] args) {
        int arr[]= {0,1,2,0,1,2,0,1,2};
        int cnt0 = 0;  
        int cnt1 = 0;  
        int cnt2 = 0;  
        for(int i=0; i<arr.length; i++){
            if(arr[i]==0){
                cnt0++;
            }else if(arr[i]==1){
                cnt1++;
            }else{
                cnt2++;
            }
        }
        for(int i=0; i<cnt0; i++){
            arr[i]=0;
        }
         for(int i=cnt0; i<cnt0+cnt1; i++){
            arr[i]=1;
        }
         for(int i=cnt0+cnt1; i<arr.length; i++){
            arr[i]=2;
        }
         for(int i=0; i<arr.length; i++){
             System.out.print(arr[i]);
        }
    }
}

//find majority element in an Array.
 public class revision {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,4,4,4};
        int n=arr.length;
        int mn = n/2;
        
        for(int i=0; i<n; i++){
             int cnt=0;
            for(int j=0; j<n; j++){
                if(arr[i]==arr[j]){
                    cnt++;
                }
                
            }
            if(cnt>mn){
                    System.out.println(arr[i]);
                    break;
                }
                
        }
    }
}
    
   //find majority element in an Array. using moore's Voting.
 public class revision {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,4,4,4};
        int frq=0, ans=0;
        for(int i=0; i<arr.length; i++){
            if(frq==0){
                ans=arr[i];
            }if(ans==arr[i]){
                frq++;
            }else{
                frq--;
            }
        }
        System.out.println(ans);
    }
}
    */
   //find majority element in an Array. using moore's Voting.
 public class revision {
    public static void main(String[] args) {
        int arr[]={2,1,1,3,1,4,5,6};
        int cnt1=0,cnt2=0;
        int el1 = Integer.MIN_VALUE;
        int el2 = Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++){
            if(cnt1==0 && arr[i] != el2){
                cnt1=1; 
                el1=arr[i];
            }else if(cnt2==0 && arr[i] != el1){
                cnt2=1;
                el2=arr[i];
            }else if(el1==arr[i]) cnt1++;
            else if(el2==arr[i]) cnt2++;
            else{
                cnt1--;
                cnt2--;
            }
        }
        cnt1 = 0;
        cnt2=0;

        for(int i=0; i<arr.length; i++){
            if(arr[i]==el1) cnt1++;
            if(arr[i]==el2) cnt2++;
        }
        if(cnt1>arr.length/3){
            System.out.println(el1);
        }
         if(cnt2>arr.length/3){
            System.out.println(el2);
        }

    }
}


