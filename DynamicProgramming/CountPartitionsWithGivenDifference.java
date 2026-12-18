package DynamicProgramming;
import java.util.*;
public class CountPartitionsWithGivenDifference {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] arr = new int[n];
        int total = 0;
        for(int i=0;i<n;i++){
            arr[i]=in.nextInt();
            total += arr[i];
        }
        int k = in.nextInt();
        if(total-k<0 || (total-k)%2!=0){
            System.out.println("False");
        }else{
            System.out.println(countR(n-1,(total-k)/2,arr));
            int[][] dp = new int[n][((total-k)/2)+1];
            for(int i=0;i<n;i++){
                 Arrays.fill(dp[i],-1);
            }
            System.out.println(countM(n-1,(total-k)/2,arr,dp));
            for(int i=0;i<n;i++){
                Arrays.fill(dp[i],-1);
            }
            System.out.println(countT(n-1,(total-k)/2,arr,n,dp));
            System.out.println(countSO(n-1,(total-k)/2,arr,n));
        }
    }

    // Recursive
    // Time Complexity - O(2^N)
    // Space Complexity - O(N)
    public static int countR(int idx, int s, int[] arr){
        if(s==0){
            return 1;
        }
        if(idx==0){
            if(s==0 && arr[0]==0) return 2;
            if(s==0 || arr[0]==s) return 1;
            return 0;
        }
        int notPick = countR(idx-1,s,arr);
        int pick = 0;
        if(arr[idx]<=s){
            pick = countR(idx-1,s-arr[idx],arr);
        }
        return pick+notPick;

    }

    // Memoization
    // Time Complexity - O(N*Sum)
    // Space Complexity - O(N*Sum)+O(N)
    public static int countM(int idx, int s, int[] arr, int[][] dp){
        if(s==0){
            return 1;
        }
        if(idx==0){
            if(s==0 && arr[0]==0) return 2;
            if(s==0 || arr[0]==s) return 1;
            return 0;
        }
        if(dp[idx][s]!=-1){
            return dp[idx][s];
        }
        int notPick = countM(idx-1,s,arr,dp);
        int pick = 0;
        if(arr[idx]<=s){
            pick = countM(idx-1,s-arr[idx],arr,dp);
        }
        dp[idx][s] = pick+notPick;
        return dp[idx][s];

    }

    // Tabulation
    // Time Complexity - O(N*Sum)
    // Space Complexity - O(N*Sum)
    public static int countT(int idx, int s, int[] arr, int n , int[][] dp){
        dp[0][0] = 1;
        if(arr[0]<=s){
            if(dp[0][arr[0]] == -1){
                dp[0][arr[0]] = 0;
            }
            dp[0][arr[0]] += 1;
        }
        for(int i=1;i<n;i++){
            for(int j=0;j<=s;j++){
                int notPick = (dp[i-1][j] == -1) ? 0 : dp[i-1][j];
                int pick = 0;
                if(arr[i]<=j){
                    pick = (dp[i-1][j-arr[i]] == -1) ? 0 : dp[i-1][j-arr[i]];
                }
                dp[i][j] = pick+notPick;
            }
        }
        return dp[n-1][s];
    }

    // space optimization
    // Time Complexity - O(N*sum)
    // Space Complexity - O(sum)
    public static int countSO(int idx, int s, int[] arr, int n){
        int[] prev = new int[s+1];
        int[] cur = new int[s+1];
        prev[0] = 1;
        if(arr[0]<=s){
            prev[arr[0]]+=1;
        }
        for(int i=1;i<n;i++){
             cur[0] = 1;
            for(int j=1;j<=s;j++){
                int notPick = prev[j];
                int pick = 0;
                if(arr[i]<=j){
                    pick = prev[j-arr[i]];
                }
                cur[j] = pick+notPick;
            }
            prev=cur;
            cur = new int[s+1];
        }
        return prev[s];
    }

}
