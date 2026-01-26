public class printNthRow {
    // brute approach
    public static int nCr(int n, int r) {
        int res = 1;

        if (r > n - r) {
            r = n - r; // optimization
        }

        for (int i = 0; i < r; i++) {
            res = res * (n - i);
            res = res / (i + 1);
        }
        return res;
    }

    public static void printRowBrute(int row) {
        for (int col = 1; col <= row; col++) {
            System.out.print(nCr(row - 1, col - 1));
            System.out.print(" ");
        }
    }




//Optimal Approach
    static void printRow(int row) {

        int ans = 1;
        System.out.print(ans + " ");

        for (int col = 1; col < row; col++) {
            ans = ans * (row - col);
            ans = ans / col;
            System.out.print(ans + " ");
        }
    }


    public static void main(String[] args) {
        printRowBrute(4);
        printRow(6);
    }



}
