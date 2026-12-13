// Leetcode 70

package DynamicProgramming;

import java.util.*;

public class ClimbingStairs {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int count = climbStairs(n);
        System.out.println(count);

    }
    public static int climbStairs(int n) {
        int[] dp = new int[n+1];
        Arrays.fill(dp,-1);
        int cnt = f(n,dp);
        return cnt;
    }
    public static int f(int n, int[] dp){
        if(n==0){
            return 1;
        }
        if(n==1){
            return 1;
        }
        if(dp[n]!=-1){
            return dp[n];
        }
        dp[n] = f(n-1,dp)+f(n-2,dp);
        return dp[n];
    }
}
