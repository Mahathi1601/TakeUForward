// Leetcode 44
package DynamicProgramming;
import java.util.*;
public class WildcardMatching {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        String word1 = in.nextLine();
        String word2 = in.nextLine();
        int n = word1.length();
        int m = word2.length();
        System.out.println(compareR(word1,word2,n-1,m-1));
        Boolean[][] dp = new Boolean[n][m];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],null);
        }
        System.out.println(compareM(word1,word2,n-1,m-1,dp));
        dp = new Boolean[n+1][m+1];
        System.out.println(compareT(word1,word2,n,m,dp));
        System.out.println(compareSO(word1,word2,n,m));
    }

    // Recursion
    // time complexity - O(exponential)
    // Space complexity - O(n+m)
    public static boolean compareR(String s1, String s2 , int i , int j){
        if(i<0 && j<0){
            return true;
        }
        if(i<0 && j>=0){
            return false;
        }
        if(j<0 && i>=0){
            for(int x=0;x<=i;x++){
                if(s1.charAt(x)!='*'){
                    return false;
                }
            }
            return true;
        }
        if(s1.charAt(i)==s2.charAt(j) || s1.charAt(i)=='?'){
            return compareR(s1,s2,i-1,j-1);
        }
        if(s1.charAt(i)=='*'){
            return compareR(s1,s2,i-1,j)||compareR(s1,s2,i,j-1);
        }
        return false;
    }

    // Memoization
    // Time complexity - O(N*M)
    // Space complexity - O(N*M)+O(N+M)
    public static boolean compareM(String s1, String s2 , int i , int j, Boolean[][] dp){
        if(i<0 && j<0){
            return true;
        }
        if(i<0 && j>=0){
            return false;
        }
        if(j<0 && i>=0){
            for(int x=0;x<=i;x++){
                if(s1.charAt(x)!='*'){
                    return false;
                }
            }
            return true;
        }
        if(dp[i][j]!=null){
            return  dp[i][j];
        }
        if(s1.charAt(i)==s2.charAt(j) || s1.charAt(i)=='?'){
            return dp[i][j] = compareM(s1,s2,i-1,j-1,dp);
        }
        if(s1.charAt(i)=='*'){
            return  dp[i][j] = compareM(s1,s2,i-1,j,dp)||compareM(s1,s2,i,j-1,dp);
        }
        return  dp[i][j] = false;
    }

    // Tabulation
    // Time complexity - O(N*M)
    // Space complexity - O(N*M)
    public static boolean compareT(String s1, String s2 , int n , int m, Boolean[][] dp){
        dp[0][0] = true;
        for(int j=1;j<=m;j++){
            dp[0][j] = false;
        }
        for(int i=1;i<=n;i++){
            boolean flag = true;
            for(int x=1;x<=i;x++){
                if(s1.charAt(x-1)!='*'){
                    flag = false;
                    break;
                }
            }
            dp[i][0] = flag;
        }
        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                if(s1.charAt(i-1)==s2.charAt(j-1) || s1.charAt(i-1)=='?'){
                    dp[i][j] = dp[i-1][j-1];
                }else if(s1.charAt(i-1)=='*'){
                    dp[i][j] = dp[i-1][j] || dp[i][j-1];
                }else{
                    dp[i][j] = false;
                }
            }
        }
        return dp[n][m];
    }

    // Space optimization
    // Time complexity - O(N*M)
    // Space complexity - O(M)
    public static boolean compareSO(String s1, String s2 , int n , int m){
        boolean[] prev = new boolean[m+1];
        boolean[] cur = new boolean[m+1];
        prev[0] = true;
        for(int i=1;i<=n;i++){
            cur[0] = true;
            for(int x=1;x<=i;x++){
                if(s1.charAt(x-1)!='*'){
                    cur[0] = false;
                    break;
                }
            }
            for(int j=1;j<=m;j++){
                if(s1.charAt(i-1)==s2.charAt(j-1) || s1.charAt(i-1)=='?'){
                    cur[j] = prev[j-1];
                }else if(s1.charAt(i-1)=='*'){
                    cur[j] = prev[j] || cur[j-1];
                }else{
                    cur[j] = false;
                }
            }
            prev = cur.clone();
            cur = new boolean[m+1];
        }
        return prev[m];
    }
}
