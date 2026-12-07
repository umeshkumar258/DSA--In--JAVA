import java.util.HashMap;

public class HashMap_Methods {
    
    public static void main(String[] args) {
        

        HashMap<String , Integer> map  = new HashMap<>();

        map.put("umesh", 88);
        map.put("vinay", 99);

        System.out.println(map);

        System.out.println(map.get("umesh"));

        System.out.println(map.containsKey("vinay"));

        System.out.println(map.getOrDefault("vinay",1));

        map.remove("vinay");

        System.out.println(map);

        System.out.println(map.size());


    }
}
