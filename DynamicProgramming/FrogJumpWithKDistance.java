package DynamicProgramming;
import java.util.*;
public class FrogJumpWithKDistance {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] heights = new int[n];
        for(int i=0;i<n;i++){
            heights[i] = in.nextInt();
        }
        int k = in.nextInt();
        int[] dp = new int[n+1];
        Arrays.fill(dp,-1);
        int count = jumpsTab(n,dp,heights,k);
        System.out.println(count);
    }

    // Recursive
    // Time Complexity = O(2^N)
    // Space Complexity = O(N)+O(N)
    public static int jumps(int n, int[] a, int k){
        if(n==0){
            return 0;
        }
        int minSteps = Integer.MAX_VALUE;
        for(int j=1;j<=k;j++){
            if(n-j>=0){
                int jump = jumps(n-j,a,k)+Math.abs(a[n]-a[n-j]);
                minSteps = Math.min(minSteps,jump);
            }
        }
        return minSteps; 
    }

    // Memoization
    // Time Complexity - O(N*K)
    // Space Complexity - O(N)+O(N)
    public static int jumpsMemo(int n, int[] dp, int[] a, int k){
        if(n==0){
            return 0;
        }
        if(dp[n]!=-1){
            return dp[n];
        }
        int minSteps = Integer.MAX_VALUE;
        for(int j=1;j<=k;j++){
            if(n-j>=0){
                int jump = jumpsMemo(n-j,dp,a,k)+Math.abs(a[n]-a[n-j]);
                minSteps = Math.min(minSteps,jump);
            }
            dp[n] = minSteps;
        }
        return dp[n]; 
    }

    // Tabulation
    // Time Complexity - O(N*K)
    // Space Complexity - O(N)
    public static int jumpsTab(int n, int[] dp, int[] a, int k){
        dp[0] = 0;
        for(int i=1;i<n;i++){
            int minSteps = Integer.MAX_VALUE;
            for(int j=1;j<=k;j++){
                if(i-j>=0){
                    int jump = dp[i-j]+Math.abs(a[i]-a[i-j]);
                    minSteps = Math.min(minSteps,jump);
                }
            }
            dp[i] = minSteps;
        }
        return dp[n-1];
    }

    // Space Optimization
    // no space optimization
}
