// Leetcode 188
package DynamicProgramming;
import java.util.*;
public class BestTimeToBuyAndSellStockIV {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] prices = new int[n];
        for(int i=0;i<n;i++){
            prices[i] = in.nextInt();
        }
        int k = in.nextInt();
        System.out.println(findR(prices,n,0,1,k));
        int[][][] dp = new int[n][2][k+1];
        for(int i=0;i<n;i++){
            for(int j=0;j<2;j++){
                Arrays.fill(dp[i][j],-1);
            }
        }
        System.out.println(findM(prices,n,0,1,k,dp));
        dp = new int[n+1][2][k+1];
        for(int i=0;i<n;i++){
            for(int j=0;j<2;j++){
                Arrays.fill(dp[i][j],-1);
            }
        }
        System.out.println(findT(prices,n,k,dp));
        System.out.println(findSO(prices,n,k));

        // Alternative approach
        System.out.println(find2R(prices,n,0,0,k));
        int[][] dp2 = new int[n][2*k];
        for(int i=0;i<n;i++){
            Arrays.fill(dp2[i],-1);
        }
        System.out.println(find2M(prices,n,dp2,0,0,k));
        dp2 = new int[n+1][2*k+1];
        System.out.println(find2T(prices,n,k,dp2));
        System.out.println(find2SO(prices,n,k));
    }

    // Recursive
    // time complexity - O(2^N) exponential
    // space complexity - O(N)
    public static int findR(int[] a ,int n, int ind, int buy, int cap){
        if(cap==0){
            return 0;
        }
        if(ind==n){
            return 0;
        }
        if(buy==1){
            return Math.max(-a[ind]+findR(a,n,ind+1,0,cap),0+findR(a,n,ind+1,1,cap));
        }else{
            return Math.max(a[ind]+findR(a,n,ind+1,1,cap-1),0+findR(a,n,ind+1,0,cap));
        }
    }

    // Memoization
    // Memoization
    // Time Complexity - O(N*2*K)
    // Space complexity - O(N*2*K)+O(N)
     public static int findM(int[] a ,int n, int ind, int buy, int cap, int[][][] dp){
        if(cap==0){
            return 0;
        }
        if(ind==n){
            return 0;
        }
        if(dp[ind][buy][cap]!=-1){
            return dp[ind][buy][cap];
        }
        if(buy==1){
            return dp[ind][buy][cap] = Math.max(-a[ind]+findM(a,n,ind+1,0,cap,dp),0+findM(a,n,ind+1,1,cap,dp));
        }else{
            return dp[ind][buy][cap] = Math.max(a[ind]+findM(a,n,ind+1,1,cap-1,dp),0+findM(a,n,ind+1,0,cap,dp));
        }
    }

    // Tabulation
    // Time Complexity - O(N*2*K)
    // Space complexity - O(N*2*K)
    public static int findT(int[] a ,int n, int k, int[][][] dp){
        for(int ind=0;ind<n;ind++){
            for(int buy=0;buy<=1;buy++){
                dp[ind][buy][0] = 0;
            }
        }
        for(int buy=0;buy<=1;buy++){
            for(int cap=1;cap<=k;cap++){
                dp[n][buy][cap]=0;
            }
        }
        for(int ind=n-1;ind>=0;ind--){
            for(int buy=0;buy<=1;buy++){
                for(int cap=1;cap<=k;cap++){
                    if(buy==1){
                        dp[ind][buy][cap] = Math.max(-a[ind]+dp[ind+1][0][cap],0+dp[ind+1][1][cap]);
                    }else{
                        dp[ind][buy][cap] = Math.max(a[ind]+dp[ind+1][1][cap-1],0+dp[ind+1][0][cap]);
                    }
                }
            }
        }
        return dp[0][1][k];
    }

    // Space Optimization
    // Time Complexity - O(N*2*K)
    // Space complexity - O(2*K)
    public static int findSO(int[] a ,int n, int k){
        int[][] after = new int[2][k+1];
        int[][] cur = new int[2][k+1];
        for(int ind=n-1;ind>=0;ind--){
            for(int buy=0;buy<=1;buy++){
                for(int cap=1;cap<=k;cap++){
                    if(buy==1){
                        cur[buy][cap] = Math.max(-a[ind]+after[0][cap],0+after[1][cap]);
                    }else{
                        cur[buy][cap] = Math.max(a[ind]+after[1][cap-1],0+after[0][cap]);
                    }
                }
            }
            int[][] temp = after;
            after = cur;
            cur = temp;
        }
        return after[1][k];
    }
     

    // Alternate approach - Recursion
    // Time Complexity - O(2^N)
    // Space complexity - O(N)
    public static int find2R(int[] a , int n, int ind , int x, int k){
        if(ind==n || x==2*k){
            return 0;
        }
        if(x%2==0){
            return Math.max(-a[ind]+find2R(a,n,ind+1,x+1,k),0+find2R(a,n,ind+1,x,k));
        }else{
            return Math.max(a[ind]+find2R(a,n,ind+1,x+1,k),0+find2R(a,n,ind+1,x,k));
        }
    }

    // Alternate approach - Memoization
    // Time Complexity - O(N*2K)
    // Space complexity - O(N*2K)+O(N)
    public static int find2M(int[] a , int n, int[][] dp, int ind , int x, int k){
        if(ind==n || x==2*k){
            return 0;
        }
        if(dp[ind][x]!=-1){
            return dp[ind][x];
        }
        if(x%2==0){
            return dp[ind][x] = Math.max(-a[ind]+find2M(a,n,dp,ind+1,x+1,k),0+find2M(a,n,dp,ind+1,x,k));
        }else{
            return dp[ind][x] = Math.max(a[ind]+find2M(a,n,dp,ind+1,x+1,k),0+find2M(a,n,dp,ind+1,x,k));
        }
    }

    // Alternate approach - Tabulation
    // Time Complexity - O(N*2K)
    // Space complexity - O(N*2K)
    public static int find2T(int[] a , int n, int k , int[][] dp){
        for(int i=0;i<=2*k;i++){
            dp[n][i] = 0; 
        }
        for(int i=0;i<n;i++){
            dp[i][2*k] = 0;
        }
        for(int ind=n-1;ind>=0;ind--){
            for(int x=2*k-1;x>=0;x--){
                if(x%2==0){
                    dp[ind][x] = Math.max(-a[ind]+dp[ind+1][x+1],0+dp[ind+1][x]);
                }else{
                    dp[ind][x] = Math.max(a[ind]+dp[ind+1][x+1],0+dp[ind+1][x]);
                }
            }
        }
        return dp[0][0];
    }

    // Alternate approach - Space optimization
    // Time Complexity - O(N*2K)
    // Space complexity - O(2*K)
    public static int find2SO(int[] a , int n, int k){
        int[] prev = new int[2*k+1];
        int[] cur = new int[2*k+1];
        for(int ind=n-1;ind>=0;ind--){
            for(int x=2*k-1;x>=0;x--){
                if(x%2==0){
                    cur[x] = Math.max(-a[ind]+prev[x+1],0+prev[x]);
                }else{
                    cur[x] = Math.max(a[ind]+prev[x+1],0+prev[x]);
                }
            }
            int[] temp = prev;
            prev = cur;
            cur = temp;
        }
        return prev[0];
    }
}