// Leetcode 115
package DynamicProgramming;
import java.util.*;
public class DistinctSubsequences {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        String s = in.nextLine();
        String t = in.nextLine();
        int n = s.length();
        int m = t.length();
        System.out.println(countR(s,t,n,m));
        int[][] dp = new int[n+1][m+1];
        for(int i=0;i<=n;i++){
            Arrays.fill(dp[i],-1);
        }
        System.out.println(countM(s,t,n,m,dp));
        for(int i=0;i<=n;i++){
            Arrays.fill(dp[i],-1);
        }
        System.out.println(countT(s,t,n,m,dp));
        System.out.println(countSO(s,t,n,m));
        System.out.println(countSO1(s,t,n,m));
    }

    //Recursive
    // Time Complexity - O(2^(N*M))
    // space complexity - O(N+M)
    public static int countR(String s , String t, int i, int j){
        if(j==0){
            return 1;
        }
        if(i==0){
            return 0;
        }
        if(s.charAt(i-1)==t.charAt(j-1)){
            return countR(s,t,i-1,j-1)+countR(s,t,i-1,j);
        }
        return countR(s,t,i-1,j);
    }

    // Memoization
    // time complexity - O(N*M)
    // Space complexity - O(N*M)+O(N+M)
    public static int countM(String s , String t, int i, int j, int[][] dp){
        if(j==0){
            return 1;
        }
        if(i==0){
            return 0;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        if(s.charAt(i-1)==t.charAt(j-1)){
            dp[i][j] = countM(s,t,i-1,j-1,dp)+countM(s,t,i-1,j,dp);
        }else{
            dp[i][j] = countM(s,t,i-1,j,dp);
        }
        return dp[i][j];
    }

    // Tabulation
    // time complexity - O(N*M)
    // Space complexity - O(N*M)
    public static int countT(String s , String t, int n, int m, int[][] dp){
        for(int i=0;i<=n;i++){
            dp[i][0]=1;
        }
        for(int j=1;j<=m;j++){
            dp[0][j]=0;
        }
        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                if(s.charAt(i-1)==t.charAt(j-1)){
                    dp[i][j] = dp[i-1][j-1]+dp[i-1][j];
                }else{
                    dp[i][j] = dp[i-1][j];
                }
            }
        }
        return dp[n][m];
    }

    // Space Optimization
    // Time complexity - O(N*M)
    // Space complexity - O(M)
    public static int countSO(String s , String t, int n, int m){
        int[] prev = new int[m+1];
        int[] cur = new int[m+1];
        prev[0] = 1;
        for(int i=1;i<=n;i++){
            cur[0] = 1;
            for(int j=1;j<=m;j++){
                if(s.charAt(i-1)==t.charAt(j-1)){
                    cur[j] = prev[j-1]+prev[j];
                }else{
                    cur[j] = prev[j];
                }
            }
            prev = cur.clone();
        }
        return prev[m];
    }

    // 1D Array Space Optimization
    // Time complexity - O(N*M)
    // Space complexity - O(M)
    public static int countSO1(String s , String t, int n, int m){
        int[] prev = new int[m+1];
        prev[0] = 1;
        for(int i=1;i<=n;i++){
            for(int j=m;j>=1;j--){
                if(s.charAt(i-1)==t.charAt(j-1)){
                    prev[j] = prev[j-1]+prev[j];
                }
            }
        }
        return prev[m];
    }
}
