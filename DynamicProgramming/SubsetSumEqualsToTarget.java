package DynamicProgramming;
import java.util.*;
public class SubsetSumEqualsToTarget {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = in.nextInt();
        }
        int target = in.nextInt();
        System.out.println(checkR(n-1,target,arr));
        int[][] dp = new int[n][target+1];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        System.out.println(checkM(n-1,target,arr,dp));
        System.out.println(checkT(target,arr,n,dp));
        System.out.println(checkSO(target, arr, n));
    }

    //Recursive
    // Time Complexity - O(2^N)
    // Space Complexity - O(N)
    public static boolean checkR(int ind , int target, int[] arr){
        if(target==0){
            return true;
        }
        if(ind==0){
            return arr[0]==target;
        }
        boolean notTake = checkR(ind-1, target, arr);
        boolean take = false;
        if(target>=arr[ind]){
            take = checkR(ind-1, target-arr[ind], arr);
        }
        return take|notTake;
    }
    
    // Memoization
    // Time Complexity - O(N*target)
    // Space Complexity - O(N) + O(N*target)
    public static boolean checkM(int ind , int target, int[] arr, int[][] dp){
        if(target==0){
            return true;
        }
        if(ind==0){
            return arr[0]==target;
        }
        if(dp[ind][target]!=-1){
            return dp[ind][target]==1;
        }
        boolean notTake = checkM(ind-1, target, arr, dp);
        boolean take = false;
        if(target>=arr[ind]){
            take = checkM(ind-1, target-arr[ind], arr, dp);
        }
        boolean ans = take||notTake;
        dp[ind][target] = ans?1:0;
        return ans;
    }

    // Tabulation
    // Time Complexity - O(N*target)
    // Space Complexity - O(N*target)
    public static boolean checkT(int k, int[] arr, int n, int[][] dp){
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
                dp[ind][target]= (take||notTake)?1:0;
            }
        }
        return dp[n-1][k]==1;
    }

    // Space Optimization
    // Time Complexity - O(N*target)
    // Space Complexity - O(target)
    public static boolean checkSO(int k, int[] arr, int n){
        boolean[] prev = new boolean[k+1];
        boolean[] cur = new boolean[k+1];
        prev[0] = true;
        if(arr[0]<=k) {
            prev[arr[0]] = true;
        }
        for(int ind=1;ind<n;ind++){
            cur[0] = true;
            for(int target=1;target<=k;target++){
                boolean notTake = prev[target];
                boolean take = false;
                if(arr[ind]<=target){
                    take = prev[target-arr[ind]];
                }
                cur[target] = take||notTake;
            }
            prev = cur;
        }
        return prev[k];
    }
}
