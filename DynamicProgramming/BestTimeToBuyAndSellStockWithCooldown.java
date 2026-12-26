// Leetcode 309
package DynamicProgramming;
import java.util.*;
public class BestTimeToBuyAndSellStockWithCooldown {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] prices = new int[n];
        for(int i=0;i<n;i++){
            prices[i] = in.nextInt();
        }
        System.out.println(findR(prices,n,0,1));
        int[][] dp = new int[n][2];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        System.out.println(findM(prices,n,0,1,dp));
        dp = new int[n+2][2];
        System.out.println(findT(prices,n,dp));
        System.out.println(findSO(prices,n));

    }

    // Recursive
    // time complexity - O(2^N) exponential
    // space complexity - O(N)
    public static int findR(int[] a, int n, int ind, int buy){
        if(ind>=n){
            return 0;
        }
        if(buy==1){
            return Math.max(-a[ind]+findR(a,n,ind+1,0),0+findR(a,n,ind+1,1));
        }else{
            return Math.max(a[ind]+findR(a,n,ind+2,1),0+findR(a,n,ind+1,0));
        }
    }

    // Memoization
    // Time Complexity - O(N*2)
    // Space complexity - O(N*2)+O(N)
    public static int findM(int[] a, int n, int ind, int buy, int[][] dp){
        if(ind>=n){
            return 0;
        }
        if(dp[ind][buy]!=-1){
            return dp[ind][buy];
        }
        if(buy==1){
            return dp[ind][buy] = Math.max(-a[ind]+findM(a,n,ind+1,0,dp),0+findM(a,n,ind+1,1,dp));
        }else{
            return dp[ind][buy] = Math.max(a[ind]+findM(a,n,ind+2,1,dp),0+findM(a,n,ind+1,0,dp));
        }
    }

    // Tabulation
    // Time Complexity - O(N*2)
    // Space complexity - O(N*2)
    public static int findT(int[] a, int n, int[][] dp){
        for(int ind=n-1;ind>=0;ind--){
            for(int buy=0;buy<=1;buy++){
                if(buy==1){
                    dp[ind][buy] = Math.max(-a[ind]+dp[ind+1][0],0+dp[ind+1][1]);
                }else{
                    dp[ind][buy] = Math.max(a[ind]+dp[ind+2][1],0+dp[ind+1][0]);
                }
            }
        }
        return dp[0][1];
    }

    // Space Optimization
    // Time Complexity - O(N)
    // Space complexity - O(6)
    public static int findSO(int[] a, int n){
        int[] f1 = new int[2];
        int[] f2 = new int[2];
        int[] cur = new int[2];
        for(int ind=n-1;ind>=0;ind--){
            cur[1] = Math.max(-a[ind]+f1[0],0+f1[1]);
            cur[0] = Math.max(a[ind]+f2[1],0+f1[0]);
            int[] temp = f2;
            f2 = f1;
            f1 = cur;
            cur = temp;
        }
        return f1[1];
    }
    
}