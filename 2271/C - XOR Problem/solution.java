import java.util.*;
public class XORProblem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int p = 1;
            while (p*2<=n) {
                p *= 2;
            }
            int m = 2*p;
            int[] q = new int[2*m];
            for (int i = 0; i < m; i++) {
                q[i] = i^(i >> 1);
                q[i+m] = q[i];
            }
            System.out.println(2*m-1);
            for (int i=1; i<2*m; i++) {
                System.out.print((q[i-1]^q[i]) + " ");
            }
            System.out.println();
        }
    }
}