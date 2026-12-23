//Leetcode 1092
package DynamicProgramming;
import java.util.*;
public class ShortestCommonSupersequence {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        String s1 = in.nextLine();
        String s2 = in.nextLine();
        System.out.println(findSCS(s1,s2));
    }
    // Time Complexity - O(N*M)
    // Space Complexity - O(N*M)
    public static String findSCS(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        int[][] dp = new int[n+1][m+1];
        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                if(s1.charAt(i-1)==s2.charAt(j-1)){
                    dp[i][j] = 1 + dp[i-1][j-1];
                }else{
                    dp[i][j] = Math.max(dp[i-1][j],dp[i][j-1]);
                }
            }
        }
    
        StringBuilder ans = new StringBuilder();
        int i=n;
        int j=m;
        while(i>0 && j>0){
            if(s1.charAt(i-1)==s2.charAt(j-1)){
                ans.append(s1.charAt(i-1));
                i--;
                j--;
            }else if(dp[i-1][j]>dp[i][j-1]){
                ans.append(s1.charAt(i-1));
                i--;
            }else{
                ans.append(s2.charAt(j-1));
                j--;
            }
        }
        while(i>0){
            ans.append(s1.charAt(i-1));
            i--;
        }
        while(j>0){
            ans.append(s2.charAt(j-1));
            j--;
        }
        return ans.reverse().toString();
    }
}
