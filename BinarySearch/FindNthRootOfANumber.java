import java.util.*;
public class FindNthRootOfANumber {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int m = in.nextInt();
        System.out.println(findRoot(n,m));
    }
    // Time complexity --> O(NlogM)
    // Space Complexity --> O(1)
    public static int findRoot(int n, int m){
        int l = 0;
        int h = m;
        while(l<=h){
            int mid = l+(h-l)/2;
            int res = pow(mid,n,m);
            if(res==1){
                return mid;
            }else if(res==0){
                l=mid+1;
            }else{
                h=mid-1;
            }
        }
        return -1;
    }
    public static int pow(int mid , int n , int m){
        long ans =1;
        for(int i=1;i<=n;i++){
            ans = ans*mid;
            if(ans>m){
                return 2;
            }
        }
        if(ans==m){
            return 1;
        }
        return 0;
    }
}
