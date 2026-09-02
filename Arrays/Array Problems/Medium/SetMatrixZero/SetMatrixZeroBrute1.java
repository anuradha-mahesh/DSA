package SetMatrixZero;

import java.util.Arrays;

public class SetMatrixZeroBrute1 {
     public static int[][] convert(int[][] arr) {
        int[][] copy = new int[arr.length][arr[0].length];

        for (int i = 0; i < arr.length; i++) {
            copy[i] = arr[i].clone();
        }

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (arr[i][j] == 0) {
                    for (int k = 0; k < arr.length; k++) {
                        copy[i][k] = 0;
                        copy[k][j] = 0;
                    }
                }
            }
        }
        return copy;
    }

    public static void main(String[] args) {
        int[][] arr = {
            {1, 0, 1},
            {1, 1, 0},
            {1, 0, 1}
        };

        int[][] ans = convert(arr);
        System.out.println(Arrays.deepToString(ans));
    }
}
