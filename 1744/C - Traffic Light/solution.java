import java.util.*;
public class TrafficLight {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- != 0) {
            int n = sc.nextInt();
            char c = sc.next().charAt(0);
            String s = sc.next();
            String ss = s+s;
            int ans = 0;
            int nextGreen = -1;
            for(int i=ss.length()-1; i>=0; i--) {
                if(ss.charAt(i)=='g') {
                    nextGreen = i;
                }
                if(i<n && ss.charAt(i)== c) {
                    ans = Math.max(ans,nextGreen-i);
                }
            }
            System.out.println(ans);
        }
    }
}