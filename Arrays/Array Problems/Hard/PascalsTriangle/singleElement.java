public class singleElement {
     public static int nCr(int n, int r) {
        int res = 1;

        if (r > n - r) {
            r = n - r;   // optimization
        }

        for (int i = 0; i < r; i++) {
            res = res * (n - i);
            res = res / (i + 1);
        }
        return res;
    }

    public static void main(String[] args) {
        int row = 5;   // 1-based
        int col = 3;   // 1-based
        System.out.println(nCr(row-1,col-1)); // Output: 6
    }
}
