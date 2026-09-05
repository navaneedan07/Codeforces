import java.util.*;
 
public class OneZeroOne {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- != 0) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            for (int i = 0; i < n; i++)
                arr[i] = sc.nextInt();
            int l = -1, r = -1;
            int first = -1, prev = -1;
            int len = 0;
            for (int i = 0; i < n; i++) {
                if (arr[i] == 1) {
                    if (first == -1)
                        first = i;
                    if (prev != -1) {
                        int currLen = i - prev + 1;
                        if (currLen > len) {
                            l = prev;
                            r = i;
                            len = currLen;
                        }
                    }
                    prev = i;
                }
            }
            if (first != -1) {
                for (int i = 0; i < first; i++) {
                    if (arr[i] == -1) {
                        if (first - i + 1 > len) {
                            l = i;
                            r = first;
                            len = first - i + 1;
                        }
                        break;
                    }
                }
                for (int i = n - 1; i > prev; i--) {
                    if (arr[i] == -1) {
                        if (i - prev + 1 > len) {
                            l = prev;
                            r = i;
                            len = i - prev + 1;
                        }
                        break;
                    }
                }
            } else {
                int firstMinus = -1;
                int lastMinus = -1;
                for (int i = 0; i < n; i++) {
                    if (arr[i] == -1) {
                        if (firstMinus == -1)
                            firstMinus = i;
                        lastMinus = i;
                    }
                }
                if (firstMinus != -1) {
                    l = firstMinus;
                    r = lastMinus;
                }
            }
            for (int i = 0; i < n; i++) {
                if (arr[i] == -1)
                    arr[i] = 0;
            }
            if (l != -1) {
                arr[l] = 1;
                arr[r] = 1;
            }
 
            for (int i = 0; i < n; i++)
                System.out.print(arr[i] + " ");
 
            System.out.println();
        }
    }
}