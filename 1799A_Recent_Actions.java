import java.util.*;
public class RecentActions {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- != 0) {
            int n = sc.nextInt();
            int m = sc.nextInt();
            int[] arr = new int[m];
            for(int i=0; i<m; i++) {
                arr[i] = sc.nextInt();
            }
            HashSet<Integer> set = new HashSet<>();
            int[] ans = new int[n];
            Arrays.fill(ans,-1);
            int pos = n-1;
            for(int i=1; i<=m; i++) {
                if(set.add(arr[i-1])) {
                    if(pos>=0) {
                        ans[pos]= i;
                        pos--;
                    }
                }
            }
            for(int i=0; i<n; i++) {
                System.out.print(ans[i]+" ");
            }
            System.out.println("");
        }
    }
}