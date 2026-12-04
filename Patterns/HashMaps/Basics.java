package HashMaps;
import java.util.HashMap;
import java.util.Map;

public class Basics {
    public static void main(String[] args) {
        HashMap<String,Integer> map = new HashMap<>();
        map.put("janu", 20);
        map.put("maya", 17);
        map.put("kotramma",40);
        map.put("appajji",42);

        System.out.println(map.remove("janu"));
        System.out.println(map.size());
        System.out.println(map.isEmpty());

        int[] arr = {1,2,3,4};
        // only keys
        for(String num : map.keySet()){
            System.out.println(num);
        }

        //only values
         for(Integer num1 : map.values()){
            System.out.print(num1+" ");
        }

        // returns both values
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " ---> " + entry.getValue());
        }

        //getOrDefault
        System.out.println(map.getOrDefault("maya",0)+1);
    }
}
