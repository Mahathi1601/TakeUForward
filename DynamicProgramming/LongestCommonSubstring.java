package DynamicProgramming;
import java.util.*;
public class LongestCommonSubstring {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        String str1 = in.nextLine();
        String str2 = in.nextLine();
        int n = str1.length();
        int m = str2.length();
        System.out.println(findR(n-1,m-1,str1,str2,0));
        int[][][] dp = new int[n][m][Math.min(n,m)+1];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                Arrays.fill(dp[i][j],-1);
            }
        }
        System.out.println(findM(n-1,m-1,str1,str2,0,dp));
        int[][] dp2 = new int[n+1][m+1];
        System.out.println(findT(n,m,str1,str2,dp2));
        System.out.println(findSO(n,m,str1,str2));
    }

    // Recursion
    // Time Complexity - Exponential
    // Space Complexity - O(N+M)
    public static int findR(int idx1, int idx2, String s1, String s2, int count){
        if(idx1<0 || idx2<0){
            return count;
        }
        int match = count;
        if(s1.charAt(idx1)==s2.charAt(idx2)){
            match = findR(idx1-1,idx2-1,s1,s2,count+1);
        }
        int skip1 = findR(idx1-1,idx2,s1,s2,0);
        int skip2 = findR(idx1,idx2-1,s1,s2,0);
        return Math.max(match,Math.max(skip1,skip2));
    }

    // Memoization
    // Time Complexity - O(N*M*min(N,M))
    // Space Complexity - O(N*M*min(N,M))
    public static int findM(int idx1, int idx2, String s1, String s2, int count, int[][][] dp){
        if(idx1<0 || idx2<0){
            return count;
        }
        if(dp[idx1][idx2][count]!=-1){
            return dp[idx1][idx2][count];
        }
        int match = count;
        if(s1.charAt(idx1)==s2.charAt(idx2)){
            match = findM(idx1-1,idx2-1,s1,s2,count+1,dp);
        }
        int skip1 = findM(idx1-1,idx2,s1,s2,0,dp);
        int skip2 = findM(idx1,idx2-1,s1,s2,0,dp);
        return dp[idx1][idx2][count] = Math.max(match,Math.max(skip1,skip2));
    }

    // Tabulation
    // Time Complexity - O(N*M)
    // Space Complexity - O(N*M)
    public static int findT(int n, int m, String s1, String s2, int[][] dp){
        int ans = 0;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
               if(s1.charAt(i-1)==s2.charAt(j-1)){
                    dp[i][j]=1+dp[i-1][j-1];
                    ans = Math.max(ans,dp[i][j]);
                }
                else{
                    dp[i][j]=0;
                }
            }
        }
        return ans;
    }

    // Space Optimization
    // Time Complexity - O(N*M)
    // Space Complexity - O(M)
    public static int findSO(int n, int m, String s1, String s2){
        int[] prev = new int[m+1];
        int[] cur = new int[m+1];
        int ans = 0;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                if(s1.charAt(i-1)==s2.charAt(j-1)){
                    cur[j]=1+prev[j-1];
                    ans = Math.max(ans,cur[j]);
                }
                else{
                    cur[j]=0;
                }
            }
            int[] temp = prev;
            prev = cur;
            cur = temp;
            Arrays.fill(cur,0);
        }
        return ans;
    }
}
