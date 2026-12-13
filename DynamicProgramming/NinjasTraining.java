package DynamicProgramming;
import java.util.*;
public class NinjasTraining {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[][] arr = new int[n][3]; 
        for(int i=0;i<n;i++){
            for(int j=0;j<3;j++){
                arr[i][j] = in.nextInt();
            }
        }
        int[][] dp = new int[n+1][4];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        int count = countDays(n-1,3,arr,dp);
        //int count = countDays(n-1,3,arr);
        //int count = countTab(n,arr,dp);
        //int count = countSO(n,arr);
        System.out.println(count);
    }
    // Recursive
    // Time Complexity = O(3^N)
    // Space Complexity = O(N)
    public static int countDays(int n, int last, int[][] arr){
        int maxi = 0;
        if(n==0){
            for(int i=0;i<3;i++){
                if(i!=last){
                    maxi = Math.max(maxi,arr[0][i]);
                }
            }
            return maxi;
        }
        for(int i=0;i<3;i++){
            if(i!=last){
                int points = arr[n][i]+countDays(n-1,i,arr);
                maxi = Math.max(maxi,points);
            }
        }
        return maxi;
    }

    // Memoization
    // Time Complexity - O(N*3*4)
    // Space Complexity - O(4N)+O(N)
    public static int countDays(int n, int last, int[][] arr, int[][] dp){
        int maxi = 0;
        if(n==0){
            for(int i=0;i<3;i++){
                if(i!=last){
                    maxi = Math.max(maxi,arr[0][i]);
                }
            }
            return maxi;
        }
        if(dp[n][last]!=-1){
            return dp[n][last];
        }
        for(int i=0;i<3;i++){
            if(i!=last){
                int points = arr[n][i]+countDays(n-1,i,arr,dp);
                maxi = Math.max(maxi,points);
            }
        }
        dp[n][last] = maxi;
        return dp[n][last];
    }
    

    // Tabulation
    // Time Complexity - O(N*3*4)
    // Space Complexity - O(4N)
    public static int countTab(int n ,int[][] arr, int[][] dp){
        dp[0][0] = Math.max(arr[0][1],arr[0][2]);
        dp[0][1] = Math.max(arr[0][0],arr[0][2]);
        dp[0][2] = Math.max(arr[0][0], arr[0][1]);
        dp[0][3] = Math.max(arr[0][0], Math.max(arr[0][1], arr[0][2]));
        for(int day=1;day<n;day++){
            for(int last=0;last<4;last++){
                dp[day][last]=0;
                for(int i=0;i<3;i++){
                    if(i!=last){
                        int points = arr[day][i]+dp[day-1][i];
                        dp[day][last]=Math.max(dp[day][last],points);
                    }
                }
            }
        }
        return dp[n-1][3];
    }
    

    // Space Optimization
    // Time Complexity - O(N*3*4)
    // Space Complexity - O(4)
     public static int countSO(int n , int[][] arr){
        int[] dp = new int[4];
        dp[0] = Math.max(arr[0][1],arr[0][2]);
        dp[1] = Math.max(arr[0][0],arr[0][2]);
        dp[2] = Math.max(arr[0][0], arr[0][1]);
        dp[3] = Math.max(arr[0][0], Math.max(arr[0][1], arr[0][2]));
        for(int day=1;day<n;day++){
            int[] curr = new int[4];
            for(int last=0;last<4;last++){
                curr[last] = 0;
                for(int i=0;i<3;i++){
                    if(i!=last){
                        int points = arr[day][i]+dp[i];
                        curr[last]=Math.max(curr[last],points);
                    }
                }
            }
            dp = curr;
        }
        return dp[3];
    }
}
