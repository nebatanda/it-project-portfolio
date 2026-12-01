public class TwoDArray {
    public static void main(String[] args) {
        int[][] data = new int[4][7];

        // The third row has index 2.
        for (int col = 0; col < data[2].length; col++) {
            data[2][col] = col + 1;
        }

        // Display every row and column.
        for (int row = 0; row < data.length; row++) {
            for (int col = 0; col < data[row].length; col++) {
                System.out.print(data[row][col] + " ");
            }
            System.out.println();
        }
    }
}
