import java.util.*;
public class Books {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int t = sc.nextInt();
        int[] books = new int[n];
        for(int i=0; i<n; i++) {
            books[i] = sc.nextInt();
        }
        int sum = 0;
        int ans = 0;
        int l = 0, r= 0;
        while(l<n && r<n) {
            sum += books[r];
            while(sum>t) {
                sum -= books[l];
                l++;
            }
            ans = Math.max(ans,r-l+1);
            r++;
        }
        System.out.println(ans);
    }
}