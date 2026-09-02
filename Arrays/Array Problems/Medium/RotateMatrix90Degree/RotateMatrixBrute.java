package RotateMatrix90Degree;
import java.util.Arrays;

public class RotateMatrixBrute {

    public static int[][] MatrixRotate(int[][] matrix) {
        
        int m = matrix.length; //row
        int n = matrix[0].length;    //column
        int[][] copy=new int[n][m];       // n * m because 3 * 4 becomes 4 * 3

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                   copy[j][(m-1)-i]=matrix[i][j];
            }
        }
      return copy;
    }


    public static void main(String[] args) {

        int[][] matrix = { { 0, 1, 2, 0 }, { 3, 4, 5, 2 }, { 1, 3, 1, 5 } };
        int[][] ans=MatrixRotate(matrix);
        System.out.println(Arrays.deepToString(ans));
    }
}
