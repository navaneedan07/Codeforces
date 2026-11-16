import java.util.*;
 
public class MathandPhysics {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
 
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
 
            long sum = 0;
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
                sum += a[i];
            }
 
            boolean found = false;
 
            for (int i = 1; i < n - 1; i++) {
                if (a[i] > 1) {
                    found = true;
                    break;
                }
            }
 
            if (found) {
                System.out.println(sum - 1);
            }
            else if (a[0] > 1 || a[n - 1] > 1) {
                System.out.println(a[0] + a[n - 1] - 1);
            }
            else {
                System.out.println(-1);
            }
        }
    }
}