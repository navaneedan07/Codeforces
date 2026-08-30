import java.util.*;
public class IceSkating {
    public static void dfs(int u,int[][] arr, boolean[] visited) {
        visited[u] = true;
        for(int v=0; v<arr.length; v++) {
            if(!visited[v] && (arr[v][0] == arr[u][0] || arr[v][1] == arr[u][1]))
                dfs(v,arr,visited);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] arr =  new int[n][2];
        for(int i=0; i<n; i++) {
            arr[i][0] = sc.nextInt();
            arr[i][1] = sc.nextInt();
        }
        boolean[] visited = new boolean[n];
        int ans = 0;
        for(int u=0; u<n; u++) {
            if(!visited[u]) {
                ans++;
                dfs(u,arr,visited);
            }
        }
        System.out.println(ans-1);
    }
}