import java.util.*;
public class Puzzles {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[] puzzle = new int[m];
        for(int i=0; i<m; i++) {
            puzzle[i] = sc.nextInt();
        }
        Arrays.sort(puzzle);
        int diff = Integer.MAX_VALUE;
        int l = 0;
        for(int r=n-1; r<m; r++) {
            diff = Math.min(diff,puzzle[r]-puzzle[l]);
            l++;
        }
        System.out.println(diff);
    }
}