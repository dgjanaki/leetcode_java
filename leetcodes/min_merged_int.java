import java.util.Arrays;

public class min_merged_int {
    public static void main(String[] args) {
        int[] nums = {23,55,42,21};
      
        String res = "";
        int concat = Integer.MAX_VALUE;
        for (int i = 0; i < nums.length - 1; i = i + 2) {

            String a = Integer.toString(nums[i]);
            String b = Integer.toString(nums[i + 1]);
            res = a + b;
            int result = Integer.parseInt(res);
            if (result < concat) {
                concat = result;
            }

        }
        return concat;
    }


     } 
       

