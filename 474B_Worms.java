import java.util.*;
public class Worms {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        a[0] = sc.nextInt();
        for(int i=1; i<n; i++) {
            a[i] = a[i-1]+sc.nextInt();
        }
        int m = sc.nextInt();
        int[] q = new int[m];
        for(int i=0; i<m; i++) {
            q[i] = sc.nextInt();
        }
        for(int i=0; i<m; i++) {
            int label = q[i];
            int low = 0, high = n-1;
            while(low < high) {
                int mid = low + (high-low)/2;
                if(label <= a[mid])
                    high = mid;
                else
                    low = mid+1;
            }
            System.out.println(low+1);
        }
    }
}