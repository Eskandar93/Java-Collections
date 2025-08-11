package map;

import java.util.Map;

public class HashMap {

    public static <T> void main(String[] args) {
        //Map Non Duplicated, Not sorted , Key : Value
        System.out.println("Map : ");

        java.util.HashMap<String, Object> m = new java.util.HashMap();

        m.put("id", 100);
        m.put("name", "Alex");
        m.put("age", 28);
        //m.put("name", "Jon");
        m.put("55", (Integer) m.getOrDefault("55", 0)+1);

        System.out.println(m);
        for(Map.Entry<String, Object> it: m.entrySet()){
            System.out.println(it.getKey() + " : " + it.getValue());
        }
        System.out.println(m.get("name"));

        /// //
        // Generic Map  Data is the same type
        java.util.HashMap<String, Integer> mg = new java.util.HashMap<>();
        mg.put("id", 100);
        mg.put("age", 28);
        //mg.put("name", "Alex");
    }
}
