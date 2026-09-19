// 0 3 -2 5 -1
// -2 -1 0 3 5
 
import java.util.*;
public class PairofTopics {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        int[] b = new int[n];
        for(int i=0; i<n; i++)
            a[i] = sc.nextInt();
        for(int i=0; i<n; i++)
            b[i] = sc.nextInt();
        int[] c = new int[n];
        for(int i=0; i<n; i++) {
            c[i] = a[i]-b[i];
        }
        Arrays.sort(c);
        long ans = 0;
        int low = 0;
        int high = n-1;
        while(low < high) {
            if(c[low]+c[high] > 0) {
                ans += (long)high-low;
                high--;
            }
            else
                low++;
        }
        System.out.println(ans);
    }
}