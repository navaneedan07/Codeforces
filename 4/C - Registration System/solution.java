import java.util.*;
public class RegistrationSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n =  sc.nextInt();
        HashMap<String,Integer> map = new HashMap<>();
        sc.nextLine();
        while(n-- != 0) {
            String name = sc.nextLine();
            map.put(name,map.getOrDefault(name,-1)+1);
            if(map.get(name) == 0)
                System.out.println("OK");
            else
                System.out.println(name+map.get(name));
        }
    }
}