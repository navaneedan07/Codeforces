import java.util.*;
public class TwoGram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String s = sc.next();
        HashMap<String,Integer> map = new HashMap<>();
        for(int i=1; i<s.length(); i++) {
            map.put(s.substring(i-1,i+1),map.getOrDefault(s.substring(i-1,i+1),0)+1);
        }
        String ans = new String("");
        int max = 0;
        for(String str : map.keySet()) {
            if(max < map.get(str)) {
                ans = new String(str);
                max = map.get(str);
            }
        }
        System.out.println(ans);
    }
}