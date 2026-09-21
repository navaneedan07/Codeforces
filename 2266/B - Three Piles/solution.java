import java.util.*;
public class ThreePiles {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- != 0) {
            long a = sc.nextLong();
            long b = sc.nextLong();
            long c = sc.nextLong();
            long diff = Math.abs(a - b);
            if (a>b) {
                System.out.println(diff + c);
            }
            else {
                System.out.println(Math.max(diff, c - diff));
            }
        }
    }
}