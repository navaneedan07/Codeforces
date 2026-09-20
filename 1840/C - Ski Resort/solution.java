import java.util.*;
public class SkiResort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- != 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            int q = sc.nextInt();
            int[] arr = new int[n];
            long ways = 0;
            int l = 0;
            for(int r=0; r<n; r++) {
                arr[r] = sc.nextInt();
                if(arr[r]<=q) {
                    if(r-l+1 >= k)
                        ways += r-l-k+2;
                }
                else {
                    l = r+1;
                }
            }
            System.out.println(ways);
        }
    }
}