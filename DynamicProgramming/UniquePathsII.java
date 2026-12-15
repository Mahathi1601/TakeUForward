// Leetcode 63
package DynamicProgramming;
import java.util.*;
public class UniquePathsII {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int m = in.nextInt();
        int n = in.nextInt();
        int[][] arr = new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                arr[i][j] = in.nextInt();
            }
        }
        int[][] dp = new int[m][n];
        for(int i=0;i<m;i++){
            Arrays.fill(dp[i],-1);
        }
        // int cnt = countR(m-1,n-1,arr);
        // int cnt = countM(m-1,n-1,dp,arr);
        // int cnt = countTab(m-1,n-1,dp,arr);
         int cnt = countSO(m-1,n-1,arr);
        System.out.println(cnt);
    }

    // Recursive Approach
    // Time Complexity - O(2^(m*n))
    // Space Complexity - O(path length)
    public static int countR(int i, int j, int[][] arr){
        if(i>=0 && j>=0 && arr[i][j]==1){
            return 0;
        }
        if(i==0 && j==0){
            return 1;
        }
        if(i<0 || j<0){
            return 0;
        }
        int up = countR(i-1,j,arr);
        int left = countR(i,j-1,arr);
        return up+left;
    } 

    // Memoization 
    // Time Complexity - O(N*M)
    // Space Complexity - O((N-1)+(M-1))+O(N*M)
    public static int countM(int i, int j, int[][] dp,int[][] arr){
        if(i>=0 && j>=0 && arr[i][j]==1){
            return 0;
        }
        if(i==0 && j==0){
            return 1;
        }
        if(i<0 || j<0){
            return 0;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        int up = countM(i-1,j,dp,arr);
        int left = countM(i,j-1,dp,arr);
        dp[i][j] = up+left;
        return dp[i][j];
    } 

    // Tabulation
    // Time Complexity - O(N*M)
    // Space Complexity - O(N*M)
    public static int countTab(int m, int n, int[][] dp, int[][] arr){
        dp[0][0] = 1;
        for(int i=0;i<=m;i++){
            for(int j=0;j<=n;j++){
                if(i>=0 && j>=0 && arr[i][j]==1){
                    dp[i][j] = 0;
                }
                else if(i==0 && j==0){
                    dp[0][0] = 1;
                }else{
                    int up = 0;
                    int left = 0;
                    if(i>0){
                        up = dp[i-1][j];
                    }
                    if(j>0){
                        left = dp[i][j-1];
                    }
                    dp[i][j] = up+left;
                }
            }
        }
        return dp[m][n];
    } 

    // Space Optimization
    // Time Complexity - O(M*N)
    // Space Complexity - O(N)
    public static int countSO(int m, int n, int[][] arr){
        int[] prev = new int[n+1];
        for(int i=0;i<=m;i++){
            int[] temp = new int[n+1];
            for(int j=0;j<=n;j++){
                if(arr[i][j]==1){
                    temp[j] = 0;
                }
                else if(i==0 && j==0){
                    temp[j] = 1;
                }else{
                    int up = 0;
                    int left = 0;
                    if(i>0){
                        up = prev[j];
                    }
                    if(j>0){
                        left = temp[j-1];
                    }
                    temp[j] = up+left;
                }
            }
            prev = temp;
        }
        return prev[n];
    } 
}
