// Leetcode 518
package DynamicProgramming;
import java.util.*;
public class CoinChangeII {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int amount = in.nextInt();
        int n = in.nextInt();
        int[] coins = new int[n];
        for(int i=0;i<n;i++){
            coins[i] = in.nextInt();
        }
        System.out.println(countR(n-1,amount,coins));
        int[][] dp = new int[n][amount+1];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        System.out.println(countM(n-1,amount,coins,dp));
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        System.out.println(countT(n,amount,coins,dp));
        System.out.println(countSO(n,amount,coins));
        
    }

    // Recursive
    // time complexity - Exponential
    // Space complexity - O(Target)
    public static int countR(int idx, int T , int[] a){
        if(idx==0){
            return ((T%a[0]==0)?1:0);
        }
        int notTake = countR(idx-1,T,a);
        int take = 0;
        if(a[idx]<=T){
            take = countR(idx,T-a[idx],a);
        }
        return take+notTake;
    }

    // Memoization
    // Time complexity - O(N*T)
    // Space complexity - O(N*T)+O(T)
    public static int countM(int idx, int T , int[] a, int[][] dp){
        if(idx==0){
            return ((T%a[0]==0)?1:0);
        }
        if(dp[idx][T]!=-1){
            return dp[idx][T];
        }
        int notTake = countM(idx-1,T,a,dp);
        int take = 0;
        if(a[idx]<=T){
            take = countM(idx,T-a[idx],a,dp);
        }
        dp[idx][T] = take+notTake;
        return dp[idx][T];
    }

    // Tabulation
    // Time Complexity - O(N*T)
    // Space Complexity - O(N*T)
    public static int countT(int n, int T , int[] a, int[][] dp){
        for(int t=0;t<=T;t++){
            dp[0][t] = ((t%a[0]==0)?1:0);
        }
        for(int idx=1;idx<n;idx++){
            for(int t=0;t<=T;t++){
                int notTake = dp[idx-1][t];
                int take = 0;
                if(a[idx]<=t){
                    take = dp[idx][t-a[idx]];
                }
                dp[idx][t] = take+notTake;
            }
        }
        return dp[n-1][T];
    }

    // Space Optimization
    // Time complexity - O(N*T)
    // Space complexity - O(T)
    public static int countSO(int n, int T , int[] a){
        int[] prev = new int[T+1];
        int[] cur = new int[T+1];
        for(int t=0;t<=T;t++){
            prev[t] = ((t%a[0]==0)?1:0);
        }
        for(int idx=1;idx<n;idx++){
            for(int t=0;t<=T;t++){
                int notTake = prev[t];
                int take = 0;
                if(a[idx]<=t){
                    take = cur[t-a[idx]];
                }
                cur[t] = take+notTake;
            }
            prev = cur.clone();
        }
        return prev[T];
    }
}
