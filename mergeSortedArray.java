public class mergeSortedArray {
    public static void main(String[] args){
        int arr1 []={1,3,5,7};
        int n=arr1.length;
        int arr2 []={0,2,6,8,9};
        int m=arr2.length;
        int left=0;
        int right = 0;
        int arr3[] = new int [n + m];
        int index = 0;
        
        while(left<n && right<m){
            if(arr1[left]<=arr2[right]){
                arr3[index]=arr1[left];
                index++;
                left++;
            }else{
                arr3[index]=arr2[right];
                index++;
                right++;
            }
        }
        while(left<n){
            arr3[index++]=arr1[left++];
        }
        while(right<m){
            arr3[index++]=arr2[right++];
        }
        for(int i=0; i<arr3.length; i++){
            System.out.print(arr3[i]);
        }
    }
}
