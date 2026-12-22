package DynamicProgramming;
import java.util.*;
public class UnboundedKnapsack {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] weights = new int[n];
        int[] values = new int[n];
        for(int i=0;i<n;i++){
            weights[i] = in.nextInt();
        }
        for(int i=0;i<n;i++){
            values[i] = in.nextInt();
        }
        int capacity = in.nextInt();
        System.out.println(calR(n-1,capacity,weights,values));
        int[][] dp = new int[n][capacity+1];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        System.out.println(calM(n-1,capacity,weights,values,dp));
        System.out.println(calT(n,capacity,weights,values,dp));
        System.out.println(calSO(n,capacity,weights,values));

    }

    // Recursion
    // Time complexity - exponential
    // Space complexity - O(capacity)
    public static int calR(int idx, int W, int[] wt, int[] val){
        if(idx==0){
            return ((W/wt[0])*val[0]);
        }
        int notTake = calR(idx-1,W,wt,val);
        int take = Integer.MIN_VALUE;
        if(wt[idx]<=W){
            take = val[idx] + calR(idx,W-wt[idx],wt,val);
        }
        return Math.max(take,notTake);
    }

    // Memoization
    // Time complexity - O(N*capacity)
    // Space complexity - O(N*capacity)+O(capacity)
    public static int calM(int idx, int W, int[] wt, int[] val, int[][] dp){
        if(idx==0){
            return ((W/wt[0])*val[0]);
        }
        if(dp[idx][W]!=-1){
            return dp[idx][W];
        }
        int notTake = calM(idx-1,W,wt,val,dp);
        int take = Integer.MIN_VALUE;
        if(wt[idx]<=W){
            take = val[idx] + calM(idx,W-wt[idx],wt,val,dp);
        }
        dp[idx][W] = Math.max(take,notTake);
        return dp[idx][W];
    }

    // Tabulation
    // Time Complexity - O(N*capacity)
    // Space Complexity - O(N*capacity)
    public static int calT(int n, int W, int[] wt, int[] val, int[][] dp){
        for(int w=0;w<=W;w++){
            dp[0][w] = (w/wt[0])*val[0];
        }
        for(int idx=1;idx<n;idx++){
            for(int w=0;w<=W;w++){
                int notTake = dp[idx-1][w];
                int take = Integer.MIN_VALUE;
                if(wt[idx]<=w){
                    take = val[idx] + dp[idx][w-wt[idx]];
                }
                dp[idx][w] = Math.max(take,notTake);
            }
        }
        return dp[n-1][W];
    }

    // Space Optimization
    // Time complexity - O(N*capacity)
    // Space Complexity - O(capacity)
    public static int calSO(int n, int W, int[] wt, int[] val){
        int[] prev = new int[W+1];
        int[] cur = new int[W+1];
        for(int w=0;w<=W;w++){
            prev[w] = (w/wt[0])*val[0];
        }
        for(int idx=1;idx<n;idx++){
            for(int w=0;w<=W;w++){
                int notTake = prev[w];
                int take = Integer.MIN_VALUE;
                if(wt[idx]<=w){
                    take = val[idx] + cur[w-wt[idx]];
                }
                cur[w] = Math.max(take,notTake);
            }
            int[] temp = prev;
            prev = cur;
            cur = temp;
        }
        return prev[W];
    }
}
