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
            long count = 0;
            long ways = 0;
            for(int i=0; i<n; i++) {
                arr[i] = sc.nextInt();
                if(arr[i]<=q) {
                    count++;
                }
                else {
                    if(count>=k) {
                        ways += (count-k+1)*(count-k+2)/2;
                    }
                    count = 0;
                }
            }
            if(count >= k)
                ways += (count-k+1)*(count-k+2)/2;
            System.out.println(ways);
        }
    }
}