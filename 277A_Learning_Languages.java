import java.util.*;
public class Learninglanguages {
    public static void dfs(int i,List<Integer>[] lang,boolean[] visited) {
        visited[i] = true;
        for(int j=0; j<lang.length; j++) {
            for(int l: lang[i]) {
                if(!visited[j] && lang[j].contains(l)) {
                    dfs(j,lang,visited);
                }
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        List<Integer>[] lang = new ArrayList[n];
        boolean known = false;
        for(int i=0; i<n; i++) {
            int p = sc.nextInt();
            lang[i] = new ArrayList<>();
            if(p>0)
                known = true;
            for(int j=0; j<p; j++) {
                lang[i].add(sc.nextInt());
            }
        }
        if(!known) {
            System.out.println(n);
            return;
        }
        boolean[] visited = new boolean[n];
        int ans = 0;
        for(int i=0; i<n; i++) {
            if(!visited[i]) {
                ans++;
                dfs(i,lang,visited);
            }
        }
        System.out.println(ans-1);
    }
}