package module1.lesson18;

import java.util.HashMap;
import java.util.Map;

public class Example1 {
    public static void main(String[] args) {
        Map<String, Integer> map = new HashMap<>();
        System.out.println(map.isEmpty());
        map.put("One", 1);
        map.put("Two", 2); // size 2
        map.put("Two", 2000); // size 2
        Integer one = map.get("One");
        Integer two = map.get("Two");
        System.out.println("Map size:" + map.size());

        System.out.println(map.isEmpty());
        System.out.println("One:" +one);
        System.out.println("Two:"+two);


        System.out.println("-------------------");
        System.out.println(map.containsKey("One"));
        System.out.println(map.containsValue(1));

        System.out.println("-----------------");
        System.out.println(map.get("abc"));

        System.out.println("Remove");
        System.out.println(map.remove("One")); // size 1
        System.out.println(map.remove("One")); // size 1

        System.out.println("NULL");
        map.put(null, 1234); // size 2
        map.put("NULL", null); // size 3
        System.out.println(map.size());



    }
}
