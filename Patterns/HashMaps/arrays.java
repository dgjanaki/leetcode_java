
import java.util.HashMap;

public class arrays{
    public static void main(String[] args) {
        HashMap<Integer,Integer> map = new HashMap<>(); 
       int arr[]={1,2,2,3,1,2,1,1,0};

        for(int num : arr){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        System.out.println(map);
    }
}
