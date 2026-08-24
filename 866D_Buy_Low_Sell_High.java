import java.util.*;
public class BuyLowSellHigh {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++) {
            arr[i] = sc.nextInt();
        }
        long ans = 0L;
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int i: arr) {
            pq.offer(i);
            if(pq.peek()<i) {
                ans += (long)i-pq.poll();
                pq.offer(i);
            }
        }
        System.out.print(ans);
    }
}