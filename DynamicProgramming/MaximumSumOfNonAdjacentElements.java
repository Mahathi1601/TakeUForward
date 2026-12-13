// Leetcode 198
package DynamicProgramming;
import java.util.*;
public class MaximumSumOfNonAdjacentElements {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] nums = new int[n];
        for(int i=0;i<n;i++){
            nums[i] = in.nextInt();
        }
        int[] dp = new int[n+1];
        Arrays.fill(dp,-1);
        System.out.println(countMax(nums.length-1,nums));
        System.out.println(countMax(nums.length-1,nums,dp));
        System.out.println(countTab(nums.length,nums,dp));
        System.out.println(countSO(nums.length,nums));
    }

    // Recursion
    // Time Complexity - O(2^N)
    // Space Complexity - O(N)
    public static int countMax(int n, int[] nums){
        if(n==0){
            return nums[0];
        }
        if(n<0){
            return 0;
        }
        int pick = nums[n]+countMax(n-2,nums);
        int notpick = 0+countMax(n-1,nums);
        return Math.max(pick,notpick);
    }

    // Memoization
    // Time Complexity - O(N)
    // Space Complexity - O(N)+O(N)
    public static int countMax(int n, int[] nums, int[] dp){
        if(n==0){
            return nums[0];
        }
        if(n<0){
            return 0;
        }
        if(dp[n]!=-1){
            return dp[n];
        }
        int pick = nums[n]+countMax(n-2,nums,dp);
        int notpick = 0+countMax(n-1,nums,dp);
        dp[n] = Math.max(pick,notpick);
        return dp[n];
    }

    // Tabulation
    // Time Complexity - O(N)
    // Space Complexity - O(N)
    public static int countTab(int n, int[] nums, int[] dp){
        dp[0]=nums[0];
        for(int i=1;i<n;i++){
            int pick = nums[i];
            if(i>1){pick+=dp[i-2];}
            int notpick = dp[i-1];
            dp[i] = Math.max(pick,notpick);
        }
        return dp[n-1];
    }

    // Space Optimization
    // Time Complexity - O(N)
    // Space Complexity - O(1)
    public static int countSO(int n, int[] nums){
        int prev = nums[0];
        int prev2 = 0;
        for(int i=1;i<n;i++){
            int take = nums[i];
            if(i>1){
                take+=prev2;
            }        
            int nottake = prev;
            int x = Math.max(take,nottake);
            prev2 = prev;
            prev = x;
        }
        return prev;
    }
}
