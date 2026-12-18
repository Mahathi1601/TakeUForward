// Leetcode 1049
package DynamicProgramming;
import java.util.*;
public class PartitionSetIntoTwoSubsets {
     public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = in.nextInt();
        }
        int total = 0;
        for(int i=0;i<arr.length;i++){
            total += arr[i];
        }
        int[][] dp = new int[n][total+1];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        System.out.println(checkT(total,arr,n,dp));
    }
    // Tabulation
    // Time Complexity - O(N*target)
    // Space Complexity - O(N*target)
    public static int checkT(int k, int[] arr, int n, int[][] dp){
        for(int i=0;i<n;i++){
            dp[i][0] = 1;
        }
        if(arr[0]<=k){
            dp[0][arr[0]] = 1;
        }
        for(int ind=1;ind<n;ind++){
            for(int target=1;target<=k;target++){
                boolean notTake = dp[ind-1][target]==1; 
                boolean take = false;
                if(target>=arr[ind]){
                    take = dp[ind-1][target-arr[ind]]==1; 
                }
                dp[ind][target]=(take||notTake)?1:0;
            }
        }
        int mini = (int)1e9;
        for(int i=0;i<=k/2;i++){
            if(dp[n-1][i]==1){
                mini = Math.min(mini,Math.abs(k-i-i));
            }
        }
        return mini;
    }
}