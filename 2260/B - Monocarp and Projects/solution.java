import java.util.*;
public class MonocarpAndProjects {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- != 0) {
            long x = sc.nextLong();
            long y = sc.nextLong();
            long k = sc.nextLong();
            long sum = 0;
            long d = y-x;
            long i = 0;
            while(i<k && x+i <= d) {
                sum += d%(x+i);
                i++;
            }
            sum += (k-i)*d;
            System.out.println(sum);
        }
    }
}