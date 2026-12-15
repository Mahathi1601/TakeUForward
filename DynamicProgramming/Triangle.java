//Leetcode 120
package DynamicProgramming;
import java.util.*;
public class Triangle {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        List<List<Integer>> triangle = new ArrayList<>();
        for(int i=0;i<n;i++){
            List<Integer> row = new ArrayList<>();
            for(int j=0;j<=i;j++){
                row.add(in.nextInt());
            }
            triangle.add(row);
        }
        int[][] dp = new int[n][n];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        //int cost = pathCostR(0, 0, n, triangle);
        //int cost = pathCostM(0, 0, n, triangle,dp);
        //int cost = pathCostT(n, triangle,dp);
        int cost = pathCostSO(n,triangle);
        System.out.println(cost);
    }

    // Recursive Approach
    // time complexity - O(2^n)
    // space complexity - O(n)
    public static int pathCostR(int i, int j,int n , List<List<Integer>> a){
        if(i==n-1){
            return a.get(n-1).get(j);
        }
        int d = a.get(i).get(j) + pathCostR(i+1,j,n,a);
        int dg = a.get(i).get(j) + pathCostR(i+1,j+1,n,a);
        int min = Math.min(d,dg);
        return min;
    }

    // Memoization
    // Time complexity - O(N*N)
    // Space Complexity - O(N*N)+O(N)
    public static int pathCostM(int i, int j,int n , List<List<Integer>> a, int[][] dp){
        if(i==n-1){
            return a.get(n-1).get(j);
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        int d = a.get(i).get(j) + pathCostM(i+1,j,n,a,dp);
        int dg = a.get(i).get(j) + pathCostM(i+1,j+1,n,a,dp);
        dp[i][j] = Math.min(d,dg);
        return dp[i][j];
    }

    // Tabulation
    // Time complexity - O(N*N)
    // Space Complexity - O(N*N)
    public static int pathCostT(int n , List<List<Integer>> a, int[][] dp){
        for(int j=0;j<n;j++){
            dp[n-1][j] = a.get(n-1).get(j);
        }
        for(int i=n-2;i>=0;i--){
            for(int j=i;j>=0;j--){
                int d = a.get(i).get(j) + dp[i+1][j];
                int dg = a.get(i).get(j) + dp[i+1][j+1];
                dp[i][j] = Math.min(d,dg);
            }
        }
        return dp[0][0];
    }

    // Space Optimization
    // Time complexity - O(N*N)
    // Space Complexity - O(N)
    public static int pathCostSO(int n , List<List<Integer>> a){
        int[] front = new int[n];
        for(int j=0;j<n;j++){
            front[j] = a.get(n-1).get(j);
        }
        for(int i=n-2;i>=0;i--){
            int[] temp = new int[n];
            for(int j=i;j>=0;j--){
                int d = a.get(i).get(j) + front[j];
                int dg = a.get(i).get(j) + front[j+1];
                temp[j] = Math.min(d,dg);
            }
            front = temp;
        }
        return front[0];
    }

}
