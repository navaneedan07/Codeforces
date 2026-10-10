import java.util.*;
 
public class TargetInfection {
    static TreeMap<Long, Long> events;
 
    static void addEvent(long x, long delta) {
        if (x > 1) {
            events.merge(x, delta, Long::sum);
        }
    }
 
    static long find(long cur, long end, long f, long d, long k) {
        if (d == 0) {
            return f == k ? cur : -1;
        }
 
        long diff = k - f;
 
        if (diff % d != 0) {
            return -1;
        }
 
        long steps = diff / d;
 
        if (steps < 0 || steps > end - cur) {
            return -1;
        }
 
        return cur + steps;
    }
 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
 
        while (t-- > 0) {
            int n = sc.nextInt();
            long m = sc.nextLong();
            long k = sc.nextLong();
 
            long[] l = new long[n];
            long[] r = new long[n];
 
            events = new TreeMap<>();
 
            for (int i = 0; i < n; i++) {
                l[i] = sc.nextLong();
                r[i] = sc.nextLong();
 
                addEvent(l[i] - m, 1);
                addEvent(r[i] + 1 - m, -1);
                addEvent(l[i], -1);
                addEvent(r[i] + 1, 1);
            }
 
            long f = 0;
            long d = 0;
 
            for (int i = 0; i < n; i++) {
                long left = Math.max(1L, l[i]);
                long right = Math.min(m, r[i]);
 
                if (left <= right) {
                    f += right - left + 1;
                }
 
                if (l[i] <= m + 1 && m + 1 <= r[i]) {
                    d++;
                }
 
                if (l[i] <= 1 && 1 <= r[i]) {
                    d--;
                }
            }
 
            long cur = 1;
            long ans = -1;
 
            for (Map.Entry<Long, Long> e : events.entrySet()) {
                long x = e.getKey();
 
                ans = find(cur, x, f, d, k);
 
                if (ans != -1) {
                    break;
                }
 
                f += (x - cur) * d;
                cur = x;
                d += e.getValue();
            }
 
            if (ans == -1 && f == k) {
                ans = cur;
            }
 
            System.out.println(ans);
        }
        sc.close();
    }
}