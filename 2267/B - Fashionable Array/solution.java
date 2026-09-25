import java.util.*;
public class FashionableArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- != 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            int[] freq = new int[101];
            for(int i=0; i<n; i++) {
                a[i] = sc.nextInt();
                freq[a[i]]++;
            }
            int[] ans = new int[n];
            int max = 0;
            for(int i=1; i<=100; i++) {
                max = Math.max(max, freq[i]);
            }
            int k = 0;
            for(int i=1; i<=max; i++) {
                for(int j=100; j>=1; j--) {
                    if(freq[j] >= i) {
                        ans[k++] = j;
                    }
                }
            }
            for(int i=0; i<ans.length; i++)
                System.out.print(ans[i]+" ");
            System.out.println("");
        }
    }
}