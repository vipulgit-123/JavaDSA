package Lt23_24_25Collection;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class HashMapImp {
    public static void main(String[] args) {

        Map<String,String> mapping = new HashMap<>();

        //insertion
        mapping.put("in","India");
//        mapping.put("in","India2");
//        mapping.put("in","India3");
        mapping.put("sL","SriLanka");
        mapping.put("pak","pakistan");
        mapping.put("us","united States");

        System.out.println(mapping);


        Map<String,String> mapping2 = new HashMap<>();

        mapping2.put("bz","brazil");

        System.out.println(mapping2);
        mapping2.putAll(mapping);
        System.out.println(mapping2);

        mapping2.remove("pak");
        System.out.println(mapping2);

        mapping2.putIfAbsent("pak","pakistan");
        System.out.println(mapping2);

        System.out.println(mapping2.get("bz"));


        System.out.println(mapping.getOrDefault("us","none"));

        System.out.println(mapping2);

        mapping2.replace("us","united states of America");
        System.out.println(mapping2);

        Set<String> keySet = mapping.keySet();
        System.out.println(keySet);
        Collection<String> values =  mapping.values();
        System.out.println(values);

        System.out.println(mapping2.keySet());
        System.out.println(mapping2.values());

        //get al te entries from the map
        Set<Map.Entry<String, String>> entries =mapping2.entrySet();
        System.out.println(entries);
        System.out.println(mapping.entrySet());



    }
}
