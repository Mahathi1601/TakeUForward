// Leetcode 72
package DynamicProgramming;
import java.util.*;
public class EditDistance {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        String word1 = in.nextLine();
        String word2 = in.nextLine();
        int n = word1.length();
        int m = word2.length();
        System.out.println(countR(word1,word2,n,m));
        int[][] dp = new int[n+1][m+1];
        for(int i=0;i<=n;i++){
            Arrays.fill(dp[i],-1);
        }
        System.out.println(countM(word1,word2,n,m,dp));
        for(int i=0;i<=n;i++){
            Arrays.fill(dp[i],-1);
        }
        System.out.println(countT(word1,word2,n,m,dp));
        System.out.println(countSO(word1,word2,n,m));
    }

    // Recursion
    // time complexity - O(exponential)
    // Space complexity - O(n+m)
    public static int countR(String s1, String s2, int i, int j){
        if(i==0){
            return j;
        }
        if(j==0){
            return i;
        }
        if(s1.charAt(i-1)==s2.charAt(j-1)){
            return 0+countR(s1,s2,i-1,j-1);
        }
        return Math.min(1+countR(s1,s2,i,j-1),Math.min(1+countR(s1,s2,i-1,j),1+countR(s1,s2,i-1,j-1)));
    }

    // Memoization
    // Time complexity - O(N*M)
    // Space complexity - O(N*M)+O(N+M)
    public static int countM(String s1, String s2, int i, int j, int[][] dp){
        if(i==0){
            return j;
        }
        if(j==0){
            return i;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        if(s1.charAt(i-1)==s2.charAt(j-1)){
            dp[i][j] = 0+countM(s1,s2,i-1,j-1,dp);
        }else{
            dp[i][j] = Math.min(1+countM(s1,s2,i,j-1,dp),Math.min(1+countM(s1,s2,i-1,j,dp),1+countM(s1,s2,i-1,j-1,dp)));
        }
        return dp[i][j];
    }

    // Tabulation
    // Time complexity - O(N*M)
    // Space complexity - O(N*M)
    public static int countT(String s1, String s2, int n, int m, int[][] dp){
        for(int j=0;j<=m;j++){
            dp[0][j]=j;
        }
        for(int i=0;i<=n;i++){
            dp[i][0]=i;
        }
        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                if(s1.charAt(i-1)==s2.charAt(j-1)){
                    dp[i][j] = 0 + dp[i-1][j-1];
                }else{
                    dp[i][j] = Math.min(1+dp[i][j-1],Math.min(1+dp[i-1][j],1+dp[i-1][j-1]));
                }
            }
        }
        return dp[n][m];
    }

    // Space optimization
    // Time complexity - O(N*M)
    // Space complexity - O(M)
    public static int countSO(String s1, String s2, int n, int m){
        int[] prev = new int[m+1];
        int[] cur = new int[m+1];
        for(int j=0;j<=m;j++){
            prev[j]=j;
        }
        for(int i=1;i<=n;i++){
            cur[0] = i;
            for(int j=1;j<=m;j++){
                if(s1.charAt(i-1)==s2.charAt(j-1)){
                    cur[j] = 0 + prev[j-1];
                }else{
                    cur[j] = Math.min(1+cur[j-1],Math.min(1+prev[j],1+prev[j-1]));
                }
            }
            prev = cur.clone();
        }
        return prev[m];
    }

}
