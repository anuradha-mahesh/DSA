import java.util.List;
import java.util.ArrayList;

public class EntireTriangle {
     // Generates a single row of Pascal's Triangle (1-based row)
    private static List<Integer> generateRow(int row) {
        List<Integer> currentRow = new ArrayList<>();

        int ans = 1;
        currentRow.add(ans);   // first element is always 1

        for (int col = 1; col < row; col++) {
            ans = ans * (row - col);
            ans = ans / col;
            currentRow.add(ans);
        }

        return currentRow;
    }

    // Generates Pascal's Triangle up to numRows
    public static List<List<Integer>> generate(int numRows) {

        List<List<Integer>> triangle = new ArrayList<>();

        for (int row = 1; row <= numRows; row++) {
            triangle.add(generateRow(row));
        }

        return triangle;
    }


    public static void main(String[] args) {
        List<List<Integer>> triangle = generate(10);

for (List<Integer> row : triangle) {
    System.out.println(row);
}
    }
}
