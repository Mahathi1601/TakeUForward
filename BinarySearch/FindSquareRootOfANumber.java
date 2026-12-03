import java.util.Scanner;

public class FindSquareRootOfANumber {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int result = getSquare(n);
        System.out.println(result);
    }
    public static int getSquare(int n){
        int ans = 0;
        int l = 0;
        int h = n;
        while(l<=h){
            int mid = l+(h-l)/2;
            if(mid<=n/mid){
                ans = mid;
                l=mid+1;
            }else{
                h=mid-1;
            }
        }
        return ans;
    }
}
