import java.util.*;
public class NextRound {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[] scores = new int[n];
        int minScore = -1;
        int ans = 0;
        for(int i=0; i<n; i++) {
            scores[i] = sc.nextInt();
            if(i == k-1) minScore=scores[i];
            if(scores[i]>0 && scores[i]>=minScore)
                ans++;
        }
        System.out.print(ans);
    }
}