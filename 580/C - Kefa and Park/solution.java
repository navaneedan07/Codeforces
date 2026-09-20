import java.util.*;
 
public class KefaAndPark {
    static int n, m;
    static int[] cats;
    static int ans = 0;
    static List<Integer>[] adj;
    static void dfs(int u, int p, int c) {
        if (cats[u - 1] == 1)
            c++;
        else
            c = 0;
        if (c > m)
            return;
        boolean leaf = true;
        for (int v : adj[u]) {
            if (v == p)
                continue;
            leaf = false;
            dfs(v, u, c);
        }
        if (leaf)
            ans++;
    }
 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        m = sc.nextInt();
        cats = new int[n];
        for (int i = 0; i < n; i++)
            cats[i] = sc.nextInt();
        adj = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++)
            adj[i] = new ArrayList<>();
        for (int i = 0; i < n - 1; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            adj[a].add(b);
            adj[b].add(a);
        }
        dfs(1, 0, 0);
        System.out.println(ans);
    }
}