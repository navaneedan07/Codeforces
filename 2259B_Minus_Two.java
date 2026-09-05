import java.util.*;
public class MinusTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- != 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            int g1 = 0, g2 = 0, g3 = 0;
            for(int i=0; i<n; i++) {
                a[i] = sc.nextInt();
                if(a[i]%2 == 1)
                    g1++;
                else if(a[i]%4 == 0)
                    g2++;
                else if(a[i]%4 == 2)
                    g3++;
            }
            int ans = Math.max(g1,Math.max(g2,g3));
            System.out.println(ans);
        }
    }
}