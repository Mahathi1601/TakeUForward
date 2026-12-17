// Leetcode 1463
package DynamicProgramming;
import java.util.*;
public class CherryPickup {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int m = in.nextInt();
        int[][] grid = new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                grid[i][j] = in.nextInt();
            }
        }
        System.out.println(pickR(0,0,m-1,grid,n,m));
        int[][][] dp = new int[n][m][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                Arrays.fill(dp[i][j],-1);
            }
        }
        System.out.println(pickM(0,0,m-1,grid,n,m,dp));
        System.out.println(pickT(grid,n,m,dp));
        System.out.println(pickSO(grid,n,m));
    }

    // Recursive
    // Time Complexity - O(3^n + 3^n)
    // Space Complexity - O(N)
    public static int pickR(int i, int j1, int j2, int[][] a, int n, int m){
        if(j1<0 || j1>=m || j2<0 || j2>=m){
            return (int)-1e8;
        }
        if(i==n-1){
            if(j1==j2){
                return a[i][j1];
            }else{
                return a[i][j1]+a[i][j2];
            }
        }
        int maxi = (int)-1e8;
        for(int d1=-1;d1<2;d1++){
            for(int d2=-1;d2<2;d2++){
                if(j1==j2){
                    maxi = Math.max(maxi,a[i][j1]+pickR(i+1,j1+d1,j2+d2,a,n,m));
                }else{
                    maxi = Math.max(maxi,a[i][j1]+a[i][j2]+pickR(i+1,j1+d1,j2+d2,a,n,m));
                }
            }
        }
        return maxi;
    }

    // Memoization
    // Time Complexity - O(N*M*M*3*3)
    // Space Complexity - O(N*M*N)+O(N)
    public static int pickM(int i, int j1, int j2, int[][] a, int n, int m, int[][][] dp){
        if(j1<0 || j1>=m || j2<0 || j2>=m){
            return (int)-1e8;
        }
        if(i==n-1){
            if(j1==j2){
                return a[i][j1];
            }else{
                return a[i][j1]+a[i][j2];
            }
        }
        if(dp[i][j1][j2]!=-1){
            return dp[i][j1][j2];
        }
        int maxi = (int)-1e8;
        for(int d1=-1;d1<2;d1++){
            for(int d2=-1;d2<2;d2++){
                if(j1==j2){
                    maxi = Math.max(maxi,a[i][j1]+pickM(i+1,j1+d1,j2+d2,a,n,m,dp));
                }else{
                    maxi = Math.max(maxi,a[i][j1]+a[i][j2]+pickM(i+1,j1+d1,j2+d2,a,n,m,dp));
                }
            }
        }
        dp[i][j1][j2] = maxi;
        return dp[i][j1][j2];
    }

    // Tabulation
    // Time Complexity - O(N*M*M*3*3)
    // Space Complexity - O(N*M*N)
    public static int pickT(int[][] a, int n, int m, int[][][] dp){
        for(int j1=0;j1<m;j1++){
            for(int j2=0;j2<m;j2++){
                if(j1==j2){
                    dp[n-1][j1][j2] = a[n-1][j1];
                }else{
                     dp[n-1][j1][j2] = a[n-1][j1]+a[n-1][j2];
                }
            }
        }
        for(int i=n-2;i>=0;i--){
            for(int j1=0;j1<m;j1++){
                for(int j2=0;j2<m;j2++){
                    int maxi = (int)-1e8;
                    for(int d1=-1;d1<2;d1++){
                        for(int d2=-1;d2<2;d2++){
                            int val = 0;
                            if(j1==j2){
                                val = a[i][j1];
                            }else{
                                val = a[i][j1]+a[i][j2];
                            }
                            if(j1+d1>=0 && j1+d1<m && j2+d2>=0 && j2+d2<m){
                                val += dp[i+1][j1+d1][j2+d2];
                            }else{
                                val += (int)-1e8;
                            }
                            maxi = Math.max(maxi,val);
                        }
                    }
                    dp[i][j1][j2] = maxi;
                }
            }
        }
        return dp[0][0][m-1];
    }

    // Space optimization
    // Time Complexity - O(N*M*M*3*3)
    // Space Complexity - O(N*M)
    public static int pickSO(int[][] a, int n, int m){
        int[][] front = new int[m][m];
        int[][] cur = new int[m][m];
        for(int j1=0;j1<m;j1++){
            for(int j2=0;j2<m;j2++){
                if(j1==j2){
                    front[j1][j2] = a[n-1][j1];
                }else{
                    front[j1][j2] = a[n-1][j1]+a[n-1][j2];
                }
            }
        }
        for(int i=n-2;i>=0;i--){
            for(int j1=0;j1<m;j1++){
                for(int j2=0;j2<m;j2++){
                    int maxi = (int)-1e8;
                    for(int d1=-1;d1<2;d1++){
                        for(int d2=-1;d2<2;d2++){
                            int val = 0;
                            if(j1==j2){
                                val = a[i][j1];
                            }else{
                                val = a[i][j1]+a[i][j2];
                            }
                            if(j1+d1>=0 && j1+d1<m && j2+d2>=0 && j2+d2<m){
                                val += front[j1+d1][j2+d2];
                            }else{
                                val += (int)-1e8;
                            }
                            maxi = Math.max(maxi,val);
                        }
                    }
                    cur[j1][j2] = maxi;
                }
            }
            int[][] temp = front;
            front = cur;
            cur = temp;
        }
        return front[0][m-1];
    }
    
}
