import java.util.*;
public class spiral {
    public static List<Integer> spiralOrder(int matrix[][]){
        int n = matrix.length;
        int m = matrix[0].length;

        int left =0;
        int right = m-1;
        int top = 0;
        int bottom = n-1;

        List<Integer> ans = new ArrayList<>();
        while(top<=bottom && left<=right){
            for(int i=left; i<=right; i++){
                ans.add(matrix[top][i]);
            }
            top++;

            for(int i=top; i<=bottom; i++){
                ans.add(matrix[i][right]);
            }
            right--;

            if(top<=bottom){
                for(int i=right; i>=left; i--){
                    ans.add(matrix[bottom][i]);
                }
                bottom--;
            }
            if(left<=right){
                for(int i=bottom; i>=top; i--){
                ans.add(matrix[i][left]);
                }
                left++;
            }
            
             
        }
        return ans;
        
    }
   
    public static void main(String[] args) {
        int matrix[][]={
            {1,2,3,4,5,6},
            {20,21,22,23,24,7},
            {19,32,33,34,25,8},
            {18,31,36,35,26,9},
            {17,30,29,28,27,10},
            {16,15,14,13,12,11}
        };
        List<Integer> result = spiralOrder(matrix);
        System.out.print(result + " ");
        System.out.print(" ");


    }
     
}
