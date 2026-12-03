import java.util.Scanner;

public class FindOutHowManyTimesTheArrayIsRotated {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = in.nextInt();
        }
        int number = find(arr);
        System.out.println(number);
    }
    //Time complexity - O(log N)
    //Space complexity - O(1)
    public static int find(int[] arr){
        int ans = -1;
        int l = 0;
        int h = arr.length-1;
        while(l<=h){
            int mid = l+(h-l)/2;
            if(arr[l]<=arr[h]){
                ans = l;
                break;
            }
            if(arr[l]<=arr[mid]){
                if(ans==-1 || arr[l]<arr[ans]){
                    ans = l;
                }
                l = mid+1;
            }else{
                if(ans==-1 || arr[mid]<arr[ans]){
                    ans = mid;
                }
                h = mid-1;
            }
        }
        return ans;
    }
}
