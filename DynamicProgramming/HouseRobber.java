// Leetcode 213
package DynamicProgramming;
import java.util.*;
public class HouseRobber {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] nums = new int[n];
        for(int i=0;i<n;i++){
            nums[i] = in.nextInt();
        }
        if(nums.length==1){
            System.out.println(nums[0]);
        }else{
            int[] dp1 = new int[nums.length];
            int[] dp2 = new int[nums.length];
            Arrays.fill(dp1,-1);
            Arrays.fill(dp2,-1);
            int ans1 = countMax(nums.length-2,nums,dp1,0);
            int ans2 = countMax(nums.length-1,nums,dp2,1);
            System.out.println(Math.max(ans1,ans2));
        }
    }
    
    // Memoization
    // Time Complexity - O(N)
    // Space Complexity - O(N)+O(N)
     public static int countMax(int n, int[] nums, int[] dp, int start){
        if(n==start){
            return nums[start];
        }
        if(n<start){
            return 0;
        }
        if(dp[n]!=-1){
            return dp[n];
        }
        int pick = nums[n]+countMax(n-2,nums,dp,start);
        int notpick = 0+countMax(n-1,nums,dp,start);
        dp[n] = Math.max(pick,notpick);
        return dp[n];
    }

}
