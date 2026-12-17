public class CountNegativeNumbers {

    public int countNegatives(int[][] grid) {
        int negativeCount = 0;

        for(int row = 0; row < grid.length; row++) {
            for(int col = 0; col < grid[row].length; col++) {
                if(grid[row][col] < 0) {
                    negativeCount++;
                }
            }
        }

        return negativeCount;
    }

    public static void main(String[] args) {
        int[][] grid = {
            {4, 3, 2, -1},
            {3, 2, 1, -1},
            {1, 1, -1, -2},
            {-1, -1, -2, -3}
        };

        CountNegativeNumbers obj = new CountNegativeNumbers();
        System.out.println(obj.countNegatives(grid));
    }
}