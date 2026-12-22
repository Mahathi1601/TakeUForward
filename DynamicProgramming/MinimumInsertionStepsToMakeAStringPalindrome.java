//Leetcode 1312
package DynamicProgramming;
import java.util.*;
public class MinimumInsertionStepsToMakeAStringPalindrome {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        String str1 = in.nextLine();
        String str2 = new StringBuilder(str1).reverse().toString();
        int n = str1.length();
        int len = findR(n-1,n-1,str1,str2);
        System.out.println(n-len);
        int[][] dp = new int[n+1][n+1];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        len = findM(n-1,n-1,str1,str2,dp);
        System.out.println(n-len);
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        len = findT(n,n,str1,str2,dp);
        System.out.println(n-len);
        len = findSO(n,n,str1,str2);
        System.out.println(n-len);
    }

    // Recursion
    // time Complexity - O(2^(N+M)) --> exponential
    // Space Complexity - O(N+M)
    public static int findR(int idx1, int idx2, String s1, String s2){
        if(idx1<0 || idx2<0){
            return 0;
        }
        if(s1.charAt(idx1)==s2.charAt(idx2)){
            return 1+findR(idx1-1,idx2-1,s1,s2);
        }
        return Math.max(findR(idx1-1,idx2,s1,s2),findR(idx1,idx2-1,s1,s2));
    }

    // Memoization
    // Time complexity - O(N*M)
    // Space Complexity - O(N*M)+O(N+M)
    public static int findM(int idx1, int idx2, String s1, String s2, int[][] dp){
        if(idx1<0 || idx2<0){
            return 0;
        }
        if(dp[idx1][idx2]!=-1){
            return dp[idx1][idx2];
        }
        if(s1.charAt(idx1)==s2.charAt(idx2)){
            return dp[idx1][idx2]=1+findM(idx1-1,idx2-1,s1,s2,dp);
        }
        return dp[idx1][idx2]=Math.max(findM(idx1-1,idx2,s1,s2,dp),findM(idx1,idx2-1,s1,s2,dp));
    }

    // tabulation
    // Time complexity - O(N*M)
    // Space Complexity - O(N*M)
    public static int findT(int n, int m, String s1, String s2, int[][] dp){
        for(int j=0;j<=m;j++){
            dp[0][j]=0;
        }
        for(int i=0;i<=n;i++){
            dp[i][0]=0;
        }
        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                if(s1.charAt(i-1)==s2.charAt(j-1)){
                    dp[i][j]=1+dp[i-1][j-1];
                }else{
                    dp[i][j]=Math.max(dp[i-1][j],dp[i][j-1]);
                }
            }
        }
        return dp[n][m];
    }

    // space optimization
    // Time complexity - O(N*M) 
    // Space complexity - O(M)
    public static int findSO(int n, int m, String s1, String s2){
        int[] prev = new int[m+1];
        int[] cur = new int[m+1];
        for(int j=0;j<=m;j++){
            prev[j]=0;
        }
        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                if(s1.charAt(i-1)==s2.charAt(j-1)){
                    cur[j]=1+prev[j-1];
                }else{
                    cur[j]=Math.max(prev[j],cur[j-1]);
                }
            }
            prev = cur.clone();
        }
        return prev[m];
    }

    // Printing
    public static void printLCS(int n, int m, String s1, String s2, int[][] dp){
        StringBuilder str = new StringBuilder();
        int i = n;
        int j = m;
        while(i>0 && j>0){
            if(s1.charAt(i-1)==s2.charAt(j-1)){
                str.append(s1.charAt(i-1));
                i--;
                j--;
            }
            else if(dp[i-1][j]>dp[i][j-1]){
                i--;
            }
            else{
                j--;
            }
        }
        System.out.println(str.reverse());
    }
}
