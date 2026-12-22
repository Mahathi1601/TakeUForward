package DynamicProgramming;
import java.util.*;
public class RodCuttingProblem {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] price = new int[n];
        for(int i=0;i<n;i++){
            price[i] = in.nextInt();
        }
        int target = in.nextInt();
        System.out.println(collectR(n-1,target,price));
        int[][] dp = new int[n][target+1];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        System.out.println(collectM(n-1,target,price,dp));
        dp = new int[n][target+1];
        System.out.println(collectT(target,price,dp));
        System.out.println(collectSO(target,price));
    }
    
    // Recursion
    // Time Complexity - O(exponential)
    // Space Complexity - O(target)
    public static int collectR(int idx , int n, int[] price){
        if(idx==0){
            return (n*price[0]);
        }
        int notTake = collectR(idx-1,n,price);
        int take = Integer.MIN_VALUE;
        int rodLength = idx+1;
        if(rodLength<=n){
            take = price[idx] + collectR(idx,n-rodLength,price);
        }
        return Math.max(take,notTake);
    }

    // Memoization
    // Time Complexity - O(n*target)
    // Space Complexity - O(n*target)+O(target)
    public static int collectM(int idx , int n, int[] price,int[][] dp){
        if(idx==0){
            return (n*price[0]);
        }
        if(dp[idx][n]!=-1){
            return dp[idx][n];
        }
        int notTake = collectM(idx-1,n,price,dp);
        int take = Integer.MIN_VALUE;
        int rodLength = idx+1;
        if(rodLength<=n){
            take = price[idx] + collectM(idx,n-rodLength,price,dp);
        }
        dp[idx][n] = Math.max(take,notTake);
        return dp[idx][n];
    }

    // Tabulation 
    // Time Complexity - O(n*target)
    // Space Complexity - O(n*target)
    public static int collectT(int n, int[] price, int[][] dp){
        for(int x=0;x<=n;x++){
            dp[0][x] = x*price[0];
        }
        for(int idx=1;idx<n;idx++){
            for(int x=0;x<=n;x++){
                int notTake = dp[idx-1][x];
                int take = Integer.MIN_VALUE;
                int rodLength = idx+1;
                if(rodLength<=x){
                    take = price[idx] + dp[idx][x-rodLength];
                }
                dp[idx][x] = Math.max(take,notTake);
            }
        }
        return dp[n-1][n];
    }

    // Space Optimization
    // Time Complexity - O(n*target)
    // Space Complexity - O(target)
    public static int collectSO(int n, int[] price){
        int[] prev = new int[n+1];
        int[] cur = new int[n+1];
        for(int x=0;x<=n;x++){
            prev[x] = x*price[0];
        }
        for(int idx=1;idx<n;idx++){
            for(int x=0;x<=n;x++){
                int notTake = prev[x];
                int take = Integer.MIN_VALUE;
                int rodLength = idx+1;
                if(rodLength<=x){
                    take = price[idx] + cur[x-rodLength];
                }
                cur[x] = Math.max(take,notTake);
            }
            int[] temp = prev;
            prev = cur;
            cur = temp;
        }
        return prev[n];
    }

}
