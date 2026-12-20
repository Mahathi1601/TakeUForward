package DynamicProgramming;
import java.util.*;
public class Knapsack01 {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] val = new int[n];
        for(int i=0;i<n;i++){
            val[i] = in.nextInt();
        }
        int[] wt = new int[n];
        for(int i=0;i<n;i++){
            wt[i] = in.nextInt();
        }
        int W = in.nextInt();
        System.out.println(fR(n-1,W,wt,val));
        int[][] dp = new int[n][W+1];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        System.out.println(fM(n-1,W,wt,val,dp));
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],0);
        }
        System.out.println(fT(n,W,wt,val,dp));
        System.out.println(fSO(n,W,wt,val));
        System.out.println(fMSO(n,W,wt,val));

    }

    // recursion
    //Time complexity - O(2^N)
    // Space complexity - O(N)
    public static int fR(int idx, int w , int[] wt, int[] val){
        if(idx==0){
            if(wt[0]<=w){
                return val[0];
            }else{
                return 0;
            }
        }
        int notTake = 0+fR(idx-1,w,wt,val);
        int take = Integer.MIN_VALUE;
        if(wt[idx]<=w){
            take = val[idx]+fR(idx-1,w-wt[idx],wt,val);
        }
        return Math.max(take,notTake);
    }

    // Memoization
    // Time Complexity - O(N*W)
    // Space Complexity - O(N*W)+O(N)
    public static int fM(int idx, int w , int[] wt, int[] val,int[][] dp){
        if(idx==0){
            if(wt[0]<=w){
                return val[0];
            }else{
                return 0;
            }
        }
        if(dp[idx][w]!=-1){
            return dp[idx][w];
        }
        int notTake = 0+fM(idx-1,w,wt,val,dp);
        int take = Integer.MIN_VALUE;
        if(wt[idx]<=w){
            take = val[idx]+fM(idx-1,w-wt[idx],wt,val,dp);
        }
        dp[idx][w] = Math.max(take,notTake);
        return dp[idx][w];
    }

    // tabulation
    // time complexity - O(N*W)
    // space complexity - O(N*W)
    public static int fT(int n, int w , int[] wt, int[] val,int[][] dp){
        for(int i=wt[0];i<=w;i++){
            dp[0][i]=val[0];
        }
        for(int idx=1;idx<n;idx++){
            for(int cap=0;cap<=w;cap++){
                int notTake = 0+ dp[idx-1][cap];
                int take = Integer.MIN_VALUE;
                if(wt[idx]<=cap){
                    take = val[idx]+ dp[idx-1][cap-wt[idx]];
                }
                dp[idx][cap] = Math.max(take,notTake);
            }
        }
        return dp[n-1][w];
    }

    // 2-array space optimization 
    // time complexity - O(N*W)
    // space complexity - O(W)
    public static int fSO(int n, int w , int[] wt, int[] val){
        int[] prev = new int[w+1];
        int[] cur = new int[w+1];
        for(int i=wt[0];i<=w;i++){
            prev[i]=val[0];
        }
        for(int idx=1;idx<n;idx++){
            for(int cap=0;cap<=w;cap++){
                int notTake = 0 + prev[cap];
                int take = Integer.MIN_VALUE;
                if(wt[idx]<=cap){
                    take = val[idx]+ prev[cap-wt[idx]];
                }
                cur[cap] = Math.max(take,notTake);
            }
            prev = cur.clone();
        }
        return prev[w];
    }

    // 1-Array Space Optimization
    // Time complexity - O(N*W)
    // Space complexity - O(W)
    public static int fMSO(int n, int w , int[] wt, int[] val){
        int[] prev = new int[w+1];
        for(int i=wt[0];i<=w;i++){
            prev[i]=val[0];
        }
        for(int idx=1;idx<n;idx++){
            for(int cap=w;cap>=0;cap--){
                int notTake = 0 + prev[cap];
                int take = Integer.MIN_VALUE;
                if(wt[idx]<=cap){
                    take = val[idx]+ prev[cap-wt[idx]];
                }
                prev[cap] = Math.max(take,notTake);
            }
        }
        return prev[w];
    }


}
