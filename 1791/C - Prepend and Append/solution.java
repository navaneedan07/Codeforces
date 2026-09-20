import java.util.*;
public class PrependAndAppend {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- !=  0) {
            int n = sc.nextInt();
            sc.nextLine();
            String s = sc.nextLine();
            int l=0,r=n-1;
            int cnt = 0;
            while(l<r) {
                if(s.charAt(l)==s.charAt(r))
                    break;
                cnt++;
                l++;
                r--;
            }
            System.out.println(n-cnt*2);
        }
    }
}