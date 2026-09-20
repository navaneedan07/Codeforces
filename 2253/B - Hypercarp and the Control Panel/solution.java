import java.util.*;
public class Hypercarp{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- != 0) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            arr[0] = sc.nextInt();
            int prev = arr[0];
            List<int[]> groups = new ArrayList<>();
            int cnt = 1;
            int ans = 1;
            for(int i=1; i<n; i++) {
                arr[i] = sc.nextInt();
                if(arr[i] == prev)
                    cnt++;
                else {
                    groups.add(new int[]{prev,cnt});
                    cnt = 1;
                    ans++;
                }
                prev = arr[i];
            }
            groups.add(new int[]{prev,cnt});
            int x = 0;
            for(int i=1; i<groups.size(); i++) {
                if(groups.get(i-1)[1] >= 2 && groups.get(i)[1] >= 2)
                    x = 2;
            }
            for(int i=0; i<groups.size(); i++) {
                if(groups.get(i)[1] < 2)
                    continue;
                if(i+1 < groups.size() && (i+2 >= groups.size() || groups.get(i+2)[0] != groups.get(i)[0]))
                    x = Math.max(x,1);
                if(i-1 >= 0 && (i-2 < 0 || groups.get(i-2)[0] != groups.get(i)[0]))
                    x = Math.max(x,1);
            }
            System.out.println((ans+x));
        }
    }
}