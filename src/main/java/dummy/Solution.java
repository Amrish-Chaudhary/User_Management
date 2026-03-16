package dummy;

import java.util.ArrayList;
import java.util.List;

public class Solution {
    //nQueen
    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.ways(4));
    }
    public int ways(int n) {
        int[][] grid = new int[n][n];
        List<List<String>> result = new ArrayList<List<String>>();
        System.out.println("Result= "+ result);
        return solve(grid, 0, n, result, new ArrayList<String>());
    }
    private int solve(int[][]grid, int row, int n, List<List<String>> result, ArrayList<String> curr) {
        int count=0;
        if(row==n) {
            result.add(new ArrayList<String>(curr));
            return 1;
        }
        for(int col=0; col<n; col++) {
            if(isValidStep(grid, row, col, n)) {
                grid[row][col]=1;
                curr.add("Q");
                count += solve(grid, row+1, n, result, curr);
                grid[row][col]=0;
                curr.remove(curr.size()-1);
            }
        }
        return count;
    }
    private boolean isValidStep(int[][] grid, int row, int col, int n) {
        for(int i=row-1; i>=0; i--) {
            if(grid[i][col] ==1)
                return false;
        }
        for(int i=row-1, j=col-1; i>=0 && j>=0; i--, j--) {
            if(grid[i][j] ==1)
                return false;
        }
        for(int i=row-1, j=col+1; i>=0 && j<n; i--, j++) {
            if(grid[i][j] ==1)
                return false;
        }
        return true;
    }
}
