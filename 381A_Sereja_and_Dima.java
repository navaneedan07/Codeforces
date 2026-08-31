import java.util.*;
public class SerejaAndDima {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] cards = new int[n];
        for(int i=0; i<n; i++) {
            cards[i] = sc.nextInt();
        }
        int l = 0;
        int r = n-1;
        int sereja = 0;
        int dima = 0;
        int turn = 0;
        while(l<=r) {
            if(cards[l]>=cards[r]) {
                if(turn == 0) {
                    sereja += cards[l];
                    turn = 1;
                }
                else {
                    dima += cards[l];
                    turn = 0;
                }
                l++;
            }
            else {
                if(turn == 0) {
                    sereja += cards[r];
                    turn = 1;
                }
                else {
                    dima += cards[r];
                    turn = 0;
                }
                r--;
            }
        }
        System.out.println(sereja+" "+dima);
    }
}