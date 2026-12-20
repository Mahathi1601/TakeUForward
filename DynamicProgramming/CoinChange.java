package DynamicProgramming;

import java.util.Arrays;
import java.util.Scanner;

public class CoinChange {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] coins = new int[n];
        for(int i=0;i<n;i++){
            coins[i] = in.nextInt();
        }
        int amount = in.nextInt();
        int cnt = countR(coins,n-1,amount);
        if(cnt >= (int)1e9){
            cnt = -1;
        }
        System.out.println(cnt);
        int[][] dp = new int[n][amount+1];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        cnt = countM(coins,coins.length-1,amount,dp);
        if(cnt >= (int)1e9){
            cnt = -1;
        }
        System.out.println(cnt);
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        cnt = countT(coins,coins.length,amount,dp);
        if(cnt >= (int)1e9){
            cnt = -1;
        }
        System.out.println(cnt);
        cnt = countSO(coins,coins.length,amount);
        if(cnt >= (int)1e9){
            cnt = -1;
        }
        System.out.println(cnt);
    }

    // Recursive
    // Time Complexity - exponential
    // space Complexity - O(Target)
    public static int countR(int[] a , int idx, int T){
        if(idx==0){
            if(T%a[idx]==0){
                return T/a[idx];
            }else{
                return (int)1e9;
            }
        }
        int notTake = 0+countR(a,idx-1,T);
        int take = (int)1e9;
        if(a[idx]<=T){
            take = 1+countR(a,idx,T-a[idx]);
        }
        return Math.min(notTake,take);
    }

    // Memoization
    // time Complexity - O(N*T)
    // Space Complexity - O(N*T)+O(T)
    public static int countM(int[] a , int idx, int T,int[][] dp){
        if(idx==0){
            if(T%a[idx]==0){
                return T/a[idx];
            }else{
                return (int)1e9;
            }
        }
        if(dp[idx][T]!=-1){
            return dp[idx][T];
        }
        int notTake = 0+countM(a,idx-1,T,dp);
        int take = (int)1e9;
        if(a[idx]<=T){
            take = 1+countM(a,idx,T-a[idx],dp);
        }
        return dp[idx][T] = Math.min(notTake,take);
    }

    // Tabulation
    // Time Complexity - O(N*T)
    // Space Complexity - O(N*T)
    public static int countT(int[] a , int n, int T,int[][] dp){
        for(int t=0;t<=T;t++){
            if(t%a[0]==0){
                dp[0][t] = t/a[0];
            }else{
                dp[0][t] = (int)1e9;
            }
        }
        for(int idx=1;idx<n;idx++){
            for(int t=0;t<=T;t++){
                int notTake = 0 + dp[idx-1][t];
                int take = (int)1e9;
                if(a[idx]<=t){
                    take = 1 + dp[idx][t-a[idx]];
                }
                dp[idx][t] = Math.min(notTake,take);
            }
        }
        return dp[n-1][T];
    }

    // Space Optimization
    // Time Complexity - O(N*T)
    // Space Complexity - O(T)
    public static int countSO(int[] a , int n, int T){
        int[] prev= new int[T+1];
        int[] cur = new int[T+1];
        for(int t=0;t<=T;t++){
            if(t%a[0]==0){
                prev[t] = t/a[0];
            }else{
                prev[t] = (int)1e9;
            }
        }
        for(int idx=1;idx<n;idx++){
            Arrays.fill(cur,(int)1e9);
            for(int t=0;t<=T;t++){
                int notTake = 0 + prev[t];
                int take = (int)1e9;
                if(a[idx]<=t){
                    take = 1 + cur[t-a[idx]];
                }
                cur[t] = Math.min(notTake,take);
            }
            prev = cur.clone();
        }
        return prev[T];
    }
}
