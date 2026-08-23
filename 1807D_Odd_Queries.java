import java.util.*;
public class OddQueries{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- != 0) {
            int size = sc.nextInt();
            int n = sc.nextInt();
            int[] arr = new int[size+1];
            arr[0] = 0;
            for(int i=1; i<=size; i++) {
                int x = sc.nextInt();
                arr[i] = arr[i-1]+x;
            }
            int total = arr[size];
            for(int i=0; i<n; i++) {
                int l = sc.nextInt();
                int r = sc.nextInt();
                int val = sc.nextInt();
                int diff = arr[r]-arr[l-1];
                int ans = total-diff+(val*(r-l+1));
                if(ans%2 != 0)
                    System.out.println("YES");
                else
                    System.out.println("NO");
            }
        }
    }
}