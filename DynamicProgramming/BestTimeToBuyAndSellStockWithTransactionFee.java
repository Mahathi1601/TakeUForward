// Leetcode 714
package DynamicProgramming;
import java.util.*;
public class BestTimeToBuyAndSellStockWithTransactionFee {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] prices = new int[n];
        for(int i=0;i<n;i++){
            prices[i] = in.nextInt();
        }
        int fee = in.nextInt();
        System.out.println(findR(0,1,prices,n,fee));
        int[][] dp = new int[n][2];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        System.out.println(findM(0,1,prices,n,dp,fee));
        dp = new int[n+1][2];
        System.out.println(findT(prices,n,dp,fee));
        System.out.println(findSO(prices,n,fee));
        System.out.println(findVO(prices,n,fee));
    }

    // Recursion
    // Time Complexity - O(2^N)
    // Space complexity - O(N)
    public static int findR(int ind, int buy, int[] a, int n, int fee){
        if(ind==n){
            return 0;
        }
        int profit = 0;
        if(buy==1){
            profit = Math.max(-a[ind]+findR(ind+1,0,a,n,fee),0+findR(ind+1,1,a,n,fee));
        }else{
            profit = Math.max(a[ind]-fee+findR(ind+1,1,a,n,fee),0+findR(ind+1,0,a,n,fee));
        }
        return profit;
    }

    // Memoization
    // Time Complexity - O(N*2)
    // Space complexity - O(N*2)+O(N)
    public static int findM(int ind, int buy, int[] a, int n, int[][] dp, int fee){
        if(ind==n){
            return 0;
        }
        if(dp[ind][buy]!=-1){
            return dp[ind][buy];
        }
        int profit = 0;
        if(buy==1){
            dp[ind][buy] = Math.max(-a[ind]+findM(ind+1,0,a,n,dp,fee),0+findM(ind+1,1,a,n,dp,fee));
        }else{
            dp[ind][buy] = Math.max(a[ind]-fee+findM(ind+1,1,a,n,dp,fee),0+findM(ind+1,0,a,n,dp,fee));
        }
        return dp[ind][buy];
    }

    // Tabulation
    // Time Complexity - O(N*2)
    // Space complexity - O(N*2)
    public static int findT(int[] a, int n, int[][] dp, int fee){
        dp[n][0] = 0;
        dp[n][1] = 0;
        for(int i=n-1;i>=0;i--){
            for(int buy=0;buy<=1;buy++){
                if(buy==1){
                    dp[i][buy] = Math.max(-a[i]+dp[i+1][0],0+dp[i+1][1]);
                }else{
                    dp[i][buy] = Math.max(a[i]-fee+dp[i+1][1],0+dp[i+1][0]);
                }
            }
        }
        return dp[0][1];
    }

    // Space Optimization
    // Time Complexity - O(N)
    // Space complexity - O(1)
    public static int findSO(int[] a, int n, int fee){
        int[] ahead = new int[2];
        int[] cur = new int[2];
        ahead[0]=ahead[1]=0;
        for(int i=n-1;i>=0;i--){
            for(int buy=0;buy<=1;buy++){
                int profit =0;
                if(buy==1){
                    profit = Math.max(-a[i]+ahead[0],0+ahead[1]);
                }else{
                    profit = Math.max(a[i]-fee+ahead[1],0+ahead[0]);
                }
                cur[buy]=profit;
            }
            int[] temp = ahead;
            ahead = cur;
            cur = temp;
        }
        return ahead[1];
    }

    // Variable Optimization
    // Time Complexity - O(N)
    // Space complexity - O(1)
    public static int findVO(int[] a, int n, int fee){
        int aheadNotBuy = 0;
        int aheadBuy =0;
        for(int i=n-1;i>=0;i--){
            int curBuy = Math.max(-a[i]+aheadNotBuy,0+aheadBuy);
            int curNotBuy = Math.max(a[i]-fee+aheadBuy,0+aheadNotBuy);
            aheadNotBuy = curNotBuy;
            aheadBuy = curBuy;
        }
        return aheadBuy;
    }
}