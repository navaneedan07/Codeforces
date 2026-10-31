import java.util.*;
public class FractionandSix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- != 0) {
            int n = sc.nextInt();
            int m = sc.nextInt();
            String p = sc.next();
            String q = sc.next();
            int[] pfreq = new int[26];
            int[] qfreq = new int[26];
            for(char ch : p.toCharArray()) {
                pfreq[ch-'a']++;
            }
            for(char ch : q.toCharArray()) {
                qfreq[ch-'a']++;
            }
            int cnt = 0;
            boolean flag = true;
            for(int i=0; i<26; i++) {
                pfreq[i] -= qfreq[i];
                if('s' - 'a' == i || 'i' - 'a' == i || 'x' - 'a'  == i) {
                    if(pfreq[i] == 1)
                        cnt++;
                    else {
                        flag = false;
                    }
                } else if(pfreq[i] != 0) {
                    flag = false;
                }
            }
            if(flag && cnt == 3) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}