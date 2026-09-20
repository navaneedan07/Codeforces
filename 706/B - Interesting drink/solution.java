import java.util.*;
public class InterestingDrink {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] x = new int[n];
        for(int i=0; i<n; i++) {
            x[i] = sc.nextInt();
        }
        Arrays.sort(x);
        int q = sc.nextInt();
        int[] m = new int[q];
        for(int i=0; i<q; i++) {
            m[i] = sc.nextInt();
        }
        for(int i=0; i<q; i++) {
            int price = m[i];
            int low=0, high=n;
            while(low < high) {
                int mid = low + (high-low)/2;
                if(price < x[mid]) {
                    high = mid;
                }
                else {
                    low = mid+1;
                }
            }
            System.out.println(low);
        }
    }
}