package DynamicProgramming;
import java.util.*;
public class FrogJump {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] heights = new int[n];
        for(int i=0;i<n;i++){
            heights[i] = in.nextInt();
        }
        int[] dp = new int[n+1];
        Arrays.fill(dp,-1);
        int count = jumpsMemo(n-1,dp,heights);
        System.out.println(count);
    }

    // Recursive
    // Time Complexity = O(2^N)
    // Space Complexity = O(N)+O(N)
    public static int jumps(int n, int[] a){
        if(n==0){
            return 0;
        }
        int left = jumps(n-1,a)+Math.abs(a[n]-a[n-1]);
        int right = Integer.MAX_VALUE;
        if(n>1){
            right = jumps(n-2,a)+Math.abs(a[n]-a[n-2]);
        }
        return Math.min(left,right); 
    }

    // Memoization
    // Time Complexity - O(N)
    // Space Complexity - O(N)+O(N)
    public static int jumpsMemo(int n, int[] dp, int[] a){
        if(n==0){
            return 0;
        }
        if(dp[n]!=-1){
            return dp[n];
        }
        int left = jumpsMemo(n-1,dp,a)+Math.abs(a[n]-a[n-1]);
        int right = Integer.MAX_VALUE;
        if(n>1){
            right = jumpsMemo(n-2,dp,a)+Math.abs(a[n]-a[n-2]);
        }
        dp[n] = Math.min(left,right);
        return dp[n];
    }

    // Tabulation
    // Time Complexity - O(N)
    // Space Complexity - O(N)
    public static int jumpsTab(int n, int[] dp, int[] a){
        dp[0] = 0;
        for(int i=1;i<n;i++){
            int left = dp[i-1]+Math.abs(a[i]-a[i-1]);
            int right = Integer.MAX_VALUE;
            if(i>1){
                right = dp[i-2]+Math.abs(a[i]-a[i-2]);
            }
            dp[i] = Math.min(left,right);
        }
        return dp[n-1];
    }

    // Space Optimization
    // Time Complexity - O(N)
    // Space Complexity - O(1)
    public static int jumpsSO(int n, int[] a){
        int prev = 0;
        int prev2 = 0;
        for(int i=1;i<n;i++){
            int left = prev+Math.abs(a[i]-a[i-1]);
            int right = Integer.MAX_VALUE;
            if(i>1){
                right = prev2+Math.abs(a[i]-a[i-2]);
            }
            int x = Math.min(left,right);
            prev2 = prev;
            prev = x;
        }
        return prev;
    }
}
