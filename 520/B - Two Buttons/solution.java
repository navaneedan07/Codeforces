import java.util.*;
public class TwoButtons {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        if(n>=m) {
            int pushes = 0;
            while(n!=m) {
                pushes++;
                n--;
            }
            System.out.println(pushes);
            return;
        }
        int[] clicks = new int[2*m+1];
        Arrays.fill(clicks,-1);
        Queue<Integer> q = new LinkedList<>();
        q.offer(n);
        clicks[n]=0;
        while(!q.isEmpty()) {
            int num = q.poll();
            if(num == m) {
                System.out.println(clicks[num]);
                return;
            }
            if(num*2<clicks.length && clicks[num*2]==-1) {
                clicks[num*2] = clicks[num]+1;
                q.offer(num*2);
            }
            if(num-1>=0 && clicks[num-1]==-1) {
                clicks[num-1] = clicks[num]+1;
                q.offer(num-1);
            }
        }
    }
}