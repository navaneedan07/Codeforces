import java.util.*;
public class PreparingOlympiad{
    static int n,l,r,x,sum=0,ans=0;
    public static void dfs(int i,int sum,int min,int max, int[] nums, int count) {
        if(i==nums.length) {
            if(count >=2 && sum>=l && sum<=r && x <= max-min)
                ans++;
            return;
        }
        int temp = min;
        dfs(i+1,sum+nums[i],Math.min(min,nums[i]),Math.max(max,nums[i]),nums,count+1);
        dfs(i+1,sum,min,max,nums,count);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n =  sc.nextInt();
        l = sc.nextInt();
        r = sc.nextInt();
        x = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++) {
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr);
        dfs(0,0,Integer.MAX_VALUE,Integer.MIN_VALUE,arr,0);
        System.out.print(ans);
    }
}