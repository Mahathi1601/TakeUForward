// Leetcode 121
package DynamicProgramming;
import java.util.*;
public class BestTimeToBuyAndSellStock {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] prices = new int[n];
        for(int i=0;i<n;i++){
            prices[i] = in.nextInt();
        }
        int mini = prices[0];
        int profit = 0;
        for(int i=1;i<n;i++){
            int cost = prices[i]-mini;
            profit = Math.max(cost,profit);
            mini = Math.min(mini,prices[i]);
        }
        System.out.println(profit);
    }
}
