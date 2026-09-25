import java.util.*;
public class HotPotatoesattheFairyWarehouse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- != 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            int len = 2*n;
            String s = sc.next();
            int[] ans = new int[len];
            Arrays.fill(ans,0);
            for(int i=1; i<len+1; i++) {
                if(s.charAt(i-1)=='1') {
                    if(s.charAt(i%len)=='0') {
                        ans[i%len] = 1;
                    }
                    else
                        ans[i-1] = 1;
                }
            }
            int red = 0, blue = 0;
            for(int i=0; i<len; i++) {
                if(ans[i]==1) {
                    if(i%2==0)
                        blue++;
                    else
                        red++;
                }
            }
            System.out.println(red + " " + blue);
        }
    }
}