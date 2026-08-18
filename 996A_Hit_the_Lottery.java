import java.util.*;
 
public class HitTheLottery{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] change = {100,20,10,5,1};
        int ans = 0;
        int i=0;
        while(i<5) {
            if(n>=change[i]) {
                ans += n/change[i];
                n=n%change[i];
            }
            i++;
        }
        System.out.print(ans);
    }
}