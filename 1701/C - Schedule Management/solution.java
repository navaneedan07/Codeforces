import java.util.*;
public class ScheduleManagement {
    public static boolean canComplete(int mid, int[] a, int n, int m) {
        long cap = 0;
        long xtra = 0;
        for(int i=0; i<n; i++) {
            if(a[i] > mid)
                xtra += a[i]-mid;
            else
                cap += (mid-a[i])/2;
        }
        return cap >= xtra;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- != 0) {
            int n = sc.nextInt();
            int m = sc.nextInt();
            int[] a = new int[n];
            for(int i=0; i<m; i++) {
                int x = sc.nextInt();
                a[x-1]++; 
            }
            int low = 1;
            int high = m*2;
            while(low < high) {
                int mid = low + (high-low)/2;
                if(canComplete(mid,a,n,m)) {
                    high =  mid;
                }
                else {
                    low = mid+1;
                }
            }
            System.out.println(low);
        }
    }
}
 
 